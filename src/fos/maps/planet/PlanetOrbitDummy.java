package fos.maps.planet;

import arc.graphics.Color;
import arc.math.geom.Mat3D;
import arc.math.geom.Quat;
import arc.math.geom.Vec3;
import arc.util.Log;
import fos.content.FOSPlanets;
import fos.graphics.g3d.FOSMeshBuilder;
import mindustry.graphics.Shaders;
import mindustry.graphics.g3d.*;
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
        maxZoom = parent.maxZoom * 1.5f;
        orbitRadius = 0;
        drawOrbit = false;
        alwaysUnlocked = true;
        accessible = true;
        clipRadius = 2f;
        defaultEnv = Env.space;
        icon = "commandRally";
        generator = new SpaceStationGenerator(256); // TODO

        sectors.add(new OrbitStation(this, PlanetGrid.Ptile.empty){{
            localPosition.set(1, 1, 1);
        }});

        sectors.add(new OrbitStation(this, PlanetGrid.Ptile.empty){{
            localPosition.set(-1, -1, -1);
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

    public static class OrbitStation extends Sector {
        public GenericMesh mesh;
        public Vec3 localPosition = new Vec3(1, 1, 1);
        public Quat localRotation = new Quat();
        public Mat3D transform = new Mat3D();

        public void draw(PlanetParams params, Mat3D projection, Vec3 translation, Quat rotation) {
            Log.info(localPosition);
            translation.add(localPosition);

            transform.set(rotation).setTranslation(translation);

            mesh.render(params, projection, transform);
        }

        public OrbitStation(Planet planet, PlanetGrid.Ptile tile) {
            super(planet, tile);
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
    }
}
