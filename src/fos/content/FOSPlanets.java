package fos.content;

import arc.graphics.*;
import arc.graphics.g3d.*;
import arc.graphics.gl.Shader;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.Seq;
import arc.util.*;
import fos.core.FOSVars;
import fos.graphics.FOSPal;
import fos.graphics.g3d.FOSMeshBuilder;
import fos.maps.planet.*;
import fos.type.FOSSectorPreset;
import fos.type.SpaceStation;
import mindustry.Vars;
import mindustry.game.*;
import mindustry.graphics.Shaders;
import mindustry.graphics.g3d.*;
import mindustry.type.*;
import mindustry.ui.dialogs.PlanetDialog;
import mindustry.world.meta.Env;

import java.util.Calendar;

import static fos.content.FOSBlocks.*;
import static mindustry.content.Blocks.*;
import static mindustry.graphics.g3d.PlanetRenderer.*;
import static mindustry.type.Weather.WeatherEntry;
import static mindustry.ui.dialogs.PlanetDialog.debugSelect;

public class FOSPlanets {
    public static Planet
        /* star */ caldemolt,
        /* planets */ lumoni,
        /* asteroids */ uxerd,

        /* test */ stationTest;

        /** Custom renderer options for Lumoni */
        public static PlanetRenderer.PlanetInterfaceRenderer lumoniRender;

    public static void load() {
        lumoniRender = new RenderOptions();

        caldemolt = new Planet("caldemolt", null, 5f){{
            bloom = true;
            hasAtmosphere = false;
            drawOrbit = false;
            meshLoader = () -> new SunMesh(this, 5, 5, 0.3, 1.7, 1.2, 1, 1.1f,
                Color.valueOf("f7c265"), Color.valueOf("ffb380"), Color.valueOf("e8d174"), Color.valueOf("ffa95e"));
            iconColor = Color.valueOf("f7c265");
            solarSystem = this;

            boolean nya = FOSVars.caldemoltDebug || FOSVars.date.get(Calendar.MONTH) == Calendar.APRIL && FOSVars.date.get(Calendar.DAY_OF_MONTH) == 1;
            accessible = nya;
            alwaysUnlocked = nya;
            if (nya) {
                generator = new CaldemoltStarGenerator();
                sectors.add(new Sector(this, PlanetGrid.Ptile.empty));
                ruleSetter = r -> {
                    r.loadout = ItemStack.list();
                    r.defaultTeam = FOSTeams.corru;
                };
                defaultEnv = Env.space | Env.scorching;
            }
        }};

        uxerd = new Planet("uxerd", caldemolt, 0.12f){{
            hasAtmosphere = false;
            updateLighting = false;
            icon = "fos-asteroids";
            sectors.add(new Sector(this, PlanetGrid.Ptile.empty));
            camRadius = 0.68f * 1.3f;
            minZoom = 0.5f;
            drawOrbit = false;
            clipRadius = 2f;
            defaultEnv = Env.space;
            //launchCandidates.add(lumoni);
            solarSystem = caldemolt;
            allowLaunchLoadout = false;
            clearSectorOnLose = true;
            accessible = true;
            //alwaysUnlocked = true;
            //itemWhitelist = uxerdItems;
            generator = new UxerdAsteroidGenerator(){{
                seed = 8;
                defaultFloor = ice;
                elithiteChance = 0.33f;
                elbiumChance = 0.5f;
                nethratiumChance = 0.4f;
            }};
            ruleSetter = r -> {
                r.loadout = ItemStack.list();
                r.planetBackground = new PlanetParams(){{
                    planet = parent;
                    zoom = 0.6f;
                    camPos = uxerd.position.cpy().sub(caldemolt.position);
                }};
                r.dragMultiplier = 0.2f;
                r.borderDarkness = false;
                r.waves = false;
                r.defaultTeam = FOSTeams.corru;
                r.waveTeam = Team.sharded;
                r.bannedBlocks.addAll(container, injectorFactory);
                r.hideBannedBlocks = true;
            };
            meshLoader = () -> {
                Rand rand = new Rand(8);
                Seq<GenericMesh> meshes = new Seq<>();
                Color color = (
                    rand.chance(0.33f) ? elithite :
                        rand.chance(0.5f) ? elbium :
                            rand.chance(0.4f) ? nethratium :
                                ice
                ).mapColor;
                Color tinted = (
                    color == elithite.mapColor ? ferricStone :
                        color == elbium.mapColor ? rhyolite :
                            color == nethratium.mapColor ? yellowStone :
                                ice
                ).mapColor;

                meshes.add(new NoiseMesh(
                    this, 8, 2, radius, 2, 0.55f, 0.45f, 14f,
                    color, tinted, 3, 0.6f, 0.38f, 0.5f
                ));

                for(int j = 0; j < 28; j++){
                    color = (
                        rand.chance(0.33f) ? elithite :
                            rand.chance(0.5f) ? elbium :
                                rand.chance(0.4f) ? nethratium :
                                    ice
                    ).mapColor;
                    tinted = (
                        color == elithite.mapColor ? ferricStone :
                            color == elbium.mapColor ? rhyolite :
                                color == nethratium.mapColor ? yellowStone :
                                    ice
                    ).mapColor;

                    meshes.add(new MatMesh(
                        new NoiseMesh(this, 28 + j, 1, 0.021f + rand.random(0.052f) * 1.3f, 2, 0.6f, 0.38f, 20f,
                            color, tinted, 3, 0.6f, 0.38f, 0.5f),
                        new Mat3D().setToTranslation(Tmp.v31.setToRandomDirection(rand).setLength(rand.random(0.44f, 1.4f) * 1.3f)))
                    );
                }

                return new MultiMesh(meshes.toArray(GenericMesh.class));
            };
        }};

        lumoni = new Planet("lumoni", caldemolt, 0.9f, 2){
            {
                defaultCore = coreFortress;
                hasAtmosphere = true;
                bloom = false;
                atmosphereColor = Color.valueOf("288a5d27");
                iconColor = annite.mapColor;
                meshLoader = () -> new HexMesh(this, 5);
                startSector = 89;
                generator = new LumoniPlanetGenerator(){{
                    defaultLoadout = FOSSchematics.lumoniLoadout;
                }};
                defaultEnv = Env.terrestrial | Env.oxygen | Env.groundWater;
                minZoom = 0.8f;
                camRadius += 0.4f;
                orbitSpacing = 1f;
                allowLaunchLoadout = true;
                accessible = true;
                alwaysUnlocked = true;
                //TODO you'll see why I did this :)
                launchCandidates.add(uxerd);
                solarSystem = caldemolt;
                cloudMeshLoader = () -> new HexSkyMesh(this, 7, 1.1f, 0.15f, 5, Color.valueOf("b0dcb76d"), 2, 0.5f, 1f, 0.38f);
                ruleSetter = r -> {
                    r.loadout = ItemStack.list();

                    r.defaultTeam = FOSTeams.corru;
                    r.waveTeam = r.attackMode ? Team.sharded : FOSTeams.bessin;
                    r.enemyCoreBuildRadius = 300;
                    WeatherEntry weather = new WeatherEntry(FOSWeathers.wind);
                    weather.always = true; //always windy
                    r.weather.add(weather);
                    r.bannedBlocks.addAll(conveyor, junction, router, duo, mechanicalDrill, copperWall, copperWallLarge);
                    r.hideBannedBlocks = true;
                };

                allowCampaignRules = true;
                uxerd.statParent = this;
            }

            @Override
            public void applyRules(Rules rules, boolean customGame) {
                super.applyRules(rules, customGame);

                if (Vars.state.getSector() != null && !Vars.state.getSector().isCaptured() &&
                    Vars.state.getSector().preset instanceof FOSSectorPreset s && s.rulesOverride != null) {
                    s.rulesOverride.get(rules);
                }
            }

            @Override
            public void renderSectors(VertexBatch3D batch, Camera3D cam, PlanetParams params) {
                Mat3D mat = Reflect.get(Planet.class, "mat");

                //apply transformed position
                batch.proj().mul(getTransform(mat));

                lumoniRender.renderSectors(this);

                //render sector grid
                float scaledOutlineRad = outlineRad * radius;
                Mesh mesh = gridMesh;
                Shader shader = Shaders.planetGrid;
                Vec3 tile = intersect(cam.getMouseRay(), scaledOutlineRad);
                Shaders.planetGrid.mouse.lerp(tile == null ? Vec3.Zero : tile.sub(position).rotate(Vec3.Y, getRotation()), 0.2f);

                shader.bind();
                shader.setUniformMatrix4("u_proj", cam.combined.val);
                shader.setUniformMatrix4("u_trans", getTransform(mat).val);
                shader.apply();
                mesh.render(shader, Gl.lines);
            }
        };

        stationTest = new SpaceStation("station-test", lumoni, 0.1f){{
            localizedName = "Test Station";
        }};

        // attempt at dynamic space stations creation
        // TODO: Core.settings.get/putJson() is the potential candidate?
        for (var str : FOSVars.spaceStations) {
            var internal = str.trim().toLowerCase().replace(" ", "-");
            new SpaceStation(internal, lumoni, 0.1f){{
                localizedName = str;
                initStationSector(this);
            }};
        }

        loadOrbitPlanets();
    }

    public static void loadOrbitPlanets() {
        new Seq<Planet>(Planet.class).addAll(lumoni).each(planet -> {
            new PlanetOrbitDummy(planet.name + "-orbit", planet){{
/*
                initStationSector(this);
                sectors.get(0).setName("pensil");
*/
            }};
        });
    }

    public static void initStationSector(Planet planet) {
        planet.sectors.add(
            new Sector(planet, PlanetGrid.Ptile.empty){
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
    }

    static class RenderOptions implements PlanetRenderer.PlanetInterfaceRenderer {
        public Color playerColor = FOSPal.hacked;
        public Color enemyColor = Team.sharded.color;

        @Override
        public void renderSectors(Planet planet) {
            var pd = Vars.ui.planet;

            if(pd.state.uiAlpha > 0.01f){
                for(Sector sec : planet.sectors){
                    if(sec == pd.selected) continue;

                    if(Reflect.<Boolean>invoke(PlanetDialog.class, pd, "canSelect", new Object[]{sec}, Sector.class) || sec.unlocked() || debugSelect){

                        Color color =
                            sec.hasBase() ? Tmp.c2.set(playerColor).lerp(enemyColor, sec.hasEnemyBase() ? 0.5f : 0f) :
                                sec.preset != null && sec.preset.requireUnlock ?
                                    sec.preset.unlocked() ? Tmp.c2.set(Team.derelict.color).lerp(Color.white, Mathf.absin(Time.time, 10f, 1f)) :
                                        Color.gray :
                                    sec.hasEnemyBase() ? enemyColor :
                                        null;

                        if(color != null){
                            var destColor = Tmp.c1.set(color).mul(0.8f).a(pd.state.uiAlpha);
                            if(!sec.isCaptured() && sec.preset != null && sec.preset.showHidden){
                                pd.planets.drawSpecialSelection(sec, destColor, 0.026f, -0.001f);
                            }else{
                                pd.planets.drawSelection(sec, destColor, 0.026f, -0.001f);
                            }
                        }
                    }else{
                        pd.planets.fill(sec, Tmp.c1.set(shadowColor).mul(1, 1, 1, pd.state.uiAlpha), -0.001f);
                    }
                }
            }

            Sector current = Vars.state.getSector() != null && Vars.state.getSector().isBeingPlayed() && Vars.state.getSector().planet == pd.state.planet ? Vars.state.getSector() : null;

            if(current != null){
                pd.planets.fill(current, hoverColor.write(Tmp.c1).mulA(pd.state.uiAlpha), -0.001f);
            }

            //draw hover border
            if(pd.hovered != null){
                pd.planets.fill(pd.hovered, hoverColor.write(Tmp.c1).mulA(pd.state.uiAlpha), -0.003f);
                pd.planets.drawBorders(pd.hovered, borderColor, pd.state.uiAlpha);
            }

            //draw selected borders
            if(pd.selected != null){
                pd.planets.drawSelection(pd.selected, pd.state.uiAlpha);
                pd.planets.drawBorders(pd.selected, borderColor, pd.state.uiAlpha);
            }

            pd.planets.batch.flush(Gl.triangles);
        }

        @Override
        public void renderProjections(Planet planet) {
            Vars.ui.planet.renderProjections(planet);
        }
    }
}
