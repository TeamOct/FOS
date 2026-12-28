package fos.type;

import arc.graphics.Color;
import fos.content.FOSTeams;
import fos.maps.planet.SpaceStationGenerator;
import mindustry.graphics.g3d.*;
import mindustry.type.*;
import mindustry.world.meta.Env;

import static fos.content.FOSBlocks.coreFortress;
import static fos.content.FOSPlanets.caldemolt;

public class SpaceStation extends Planet {
    public SpaceStation(String name, Planet parent, float radius) {
        super(name, parent, radius);
        visible = true;
        accessible = false; // PlanetDialog.debugSelect is key
        sectors.add(new Sector(this, PlanetGrid.Ptile.empty));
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

        camRadius = 0.68f * 1.3f;
        minZoom = 0.5f;
        meshLoader = () -> new NoiseMesh(this, 69, 2, Color.gray, 0.1f, 1, 1f, 1f, 1f);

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
        };
    }
}
