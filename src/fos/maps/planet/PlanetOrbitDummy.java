package fos.maps.planet;

import arc.graphics.Color;
import arc.graphics.g3d.Camera3D;
import arc.math.geom.Mat3D;
import arc.math.geom.Quat;
import arc.math.geom.Ray;
import arc.math.geom.Vec3;
import arc.struct.Seq;
import arc.util.Log;
import arc.util.serialization.Json;
import arc.util.serialization.JsonValue;
import fos.graphics.g3d.FOSMeshBuilder;
import mindustry.Vars;
import mindustry.ctype.ContentType;
import mindustry.graphics.Shaders;
import mindustry.graphics.g3d.*;
import mindustry.io.JsonIO;
import mindustry.type.Planet;
import mindustry.type.Sector;
import mindustry.world.meta.Env;

public class PlanetOrbitDummy extends Planet {
    public PlanetOrbitDummy(String name, Planet parent) {
        super(name, parent, 0.01f);

        Log.info("Created @ on the @", name, parent);

        hasAtmosphere = false;
        updateLighting = false;
        camRadius = parent.camRadius * 1.5f;
        minZoom = parent.minZoom * 1.1f;
        maxZoom = parent.maxZoom * 2.5f;
        orbitRadius = 0;
        drawOrbit = false;
        alwaysUnlocked = true;
        accessible = true;
        clipRadius = 2f;
        defaultEnv = Env.space;
        icon = "commandRally";
        generator = new SpaceStationGenerator(256);
        radius = parent.radius * 1.2f;
        startSector = 0;
        grid = PlanetGrid.create(0);

        sectors.add(new OrbitStation(this, new PlanetGrid.Ptile(0, 0)){{
            localPosition.set(1, 1, 1);
            setName("dihh");
        }});

        sectors.add(new OrbitStation(this, new PlanetGrid.Ptile(1, 0)){{
            localPosition.set(-1, -1, -1);
            setName("pensil");
        }});

        meshLoader = () -> {
            for (Sector sector : sectors)
                ((OrbitStation) sector).rebuildMesh();

            return new MultiMesh();
        };
    }

    protected static Quat draw$rotation = new Quat();
    protected static Vec3 draw$translation = new Vec3();
    @Override
    public void draw(PlanetParams params, Mat3D projection, Mat3D transform) {
        super.draw(params, projection, transform);

        transform.getRotation(draw$rotation);
        transform.getTranslation(draw$translation);

        for (Sector sector : sectors)
            ((OrbitStation) sector).draw(params, projection, draw$translation, draw$rotation);
    }

    @Override
    public Vec3 addParentOffset(Vec3 in) {
        return in;
    }

    public Seq<OrbitStation> stations() {
        //noinspection unchecked
        return (Seq<OrbitStation>) (Object) sectors;
    }

    @Override
    public Vec3 project(Sector sector, Camera3D cam, Vec3 out) {
        return cam.project(out.set(sector.tile.v));
    }

    @Override
    public Sector getSector(Ray ray, float radius) {
        var out = stations().first();
        var outMin = out.intersectRaySphere(ray, radius);

        for (int i = 1; i < stations().size; i++) {
            var station = stations().get(i);
            var v = station.intersectRaySphere(ray, radius);

            if (outMin > v) {
                outMin = v;
                out = station;
            }
        }

        return outMin == Float.MAX_VALUE ? null : out;
    }

    public static class OrbitStation extends Sector {
        static {
            JsonIO.json.setSerializer(OrbitStation.class, new Json.Serializer<>() {
                @Override
                public void write(Json json, OrbitStation object, Class knownType) {
                    json.writeValue(object.planet.name + "-" + object.id);
                }

                @Override
                public OrbitStation read(Json json, JsonValue jsonData, Class type) {
                    String name = jsonData.asString();
                    int idx = name.lastIndexOf('-');
                    return (OrbitStation) Vars.content.<Planet>getByName(ContentType.planet, name.substring(0, idx)).sectors.get(Integer.parseInt(name.substring(idx + 1)));
                }
            });
        }

        public GenericMesh mesh;
        public Vec3 localPosition = new Vec3(0, 0, 0);
        public Quat localRotation = new Quat();
        public Mat3D transform = new Mat3D();

        protected static Vec3 draw$translation = new Vec3();
        protected static Quat draw$rotation = new Quat();

        public OrbitStation(Planet planet, PlanetGrid.Ptile tile) {
            super(planet, tile);
        }

        public void draw(PlanetParams params, Mat3D projection, Vec3 translation, Quat rotation) {
            draw$translation.set(translation).add(localPosition);
            draw$rotation.set(rotation).mul(localRotation);

            transform.set(draw$rotation).setTranslation(draw$translation);
            mesh.render(params, projection, transform);

            // we update tile pos there for now
            tile.v.set(draw$translation);
        }

        public void rebuildMesh() {
            mesh = new PlanetMesh(planet, FOSMeshBuilder.buildCube(0.2f, Color.crimson), Shaders.planet) {
                @Override
                public void preRender(PlanetParams params){
                    Shaders.planet.planet = planet;
                    Shaders.planet.emissive = planet.generator != null && planet.generator.isEmissive();
                    Shaders.planet.lightDir.set(planet.solarSystem.position).sub(planet.position).rotate(Vec3.Y, planet.getRotation()).nor();
                    Shaders.planet.ambientColor.set(planet.solarSystem.lightColor);
                }
            };
        }

        @Override
        public boolean isShielded() {
            return false;
        }

        @Override
        public boolean hasBase() {
            return save != null;
        }

        public float intersectRaySphere(Ray ray, float radius){
            var dx = tile.v.x - ray.origin.x;
            var dy = tile.v.y - ray.origin.y;
            var dz = tile.v.z - ray.origin.z;

            var t = dx * ray.direction.x + dy * ray.direction.y + dz * ray.direction.z;
            var r2 = radius * radius;
            var d2 = dx * dx + dy * dy + dz * dz;
            if (t < 0f && d2 > r2) return Float.MAX_VALUE;

            var h2 = d2 - t * t;
            if (h2 > r2) return Float.MAX_VALUE;

            var thc = (float) Math.sqrt(r2 - h2);
            var dist = (d2 > r2) ? (t - thc) : (t + thc);
            return dist >= 0f ? dist : Float.MAX_VALUE;
        }
    }
}
