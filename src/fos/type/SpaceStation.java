package fos.type;

import arc.Events;
import arc.util.Reflect;
import fos.content.FOSTeams;
import fos.maps.planet.SpaceStationGenerator;
import mindustry.Vars;
import mindustry.game.EventType;
import mindustry.graphics.g3d.*;
import mindustry.type.*;
import mindustry.world.meta.Env;

import static fos.content.FOSBlocks.coreFortress;
import static fos.content.FOSPlanets.caldemolt;

public class SpaceStation extends Planet {
    public SpaceStation(String name, Planet parent, float radius) {
        super(name, parent, radius);
        visible = true;
        accessible = true;
/*
        sectors.add(
            new Sector(this, PlanetGrid.Ptile.empty){
                public GenericMesh mesh;
                public Vec3 localPosition = new Vec3(0, 0, 0);
                public Quat localRotation = new Quat();
                public Mat3D transform = new Mat3D();

                protected static Vec3 draw$translation = new Vec3();
                protected static Quat draw$rotation = new Quat();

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
                {
                    localPosition.set(-1, 1, 1);
                }
            }
        );
*/
        generator = new SpaceStationGenerator(500);

        defaultCore = coreFortress;
        hasAtmosphere = false;
        defaultEnv = Env.space;
        solarSystem = caldemolt;
        icon = "planeOutline";
        updateLighting = false;
        tidalLock = true;
        drawOrbit = false;
        orbitRadius = 2f;
        if (parent != null) parent.updateGroup.add(this);

        camRadius = 0.68f * 1.3f;
        minZoom = 0.5f;

        // empty mesh for the planet - all the visuals should be rendered per-sector
        meshLoader = () -> {
            for (Sector s : sectors)
                Reflect.invoke(s, "rebuildMesh");

            return new MultiMesh();
        };

        ruleSetter = r -> {
            r.defaultTeam = FOSTeams.corru;
            r.waves = false;
            r.solarMultiplier = 2f;
            r.loadout = ItemStack.list();

            r.planetBackground = new PlanetParams(){{
                planet = parent;
                zoom = 0.6f;
                camPos = SpaceStation.this.position.cpy().sub(parent.position);
            }};
            r.borderDarkness = false;
        };

        // delete the "planet" after map game-over (probably just pressing the Abandon button)
        Events.on(EventType.GameOverEvent.class, e -> {
            if (!Vars.state.isCampaign()) return;

            if (Vars.state.rules.planet == this) {
                Vars.content.planets().remove(this);
                accessible = false;
                removeContent();
            }
        });
    }
}
