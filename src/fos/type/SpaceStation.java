package fos.type;

import arc.Events;
import fos.content.*;
import fos.maps.planet.*;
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
        sectors.add(new PlanetOrbitDummy.OrbitStation(this, PlanetGrid.Ptile.empty));
        generator = new SpaceStationGenerator(500);
        Events.on(EventType.ContentInitEvent.class, e -> {
            techTree = parent.techTree;
            techTree.addPlanet(this);
        });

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
        statParent = parent;

        camRadius = 0.68f * 1.3f;
        minZoom = 0.5f;

        // empty mesh for the planet - all the visuals should be rendered per-sector
        meshLoader = () -> {
            for (Sector s : sectors)
                if (s instanceof PlanetOrbitDummy.OrbitStation os) os.rebuildMesh();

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
