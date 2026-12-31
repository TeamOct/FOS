package fos.content;

import arc.Core;
import arc.func.Cons;
import arc.graphics.Color;
import arc.graphics.g2d.*;
import arc.math.Mathf;
import arc.util.*;
import dev.jojofr.multicrafter.MultiCrafterBlock;
import dev.jojofr.multicrafter.type.*;
import fos.audio.FOSSounds;
import fos.core.FOSVars;
import fos.entities.bullet.*;
import fos.graphics.*;
import fos.graphics.cachelayers.FOSCacheLayers;
import fos.mod.CapsulesController;
import fos.world.blocks.campaign.*;
import fos.world.blocks.defense.*;
import fos.world.blocks.distribution.*;
import fos.world.blocks.environment.*;
import fos.world.blocks.logic.ItemDisplay;
import fos.world.blocks.orbit.OrbitFloorPlacer;
import fos.world.blocks.power.*;
import fos.world.blocks.production.*;
import fos.world.blocks.special.*;
import fos.world.blocks.storage.DetectorCoreBlock;
import fos.world.blocks.units.*;
import mindustry.Vars;
import mindustry.content.*;
import mindustry.entities.Effect;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.game.Team;
import mindustry.gen.Sounds;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.ui.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.blocks.units.*;
import mindustry.world.consumers.ConsumeLiquidFlammable;
import mindustry.world.draw.*;
import mindustry.world.meta.*;

import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.*;
import static arc.math.Angles.randLenVectors;
import static fos.content.FOSFluids.*;
import static fos.content.FOSItems.*;
import static fos.content.FOSUnitTypes.*;
import static mindustry.content.Items.*;
import static mindustry.content.Liquids.*;
import static mindustry.type.ItemStack.with;

public class FOSBlocks {
    public static Block
    // CRAFTING
    resourceExtractor, cuberiumSynthesizer, sublimator, siliconSynthesizer, brassSmelter, arkyciteRefinery,
    capsuleLoader, capsuleUnloader,

    // PRODUCTION
    crudeDrill, improvedDrill, proficientDrill,
    rockCrusher, zincDrill, diamondDrill, vanadiumDrill,
    oreDetectorSmall, oreDetector, oreDetectorReinforced, oreDetectorOverclocked,

    // DISTRIBUTION
    spaceDuct, spaceRouter, spaceBridge, itemCatapult, zincRouter, zincDistributor, zincJunction, brassJunction, zincBridge, zincBelt, brassBelt, zincSorter, flowGate,
    liquidConveyor,

    // FLUIDS
    copperPipe, brassPipe, fluidJunction, fluidBridge, pneumaticPump, pumpjack, fluidRouter, fluidContainer, fluidTank,

    // POWER
    copperWire, brassWire, copperWirePole, brassWirePole, windTurbine, steamTurbine, heatGenerator, solarPanelMedium,
    copperBattery, brassBattery,

    // DEFENSE
    zincWall, zincWallLarge, securityDoor, diamondWall, diamondWallLarge, vanadiumWall, vanadiumWallLarge, cuberiumWall, cuberiumWallLarge,
    helix, sticker, sludge, dot, particulator, firebird, pulse, breakdown, rupture, thunder, cluster, judge, newJudge, bugSentry,
    matrixShieldProj, beamMender,
    landMine,

    // ENVIRONMENT & ORES
    cyanium, cyaniumWall, crimsonStone, crimsonStoneWall, elithite, elithiteWall, elbium, elbiumWall, nethratium, nethratiumWall,
    annite, anniteWall, blublu, blubluWall, purpur, purpurWall, murmur, murmurWall, calcite, calciteWall, ashStone, ashStoneCraters, ashStoneWall,
    quartum, quartumWall,
    concreteEmpty, concreteT, concreteB, concreteL, concreteR, concreteTL, concreteTR, concreteBL, concreteBR, concreteFull, concreteWall,

    tokiciteFloor,
    cyaniumWater, crimsonStoneWater, anniteWater, blubluWater, purpurWater, quartumWater,
    alienMoss,

    oreAluminium, oreZinc, oreZincSurface, oreZincDeep, oreSilver, oreSilverDeep, oreLithium, oreDiamond, oreVanadium, oreVanadiumDeep, oreIridium, oreLuminium,

    hiveFloor, bugSpawn,

    // PROPS
    softbush, calciteCrystal, calciteMineral, blueTree, ashStoneBoulder, quartumBoulder, cyaniumBush, cyaniumGrass,

    // UNITS
    upgradeCenter, destroyerFactory, eliminatorFactory, injectorFactory, simpleReconstructor, draugFactory,

    // STORAGE & CORES
    coreColony, coreFortress, coreCity, coreMetropolis, zincUnloader, smallCrate,

    // SPECIAL
    nukeLauncher, bigBoy, cliffDetonator, surfaceDetonator, orbitalAccelerator, archiveBlock,

    // LOGIC
    itemDisplay, lantern,

    // NON-PLAYER STUFF
    soontm, citadelSpawner,

    // ORBIT BLOCKS
    metalFoorOrbitFloorPlacer, orbitalPlatformDeconstructor;


    public static void load() {
        //region crafting

        //fine, I will document this block right here.
/*
        resourceExtractor = new ResourceExtractor("resource-extractor"){
            {
                //ResourceExtractor is a multi-crafter, and since MultiCrafter class extends Block, any field from Block class works here as well.
                itemCapacity = 15;
                size = 3;
                hasItems = acceptsItems = true;
                configurable = true;
                envRequired = envEnabled = Env.space;
                drawer = new DrawMulti(
                    new DrawRegion("-bottom"),
                    new DrawPistons(){{
                        angleOffset = 45f;
                        sides = 4;
                        lenOffset = 7;
                        sinScl = 6f;
                    }},
                    new DrawDefault()
                );
                requirements(Category.crafting, with(rawNethratium, 50, rawElithite, 25));
                consumePower(2f);

                //list of recipes used by this multi-crafter, 3 in total here
                resolvedRecipes = Seq.with(
                    new Recipe(
                        //IOEntry input: this recipe's input goes here
                        new IOEntry(
                            //input items go here (can be empty if you wish to use fluids only)
                            Seq.with(ItemStack.with(rawNethratium, 2)),
                            //input fluids go here (there are no fluids required so this is empty)
                            Seq.with(*/
/* example: LiquidStack.with(water, 10) *//*
)
                        ),
                        //IOEntry output: this recipe's output goes here
                        new IOEntry(
                            //output items
                            Seq.with(ItemStack.with(aluminium, 1)),
                            //output fluids, again, it can be empty
                            Seq.with()
                        ),
                        //float craftTime: self-explanatory. measured in ticks
                        60f
                    ),
                    new Recipe(
                        new IOEntry(
                            Seq.with(ItemStack.with(rawElbium, 4)),
                            Seq.with()
                        ),
                        new IOEntry(
                            Seq.with(ItemStack.with(zinc, 1, lithium, 1)),
                            Seq.with()
                        ),
                        90f
                    ),
                    new Recipe(
                        new IOEntry(
                            Seq.with(ItemStack.with(rawElithite, 6)),
                            Seq.with()
                        ),
                        new IOEntry(
                            Seq.with(ItemStack.with(silver, 1, titanium, 1)),
                            Seq.with()
                        ),
                        120f
                    )
                );
            }
        };
*/
        cuberiumSynthesizer = new GenericCrafter("cuberium-synthesizer"){{
            scaledHealth = 10;
            size = 3;
            hasItems = true;
            hasPower = consumesPower = true;
            envEnabled = envRequired = Env.space;
            consumePower(4f);
            consumeItems(with(zinc, 10, silver, 10, titanium, 5));
            consumeLiquid(oxygen, 3f/60f);
            outputItems = with(cuberium, 5);
            craftTime = 60f;
            requirements(Category.crafting, BuildVisibility.debugOnly, with(aluminium, 100, zinc, 75, silver, 75, titanium, 100));
        }};
        sublimator = new AttributeCrafter("sublimator"){{
            scaledHealth = 10;
            size = 3;
            rotate = invertFlip = true;
            attribute = Attribute.water;
            baseEfficiency = 0f;
            minEfficiency = 0.1f;
            boostScale = 0.3f;
            consumePower(0.8f);
            outputLiquids = LiquidStack.with(hydrogen, 6f/60f, oxygen, 3f/60f);
            liquidOutputDirections = new int[]{1, 3};
            craftTime = 10f;
            envEnabled = envRequired = Env.space;
            requirements(Category.crafting, BuildVisibility.debugOnly, with(aluminium, 150, zinc, 100, titanium, 100));
        }};
        siliconSynthesizer = new GenericCrafter("silicon-synthesizer"){{
            scaledHealth = 40;
            size = 4;
            craftTime = 60f;
            itemCapacity = 16;
            consumePower(8f);
            consumeItems(with(diamond, 1, quartz, 4));
            outputItems = with(silicon, 4);
            requirements(Category.crafting, with(zinc, 180, copper, 150, diamond, 100));
            researchCostMultiplier = 0.15f;
            
            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
                new DrawArcSmelt(),
                new DrawDefault()
            );
        }};
        brassSmelter = new GenericCrafter("brass-smelter"){{
            scaledHealth = 40;
            size = 3;
            craftTime = 40f;
            hasItems = true;
            hasPower = true;
            hasLiquids = true;
            liquidCapacity = 60f;
            squareSprite = false;
            consumePower(4.5f);
            consumeItems(with(copper, 2, zinc, 1));
            consumeLiquid(tokicite, 0.1f);
            outputItems = with(brass, 1);
            researchCostMultiplier = 0.1f;
            requirements(Category.crafting, with(zinc, 100, copper, 75, silicon, 150));
            craftEffect = FOSFx.brassSmelterCraft;
            drawer = new DrawMulti(
                //new DrawRegion("-bottom"),
                //new DrawLiquidRegion(tokicite),
                new DrawDefault()
            );
        }};
        arkyciteRefinery = new GenericCrafter("arkycite-refinery"){{
            health = 900;
            size = 4;
            rotate = true;
            rotateDraw = false;
            group = BlockGroup.liquids;
            invertFlip = true;
            hasItems = true;
            hasLiquids = true;
            hasPower = true;
            itemCapacity = 5;
            liquidCapacity = 60f;
            consumePower(5f);
            consumeLiquid(arkycite, 0.5f);
            craftTime = 60f;
            outputItem = new ItemStack(sulphur, 1);
            outputLiquid = new LiquidStack(oil, 18f/60f);

            liquidOutputDirections = new int[]{0};
            updateEffect = FOSFx.refinerySmoke;
            updateEffectChance = 0.1f;
            updateEffectSpread = 0.75f;
            lightRadius = 32f;
            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
/*
                new DrawBubbles(arkycite.color.cpy().mul(1.2f)){{
                    spread = 12f;
                }},
*/
                new DrawPistons(){{
                    lenOffset = 5f;
                    sinScl = 3f;
                }},
                new DrawLiquidRegion(arkycite){{
                    suffix = "-input";
                }},
                new DrawGlowRegion("-glow"),
                new DrawDefault(),
                new DrawLiquidOutputs()
            );
            requirements(Category.crafting, BuildVisibility.debugOnly, with(zinc, 150, diamond, 100, silicon, 75, vanadium, 125));
        }};

        class HiddenRecipe extends Recipe {
            public HiddenRecipe(String name, Cons<IOEntry> input, Cons<IOEntry> output) {
                super(name, input, output);
            }

            @Override
            public boolean isHidden() {
                return true;
            }
        }

        capsuleLoader = new MultiCrafterBlock("capsule-loader"){{
            scaledHealth = 160;
            size = 3;
            autoSelectRecipe = true;
            liquidCapacity = 100f;

            for (Liquid l : Vars.content.liquids().select(li -> !li.hidden && (li.isOnPlanet(FOSPlanets.lumoni) || li.isOnPlanet(FOSPlanets.uxerd)))) {
                addRecipe(
                    new HiddenRecipe("fill-capsule-" + l.name,
                        in -> in.withItems(zinc, 1)
                            .withLiquids(l, CapsulesController.liquidInCapsule / 4f)
                            .withPower(0.5f),
                        out -> out.withItems(FOSVars.capsulesController.toCapsule(l), 1)
                    ).withCraftTime(4f)
                );
            }

            researchCostMultiplier = 0.5f;
            requirements(Category.crafting, with(zinc, 100, brass, 50));
        }};
        capsuleUnloader = new MultiCrafterBlock("capsule-unloader"){{
            scaledHealth = 160;
            size = 3;
            autoSelectRecipe = true;
            liquidCapacity = 100f;

            for (Liquid l : Vars.content.liquids().select(li -> !li.hidden && (li.isOnPlanet(FOSPlanets.lumoni) || li.isOnPlanet(FOSPlanets.uxerd)))) {
                addRecipe(
                    new HiddenRecipe("empty-capsule-" + l.name,
                        in -> in.withItems(FOSVars.capsulesController.toCapsule(l), 1)
                            .withPower(0.5f),
                        out -> out.withItems(zinc, 1)
                            .withLiquids(l, CapsulesController.liquidInCapsule / 4f)
                    ).withCraftTime(4f)
                );
            }

            researchCostMultiplier = 0.5f;
            requirements(Category.crafting, with(zinc, 100, brass, 50));
        }};
        //endregion
        //region production
        crudeDrill = new Drill("crude-drill"){{
            size = 2;
            tier = 2;
            drillTime = 360f;
            squareSprite = false;
            drawSpinSprite = false;

            drillMultipliers.put(zinc, 2f);
            drillMultipliers.put(copper, 2f);
            drillMultipliers.put(vanadium, 2f);

            consumeLiquid(water, 0.08f).boost();
            requirements(Category.production, with(zinc, 10));
            researchCost = with(zinc, 25);
            //not usable in Uxerd
            envEnabled ^= Env.space;
        }};
        improvedDrill = new Drill("improved-drill"){{
            size = 3;
            tier = 5;
            drillTime = 200f;
            squareSprite = false;

            drillMultipliers.put(zinc, 2f);
            drillMultipliers.put(copper, 2f);
            drillMultipliers.put(vanadium, 2f);

            consumePower(1f);
            consumeLiquid(water, 0.24f).boost();
            requirements(Category.production, with(zinc, 45, copper, 30));
            envEnabled ^= Env.space;
        }};
        proficientDrill = new Drill("proficient-drill"){{
            size = 4;
            tier = 7;
            drillTime = 150f;
            squareSprite = false;

            drillMultipliers.put(zinc, 2f);
            drillMultipliers.put(copper, 2f);
            drillMultipliers.put(vanadium, 2f);

            consumePower(6f);
            consumeLiquid(tokicite, 0.5f).boost();
            requirements(Category.production, BuildVisibility.debugOnly, with(zinc, 50, brass, 25, silicon, 75, vanadium, 50, nickel, 45));
        }};

        rockCrusher = new HeatProducerDrill("rock-crusher"){{
            health = 300;
            size = 2;
            tier = 2;
            heatOutput = 4f;
            squareSprite = false;
            consumeLiquid(hydrogen, 0.01f).boost();
            requirements(Category.production, BuildVisibility.debugOnly, with(rawNethratium, 30));
            researchCost = with(rawNethratium, 150);
            envRequired = envEnabled = Env.space;
        }};
        zincDrill = new UndergroundDrill("tin-drill"){{
            size = 2;
            tier = 3;
            drillTime = 360f;
            envEnabled |= Env.space;
            consumeLiquid(water, 0.08f).boost();

            drillEffect = Fx.mineHuge;
            drillEffectChance = 0.6f;

            requirements(Category.production, with(zinc, 15));
            researchCost = with(zinc, 50);
        }};
/*
        silverDrill = new UndergroundDrill("silver-drill"){{
            size = 2;
            tier = 4;
            drillTime = 300f;
            consumeLiquid(water, 0.1f).boost();

            drillEffect = Fx.mineImpact;

            requirements(Category.production, with(zinc, 10, silver, 10));
        }};
*/
        diamondDrill = new UndergroundDrill("diamond-drill"){{
            size = 3;
            tier = 5;
            drillTime = 210f;
            squareSprite = false;
            consumePower(2f);
            consumeLiquid(tokicite, 0.2f).boost();

            drillEffect = Fx.mineHuge;
            drillEffectChance = 0.3f;

            requirements(Category.production, with(copper, 45, silicon, 75, diamond, 40));
        }};
        vanadiumDrill = new UndergroundDrill("vanadium-drill"){{
            size = 3;
            tier = 6;
            drillTime = 165f;
            consumePower(3f);
            consumeLiquid(tokicite, 0.25f).boost();

            drillEffect = Fx.mineImpact;

            requirements(Category.production, BuildVisibility.debugOnly, with(zinc, 30, copper, 95, silicon, 50, vanadium, 50));
        }};
        oreDetectorSmall = new OreDetector("ore-detector-small"){{
            health = 480;
            size = 2;
            range = 8*8f;
            envRequired = envEnabled = Env.space;
            requirements(Category.production, BuildVisibility.debugOnly, with(aluminium, 25, lithium, 30));
            consumePower(0.3f);
        }};
        oreDetector = new OreDetector("ore-detector"){{
            health = 960;
            size = 3;
            squareSprite = false;
            requirements(Category.production, with(zinc, 50));
            consumePower(0.5f);
            researchCost = with(zinc, 150);
        }};
        oreDetectorReinforced = new OreDetector("ore-detector-reinforced"){{
            health = 2880;
            armor = 3;
            size = 3;
            speed = 0.4f;
            squareSprite = false;
            requirements(Category.production, with(zinc, 125, vanadium, 60));
            consumePower(0.5f);
        }};
        oreDetectorOverclocked = new OreDetector("ore-detector-overclocked"){{
            health = 480;
            size = 3;
            speed = 1.4f;
            effectColor = Color.valueOf("e37f36");
            drillEfficiencyMultiplier = 1.5f;
            squareSprite = false;
            requirements(Category.production, with(zinc, 125, silicon, 60, vanadium, 30));
            consumePower(2f);
        }};
        //endregion
        //region defense
        zincWall = new Wall("tin-wall"){{
            scaledHealth = 800;
            size = 1;
            buildCostMultiplier = 3f;
            requirements(Category.defense, with(zinc, 6));
        }};
        zincWallLarge = new Wall("tin-wall-large"){{
            scaledHealth = 800;
            size = 2;
            buildCostMultiplier = 3f;
            requirements(Category.defense, with(zinc, 24));
        }};
        securityDoor = new AutoDoor("security-door"){{
            scaledHealth = 1250;
            size = 1;
            buildCostMultiplier = 4f;
            requirements(Category.defense, with(zinc, 4, vanadium, 2));
        }};
        diamondWall = new Wall("diamond-wall"){{
            scaledHealth = 1250;
            size = 1;
            buildCostMultiplier = 3f;
            requirements(Category.defense, with(diamond, 6));
        }};
        diamondWallLarge = new Wall("diamond-wall-large"){{
            scaledHealth = 1250;
            size = 2;
            buildCostMultiplier = 3f;
            requirements(Category.defense, with(diamond, 24));
        }};
        vanadiumWall = new Wall("vanadium-wall"){{
            scaledHealth = 1600;
            size = 1;
            buildCostMultiplier = 3f;
            requirements(Category.defense, with(vanadium, 6));
        }};
        vanadiumWallLarge = new Wall("vanadium-wall-large"){{
            scaledHealth = 1600;
            size = 2;
            buildCostMultiplier = 3f;
            requirements(Category.defense, with(vanadium, 24));
        }};
        cuberiumWall = new Wall("cuberium-wall"){{
            scaledHealth = 1200;
            size = 1;
            absorbLasers = true;
            buildCostMultiplier = 3f;
            requirements(Category.defense, BuildVisibility.debugOnly, with(cuberium, 6));
        }};
        cuberiumWallLarge = new Wall("cuberium-wall-large"){{
            scaledHealth = 1200;
            size = 2;
            absorbLasers = true;
            buildCostMultiplier = 3f;
            requirements(Category.defense, BuildVisibility.debugOnly, with(cuberium, 24));
        }};

        helix = new ItemTurret("helix"){{
            scaledHealth = 480;
            size = 2;
            range = 132;
            targetAir = targetGround = true;
            recoil = 1f;
            reload = 30f;
            inaccuracy = 0f;
            shootY = 4f;

            shootSound = Sounds.shootBreach;
            shootEffect = new Effect(8, e -> {
                color(Pal.lighterOrange, Pal.lightOrange, e.fin());
                float w = 1f + 5 * e.fout();
                for (int i = -4; i <= 4; i += 8) {
                    float realRot = e.rotation - 90;
                    Drawf.tri(e.x + Mathf.cosDeg(realRot) * i, e.y + Mathf.sinDeg(realRot) * i, w, 15f * e.fout(), e.rotation);
                    Drawf.tri(e.x + Mathf.cosDeg(realRot) * i, e.y + Mathf.sinDeg(realRot) * i, w, 3f * e.fout(), e.rotation + 180f);
                }
            });
            smokeEffect = new Effect(20f, e -> {
                color(Pal.lighterOrange, Color.lightGray, Color.gray, e.fin());
                for (int i = -4; i <= 4; i += 8) {
                    int finalI = i; // I am disgusted.
                    randLenVectors(e.id, 5, e.finpow() * 6f, e.rotation, 20f, (x, y) -> {
                        Fill.circle(e.x + x + Mathf.cosDeg(e.rotation-90) * finalI, e.y + y + Mathf.sinDeg(e.rotation-90) * finalI, e.fout() * 1.5f);
                    });
                }
            });
            squareSprite = false;

            shoot = new ShootHelix(){{
                mag = 2.5f;
            }};
            drawer = new DrawTurret("lumoni-"){{
                parts.addAll(
                    new RegionPart(){{
                        mirror = false;
                    }},
                    new RegionPart("-side"){{
                        mirror = true;
                        moveX = 1f;
                    }}
                );
            }};
            ammo(
                zinc, new BasicBulletType(3f, 10){{
                    width = 6f; height = 9f;
                    lifetime = 44f;
                    splashDamage = 24;
                    splashDamageRadius = 10;
                    trailColor = frontColor = FOSPal.tin;
                    backColor = FOSPal.tinBack;
                    trailWidth = 1.5f;
                    trailLength = 8;
                    ammoMultiplier = 2f;
                    buildingDamageMultiplier = 0.3f;
                }},
                diamond, new BasicBulletType(10f, 72){{
                    width = 8f; height = 12f;
                    lifetime = 22f;
                    rangeChange = 88f;
                    trailColor = frontColor = FOSPal.diamond;
                    backColor = FOSPal.diamondBack;
                    trailWidth = 1.5f;
                    trailLength = 8;
                    ammoMultiplier = 1f;
                    reloadMultiplier = 0.5f;
                    buildingDamageMultiplier = 0.3f;
                }},
                silicon, new MissileBulletType(3f, 48){{
                    width = 10f; height = 16f;
                    lifetime = 66f;
                    rangeChange = 66f;
                    ammoMultiplier = 1f;
                    buildingDamageMultiplier = 0.3f;

                    homingDelay = 10f;
                    homingRange = 96f;
                    homingPower = 0.15f;

                    trailColor = frontColor = Pal.unitFront;
                    backColor = Pal.unitBack;
                    trailWidth = 1.5f;
                    trailLength = 8;

                    hitSound = Sounds.explosion;
                    despawnSound = Sounds.explosion;
                    despawnShake = 1f;
                    hitEffect = despawnEffect = Fx.flakExplosion;

                    fragBullets = 2;
                    fragBullet = new BasicBulletType(2f, 15){{
                        lifetime = 20f;
                        pierce = true;
                        pierceCap = 2;
                        buildingDamageMultiplier = 0.3f;
                    }};
                }},
                vanadium, new BasicBulletType(4f, 64){{
                    width = 8f; height = 12f;
                    lifetime = 50f;
                    rangeChange = 66f;
                    trailColor = frontColor = Pal.lightishGray;
                    backColor = Pal.gray;
                    trailWidth = 1.5f;
                    trailLength = 8;
                    ammoMultiplier = 2f;
                    buildingDamageMultiplier = 0.3f;
                }}
            );
            consumeCoolant(0.25f).boost();
            requirements(Category.turret, with(zinc, 60, copper, 50));
        }};
        sticker = new ItemTurret("sticker"){{
            scaledHealth = 480;
            size = 2;
            range = 360;
            targetAir = false;
            targetGround = true;
            recoil = 0f;
            reload = 45f;
            inaccuracy = 4f;
            outlineColor = Color.valueOf("302326");
            shootSound = FOSSounds.sticky;
            squareSprite = false;
            consumeLiquid(tokicite, 0.2f);
            ammo(
                zinc, new StickyBulletType(8f, 20, 90){{
                    lifetime = 45f;
                    width = height = 10f;
                    trailColor = FOSPal.tinBack;
                    backColor = FOSPal.tin;
                    frontColor = FOSPal.tokicite;
                    ammoMultiplier = 2f;
                    scaleLife = true;
                    splashDamage = 60;
                    splashDamageRadius = 12f;
                    buildingDamageMultiplier = 0.3f;
                }},
                diamond, new StickyBulletType(8f, 60, 90){{
                    lifetime = 45f;
                    width = height = 10f;
                    trailColor = FOSPal.diamondBack;
                    backColor = FOSPal.diamond;
                    frontColor = FOSPal.tokicite;
                    ammoMultiplier = 3f;
                    scaleLife = true;
                    splashDamage = 75;
                    splashDamageRadius = 8f;
                    buildingDamageMultiplier = 0.3f;
                }}
            );
            drawer = new DrawTurret("lumoni-"){{
                parts.add(
                    new RegionPart(),
                    new RegionPart("-barrel"){{
                        moveY -= 3f;
                        progress = PartProgress.recoil;
                    }}
                );
            }};
            requirements(Category.turret, with(zinc, 75, copper, 50, silicon, 50));
        }};
        sludge = new LiquidTurret("sludge"){{
            health = 2400;
            size = 3;
            range = 270;
            reload = 40f;
            shootCone = 20f;
            inaccuracy = 2f;
            targetGround = targetAir = true;
            liquidCapacity = 60f;

            loopSound = Sounds.none;
            shootSound = FOSSounds.sticky;
            squareSprite = false;

            ammo(
                water, new FragLiquidBulletType(water){{
                    puddleSize = 30f;
                    orbSize = 6f;
                    lifetime = 40f; speed = 8f;
                    damage = 20f;
                    knockback = 2.5f;
                    rangeChange = 50f;
                    ammoMultiplier = 1f/20f;

                    reloadMultiplier = 2f;

                    trailEffect = Fx.wet;
                    trailChance = 0.2f;
                    hitSound = Sounds.stepWater;
                    hitSoundPitch = 0.7f;
                    shootSound = Sounds.stepWater;

                    setDefaults = false;
                    despawnHit = true;
                    fragOnHit = true;
                    fragBullets = 8;
                    fragVelocityMin = 0.6f;
                    fragVelocityMax = 1.4f;
                    fragBullet = new LiquidBulletType(water){{
                        lifetime = 15f; speed = 2f;
                        despawnHit = true;
                        pierce = true;
                        pierceCap = 2;
                        pierceBuilding = false;
                        knockback = 1f;

                        hitSound = Sounds.stepWater;
                        hitSoundVolume = 0.5f;
                        hitSoundPitch = 0.6f;
                    }};
                }},
                oil, new FragLiquidBulletType(oil){{
                    puddleSize = 30f;
                    orbSize = 6f;
                    lifetime = 60f; speed = 4.5f;
                    damage = 10f;
                    knockback = 0.3f;
                    ammoMultiplier = 1f/20f;

                    trailEffect = Fx.oily;
                    trailChance = 0.2f;
                    hitSound = Sounds.stepWater;
                    hitSoundPitch = 0.7f;

                    setDefaults = false;
                    despawnHit = true;
                    fragOnHit = true;
                    fragBullets = 6;
                    fragVelocityMin = 0.6f;
                    fragVelocityMax = 1.4f;
                    fragBullet = new LiquidBulletType(oil){{
                        lifetime = 20f; speed = 1.5f;
                        despawnHit = true;
                        pierce = true;
                        pierceCap = 2;
                        pierceBuilding = false;
                        knockback = 0.2f;

                        hitSound = FOSSounds.sticky;
                        hitSoundVolume = 0.5f;
                        hitSoundPitch = 0.6f;
                    }};
                }},
                tokicite, new FragLiquidBulletType(tokicite){{
                    puddleSize = 30f;
                    orbSize = 6f;
                    lifetime = 60f; speed = 4.5f;
                    damage = 30f;
                    ammoMultiplier = 1f/20f;

                    reloadMultiplier = 2/3f;

                    trailEffect = FOSFx.tokiciteDrop;
                    trailChance = 0.2f;
                    hitSound = FOSSounds.sticky;
                    hitSoundPitch = 0.7f;
                    // TODO: smokeEffect doesn't work for some reason
                    smokeEffect = new Effect(40f, e -> {
                        Draw.color(tokicite.color);

                        randLenVectors(e.id, 4, 18, e.rotation, 25f, (x, y) -> {
                            Fill.circle(x, y, e.fout() * 6f);
                        });

                        Draw.reset();
                    });

                    setDefaults = false;
                    despawnHit = true;
                    fragOnHit = true;
                    fragBullets = 6;
                    fragVelocityMin = 0.6f;
                    fragVelocityMax = 1.4f;
                    fragBullet = new LiquidBulletType(tokicite){{
                        lifetime = 20f; speed = 1.5f;
                        despawnHit = true;
                        pierce = true;
                        pierceCap = 2;
                        pierceBuilding = false;
                        knockback = 0.2f;

                        hitSound = FOSSounds.sticky;
                        hitSoundVolume = 0.5f;
                        hitSoundPitch = 0.6f;
                    }};
                }}
            );

            drawer = new DrawTurret("lumoni-"){{
                parts.add(
                    new RegionPart("-back"){{
                        mirror = true;
                        layerOffset -= 0.001f;
                    }},
                    new RegionPart(){{
                        layerOffset -= 0.001f;
                    }}
                );
            }};
            requirements(Category.turret, with(zinc, 125, silicon, 100, brass, 75));
        }};
        dot = new PowerTurret("dot"){{
            scaledHealth = 480;
            size = 2;
            range = 225f;
            rotateSpeed = 7.5f;
            shootCone = 2f;
            reload = 20f;
            targetAir = targetGround = true;
            squareSprite = false;
            shootY = 6f;

            shootSound = Sounds.beamParallax;
            shootEffect = FOSFx.dotLaserEnd;
            smokeEffect = Fx.none;

            consumePower(2f);
            drawer = new DrawTurret("lumoni-");
            shootType = new RailBulletType(){{
                damage = 16f;
                length = 225f;
                lifetime = 10f;
                pierceDamageFactor = 1f;
                pierceArmor = true;
                hittable = false;

                lineEffect = FOSFx.dotLaserLine;
                endEffect = FOSFx.dotLaserEnd;
                shootSound = Sounds.shootLaser;

                buildingDamageMultiplier = 0.3f;
            }};
            requirements(Category.turret, with(copper, 50, diamond, 75, vanadium, 50));
        }};
        particulator = new ItemTurret("particulator"){{
            health = 2400;
            size = 3;
            range = 240;
            targetAir = targetGround = true;
            recoil = 2;
            reload = 40;
            inaccuracy = 5;
            outlineColor = Color.valueOf("302326");
            shootSound = Sounds.shootSpectre;
            squareSprite = false;
            ammo(
                silicon, new BasicBulletType(4f, 80){{
                    lifetime = 60f * 10;
                    width = 16f; height = 24f;
                    ammoMultiplier = 1;
                    splashDamage = 40f;
                    splashDamageRadius = 32f;
                    knockback = 3.2f;
                    fragOnHit = true;
                    scaleLife = true;
                    buildingDamageMultiplier = 0.3f;

                    backColor = Pal.unitBack;
                    frontColor = trailColor = lightColor = Pal.unitFront;
                    trailEffect = Fx.artilleryTrail;
                    trailWidth = 3.4f;
                    trailLength = 20;
                    hitShake = 4f;
                    hitSound = Sounds.explosionArtillery;
                    hitEffect = despawnEffect = new Effect(30, e -> {
                        // Fx.flakExplosionBig except with different color
                        color(Pal.bulletYellowBack);

                        e.scaled(6, i -> {
                            stroke(3f * i.fout());
                            Lines.circle(e.x, e.y, 3f + i.fin() * 25f);
                        });

                        color(Pal.unitFront);

                        randLenVectors(e.id, 6, 2f + 23f * e.finpow(), (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, e.fout() * 4f + 0.5f);
                        });

                        color(Pal.bulletYellow);
                        stroke(e.fout());

                        randLenVectors(e.id + 1, 4, 1f + 23f * e.finpow(), (x, y) -> {
                            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + e.fout() * 3f);
                        });

                        Drawf.light(e.x, e.y, 60f, Pal.bulletYellowBack, 0.7f * e.fout());
                    });

                    fragBullets = 4;
                    fragVelocityMin = 0.6f;
                    fragVelocityMax = 1.4f;
                    fragBullet = new BasicBulletType(){{
                        damage = 0;
                        speed = 0.8f;
                        lifetime = 60f * 10;
                        drag = 0.048f;
                        width = height = 8f;
                        sprite = "shell";

                        backColor = Pal.unitBack;
                        frontColor = trailColor = lightColor = Pal.unitFront;
                        trailWidth = 1.2f;
                        trailLength = 12;
                        hitEffect = new MultiEffect(Fx.explosion, Fx.blockExplosionSmoke);
                        hitSound = Sounds.explosion;
                        despawnHit = true;
                        hitShake = 3f;

                        splashDamage = 48f;
                        splashDamageRadius = 28f;
                        hitSize = 8f;
                        collidesAir = false;
                        collidesTiles = true;
                        collideTerrain = true;
                        buildingDamageMultiplier = 0.3f;
                    }};
                }},
                vanadium, new BasicBulletType(6f, 160){{
                    lifetime = 40f;
                    width = 16f; height = 24f;
                    ammoMultiplier = 1;
                    knockback = 4f;
                    buildingDamageMultiplier = 0.3f;

                    backColor = vanadium.color.cpy().mul(0.8f);
                    frontColor = trailColor = lightColor = vanadium.color;
                    trailEffect = Fx.artilleryTrail;
                    trailWidth = 3.4f;
                    trailLength = 20;
                    hitShake = 2.5f;
                    hitSound = Sounds.explosion;
                    hitEffect = despawnEffect = Fx.flakExplosionBig;

                    fragOnHit = true;
                    fragBullets = 2;
                    fragRandomSpread = 30f;
                    fragVelocityMin = 0.5f;
                    fragVelocityMax = 1.5f;
                    fragBullet = new BasicBulletType(1.6f, 25){{
                        lifetime = 60f * 5;
                        drag = 0.048f;
                        width = height = 6f;

                        hitEffect = Fx.hitBulletSmall;
                        despawnEffect = Fx.none;
                        backColor = vanadium.color.cpy().mul(0.8f);
                        frontColor = trailColor = lightColor = vanadium.color;
                        trailWidth = 1.2f;
                        trailLength = 12;

                        pierceArmor = true;
                        pierce = true;
                        pierceCap = 2;
                        collidesTiles = true;
                        collideTerrain = true;
                        hittable = false;
                        buildingDamageMultiplier = 0.3f;
                    }};
                }}
            );
            drawer = new DrawTurret("lumoni-");
            consumeCoolant(0.5f).boost();
            coolantMultiplier = 2f;
            requirements(Category.turret, with(zinc, 200, copper, 125, silicon, 175, vanadium, 150));
        }};
        firebird = new LiquidTurret("firebird"){{
            health = 2400;
            size = 3;
            range = 200;
            reload = 1f;
            inaccuracy = 5f;
            shootCone = 30f;
            targetAir = false;
            targetGround = true;
            extinguish = false;
            minWarmup = 0.99f;
            shootSound = Sounds.shootFlame;

            var fire = new MultiEffect(Fx.fire, Fx.fireSmoke);
            var fireLong = new MultiEffect(FOSFx.fireLong, FOSFx.fireSmokeLong);

            ammo(
                arkycite, new LiquidBulletType(arkycite){{
                    lifetime = 50f;
                    speed = 4f;
                    //incendAmount = 5;
                    damage = 15f;
                    pierce = true;
                    pierceCap = 2;
                    despawnHit = true;
                    hittable = false;
                    //scaleLife = true;

                    puddleSize = 5f;
                    puddleAmount = 10f;
                    puddles = 3;
                    orbSize = 4f;

                    hitEffect = fireLong;
                    trailEffect = fire;
                    //trailColor = arkycite.color;
                    trailParam = 6f;
                    trailChance = 0.25f;

                    status = StatusEffects.burning;
                    statusDuration = 180f;
                }},
                oil, new LiquidBulletType(oil){{
                    lifetime = 50f;
                    speed = 4f;
                    incendAmount = 10;
                    incendChance = 1f;
                    damage = 20f;
                    pierce = true;
                    pierceCap = 2;
                    despawnHit = true;
                    hittable = false;
                    //scaleLife = true;

                    puddleSize = 5f;
                    puddleAmount = 10f;
                    puddles = 3;
                    orbSize = 4f;

                    hitEffect = fireLong;
                    trailEffect = fire;
                    //trailColor = oil.color;
                    trailParam = 6f;
                    trailChance = 0.25f;

                    status = StatusEffects.melting;
                    statusDuration = 180f;
                }}
            );
            drawer = new DrawTurret("lumoni-"){{
                parts.add(
                    new RegionPart("-blades"){{
                        progress = PartProgress.warmup;
                        minWarmup = 0.5f;
                        moveY = 2f;
                    }},
                    new RegionPart("-side"){{
                        mirror = true;
                        progress = PartProgress.warmup;
                        minWarmup = 0.5f;
                        moveX = moveY = 1.25f;
                    }}
                );
            }};
            requirements(Category.turret, with(zinc, 100, copper, 75, vanadium, 100));
        }};
        pulse = new TractorBeamTurret("pulse"){{
            health = 2400;
            size = 3;
            range = 160;
            targetAir = targetGround = true;
            retargetTime = 60;
            status = StatusEffects.disarmed;
            statusDuration = 60;
            damage = 0;
            force = 0;
            scaledForce = 0;
            outlineColor = Color.valueOf("302326");
            squareSprite = false;
            consumePower(4);
            requirements(Category.turret, BuildVisibility.debugOnly, with(copper, 300, diamond, 250, silicon, 250, vanadium, 175));
        }};
        breakdown = new ItemTurret("breakdown"){{
            health = 2400;
            size = 3;
            range = 320f;
            targetAir = targetGround = true;
            recoil = 3f;
            shake = 2f;
            reload = 90f;
            ammo(
                nickel, new ShieldPierceBulletType(0.1f){{
                    damage = 400f;
                    shootEffect = Fx.shootBig;
                    hitEffect = Fx.hitBulletColor;
                    smokeEffect = Fx.smokeCloud;
                    trailEffect = Fx.artilleryTrailSmoke;
                    despawnEffect = Fx.shootSmallSmoke;
                    trailSpacing = 20f;
                    speed = 320f;
                    hitShake = 4f;
                    ammoMultiplier = 1f;
                    buildingDamageMultiplier = 0.3f;
                }}
            );
            drawer = new DrawTurret("lumoni-");
            requirements(Category.turret, BuildVisibility.debugOnly, with(copper, 150, silicon, 100, diamond, 75, nickel, 100));
        }};
        rupture = new ItemTurret("rupture"){{
            requirements(Category.turret, BuildVisibility.debugOnly, with(zinc, 1));
            health = 8000;
            size = 4;
            minRange = 300f;
            range = 380f;
            reload = 150;
            recoil = 0f;
            cooldownTime = reload;
            minWarmup = 0.999f;
            rotateSpeed = 1f;
            targetAir = false;
            targetGround = true;
            consumePower(150f);
            shake = 5f;
            squareSprite = false;
            shoot = new ShootMulti(
                    new ShootAlternate(){{
                        shots = 3;
                        shotDelay = 10f;
                        barrels = 1;
                    }},
                    new ShootHelix(){{
                        scl = 1f;
                        mag = 4f;
                    }}
            );
            shootSound = Sounds.shootSmite;
            ammoPerShot = 2;
            ammo(
                    luminium, new RailBulletType(){{
                        length = 400f;
                        damage = 50f;
                        hitColor = Color.valueOf("ff6214");
                        lineEffect = Fx.chainLightning;
                        hitEffect = endEffect = Fx.railHit;
                        shootEffect = Fx.shootTitan;
                        pierceEffect = Fx.railHit;
                        pointEffect = Fx.railTrail;
                        pointEffectSpace = 30f;
                    }}
            );
            drawer = new DrawTurret("lumoni-"){{
                parts.add(new RegionPart("-wing"){{
                    mirror = true;
                    under = true;
                    moveX = -3f;
                    moveY = 2f;
                    moveRot = -25f;
                    progress = PartProgress.warmup;
                    heatProgress = PartProgress.warmup.add(1f).min(PartProgress.warmup);
                    heatColor = Color.red;
                }},
                new RegionPart("-barrel"){{
                    mirror = false;
                    under = true;
                    moveX = 0f;
                    moveY = -5f;
                    progress = PartProgress.recoil;
                    heatProgress = PartProgress.recoil.add(4f).min(PartProgress.recoil);
                    heatColor = Color.red;
                }},
                new RegionPart("-blade"){{
                    mirror = true;
                    under = true;
                    moveX = 5f;
                    moveY = 8f;
                    moveRot = -10f;
                    progress = PartProgress.warmup;
                    heatProgress = PartProgress.warmup.add(1f).min(PartProgress.warmup);
                    heatColor = Color.red;
                }});
            }};
        }};
        thunder = new PowerTurret("thunder"){
            {
                health = 9000;
                size = 5;
                shake = 4f;
                recoil = 7.5f;
                range = 240f;
                reload = 60f;
                targetAir = false;
                targetGround = true;
                minWarmup = 0.99f;
                shootWarmupSpeed = 0.05f;
                shootCone = 20f;
                shootType = tLaser(0.1f, 5, "3030ff",
                    tLaser(0.15f, 4, "25d5ff",
                        tLaser(0.25f, 3, "ffff30",
                            tLaser(0.2f, 2, "dc5b2e",
                                tLaser(0.3f, 1, "ff3030", null)
                            )
                        )
                    )
                );
                shootEffect = Fx.lightningShoot;
                shootSound = Sounds.shootSmite;
                chargeSound = Sounds.chargeLancer;
                consumePower(10f);
                consumeCoolant(2f).boost();
                coolantMultiplier = 0.5f;
                squareSprite = false;
                drawer = new DrawTurret("lumoni-"){{
                    parts.addAll(
                        new RegionPart("-back"){{
                            mirror = true;
                            moveY = 5f;
                            progress = PartProgress.warmup;
                            heatProgress = PartProgress.recoil.add(2f).min(PartProgress.recoil);
                            heatColor = Color.red;
                        }},
                        new RegionPart("-mid"){{
                            mirror = false;
                            moveY = -6f;
                            progress = PartProgress.warmup;
                            heatProgress = PartProgress.warmup.add(1f).min(PartProgress.warmup);
                            heatColor = Color.red;
                        }},
                        new RegionPart("-back-glow"){{
                            mirror = true;
                            moveY = 5f;
                            progress = PartProgress.warmup;
                            heatProgress = PartProgress.warmup.add(1f).min(PartProgress.warmup);
                            heatColor = Color.red;
                        }},
                        new ShapePart(){{
                            circle = true;
                            hollow = true;
                            color = Color.salmon;
                            radius = 0f;
                            radiusTo = 3f;
                            stroke = 0f;
                            strokeTo = 3f;
                            x = 0f; y = 18f;
                            layer = Layer.effect - 0.01f;
                        }}
                    );
                }};
                requirements(Category.turret, BuildVisibility.debugOnly, with(zinc, 250, silver, 300, diamond, 400, silicon, 200, vanadium, 150, nickel, 200));
            }

            //hard-coding time
            @Override
            public void setStats() {
                super.setStats();
                stats.remove(Stat.ammo);

                StatValue stat = table -> {
                    table.row();

                    table.table(Styles.grayPanel, bt -> {
                        bt.left().top().defaults().padRight(3).left();

                        bt.add(Core.bundle.format("bullet.damage", shootType.damage + "~" + (shootType.damage * 10)));
                        bt.row();
                        int val = (int)(shootType.buildingDamageMultiplier * 100 - 100);
                        bt.add(Core.bundle.format("bullet.buildingdamage", (val > 0 ? "[stat]+" : "[negstat]") + Strings.autoFixed(val, 1)));
                        bt.row();
                        bt.add("@bullet.infinitepierce");
                    }).padLeft(0).padTop(5).padBottom(5).growX().margin(10);

                    table.row();
                };

                stats.add(Stat.ammo, stat);
            }

            BulletType tLaser(float dmgMultiplier, int lenMultiplier, String color, BulletType frag) {
                return new LaserBulletType(750f * dmgMultiplier){{
                    speed = 0f; //just in case
                    lifetime = 1f;
                    width = 48f * (1f / lenMultiplier);
                    length = 48f * lenMultiplier;
                    colors = new Color[]{
                        Color.valueOf(color).mul(1, 1, 1, 0.4f),
                        Color.valueOf(color),
                        Color.white
                    };
                    buildingDamageMultiplier = 0.3f;
                    displayAmmoMultiplier = false;
                    collidesAir = false;

                    lightningColor = colors[1];
                    lightningDamage = this.damage * 0.2f;
                    lightningLength = 9;
                    lightningSpacing = 19f + (38f * (lenMultiplier - 1));
                    lightningDelay = 3f;
                    lightningAngle = 20f;
                    lightningAngleRand = 0f;

                    intervalAngle = 0f;
                    intervalSpread = intervalRandomSpread = 0f;
                    bulletInterval = 1f;
                    intervalBullets = 1;
                    intervalBullet = frag;

                    fragOnHit = false;
                    fragAngle = 0f;
                    fragSpread = fragRandomSpread = 0f;
                    fragBullets = 1;
                    fragBullet = this.copy();
                    fragBullet.lifetime = 30;
                    fragBullet.fragBullet = fragBullet.intervalBullet = null;
                }};
            }
        };
        cluster = new ItemTurret("cluster"){{
            scaledHealth = 480;
            size = 4;
            range = 280f;
            reload = 6f;
            inaccuracy = 20f;
            targetAir = targetGround = true;
            recoil = 3f;
            shootSound = Sounds.shootMissileSmall;
            shoot = new ShootAlternate(){{
                barrels = 8;
                spread = 2f;
            }};
            ammo(
                diamond, new MissileBulletType(5f, 5){{
                    lifetime = 56f;
                    width = height = 8f;
                    trailWidth = 3f;
                    trailLength = 15;
                    frontColor = trailColor = FOSPal.diamond;
                    backColor = FOSPal.diamondBack;
                    hitEffect = Fx.blastExplosion;
                    ammoMultiplier = 1f;
                    splashDamage = 120f;
                    splashDamageRadius = 50f;
                    homingPower = 0f;
                    buildingDamageMultiplier = 0.3f;
                    fragBullets = 3;
                    fragBullet = new BasicBulletType(1f, 2.5f){{
                        lifetime = 20f;
                        width = height = 8f;
                        frontColor = FOSPal.diamond;
                        backColor = FOSPal.diamondBack;
                        hitEffect = Fx.explosion;
                        splashDamage = 80f;
                        splashDamageRadius = 38f;
                        buildingDamageMultiplier = 0.3f;
                    }};
                }}
            );
            consumeCoolant(5f).boost();
            coolantMultiplier = 0.25f;
            requirements(Category.turret, BuildVisibility.debugOnly, with(silicon, 500, vanadium, 300, nickel, 250, luminium, 200));
        }};
        judge = new DeathrayTurret("judge1"){{
            scaledHealth = 480;
            size = 8;
            minRange = 200f;
            range = 600f;
            reload = 900f;
            minWarmup = 0.99f;
            hasLiquids = true;
            targetAir = targetGround = true;
            consumePower(150f);
            consumeCoolant(5f);
            liquidCapacity = 450f;
            shootDuration = 600f;
            coolantMultiplier = 0.1f;
            shake = 10f;
            outlineIcon = false;
            squareSprite = false;
            shootSound = Sounds.explosionCore;
            loopSound = Sounds.beamMeltdown;
            shootType = new OhioBeamBulletType(3600f, 18f){{
                buildingDamageMultiplier = 0.3f;
            }};
            lightRadius = 96f;
            drawer = new DrawTurret("e-"){{
                parts.addAll(
                    new RegionPart("-glow"){{
                        color = Color.valueOf("306082");
                        colorTo = Pal.turretHeat;
                        progress = PartProgress.warmup;
                    }},
                    new ShapePart(){{
                        x = -8; y = -8;
                        rotation = 45f;
                        color = Pal.accent;
                        colorTo = Color.clear;
                        progress = PartProgress.reload;
                    }},
                    new ShapePart(){{
                        x = -8; y = 8;
                        rotation = 315f;
                        color = Pal.accent;
                        colorTo = Color.clear;
                        progress = PartProgress.reload;
                    }},
                    new ShapePart(){{
                        x = 8; y = 8;
                        rotation = 225f;
                        color = Pal.accent;
                        colorTo = Color.clear;
                        progress = PartProgress.reload;
                    }},
                    new ShapePart(){{
                        x = 8; y = -8;
                        rotation = 135f;
                        color = Pal.accent;
                        colorTo = Color.clear;
                        progress = PartProgress.reload;
                    }}
                );
            }};
            requirements(Category.turret, BuildVisibility.debugOnly, with(zinc, 3000, silver, 3000, diamond, 2500, silicon, 3000, vanadium, 1500, nickel, 1500, luminium, 1500));
        }};
        newJudge = new NewDeathRayTurret("judge2"){{
            scaledHealth = 480;
            size = 8;
            minRange = 200f;
            range = 600f;
            hasLiquids = true;
            targetAir = targetGround = true;
            loopSound = Sounds.beamMeltdown;
            //FIXME: shootSound = Sounds.corexplode;
            consumePower(200f);
            consumeLiquid(cryofluid, 5f);
            liquidCapacity = 450f;
            shake = 10f;
            outlineIcon = false;
            squareSprite = false;
            lightRadius = 96f;
            shootDuration = 600f;
            chargeTime = 180f;
            shootType = new DeathRayBulletType(){{
                damage = 1000f / 60f;
                raySize = 20f;
                buildingDamageMultiplier = 0.3f;
            }};
            drawer = new DrawMulti(
                    new DrawRegion("-bottom"),
                    new DrawPower("-glow"){{
                        emptyLightColor = Color.valueOf("30608200");
                        fullLightColor = Color.valueOf("306082");
                    }},
                    new DrawLiquidRegion(),
                    new DrawDefault()
            );
            requirements(Category.turret, BuildVisibility.debugOnly, with(zinc, 3000, silver, 3000, diamond, 2500, silicon, 3000, vanadium, 1500, nickel, 1500, luminium, 1500));
        }};
        bugSentry = new PowerTurret("bug-sentry"){{
            scaledHealth = 480;
            size = 2;
            rotate = false;
            rotateSpeed = 0f;
            shootCone = 360;
            inaccuracy = 360;
            shootY = 0f;
            reload = 5;
            range = 320;
            recoil = 0f;
            playerControllable = false;
            buildingFilter = b -> b instanceof TurretBuild;

            forceTeam = Team.get(70);

            shootEffect = smokeEffect = Fx.none;
            shootSound = Sounds.none;
            loopSound = FOSSounds.buzz;

            shoot = new ShootBarrel(){{
                barrels = new float[]{
                    //there's a lot of holes scattered across the whole nest.
                    -3f, 3f, 0,
                    2f, 4f, 0,
                    -5.5f, 3.75f, 0,
                    5.5f, 3.5f, 0,
                    -5.25f, 1f, 0,
                    3f, 1f, 0,
                    -2.5f, -1.75f, 0,
                    5.5f, -3f, 0,
                    3.25f, -3.5f, 0,
                    -3.5f, -3.5f, 0,
                    -1.5f, -3.75f, 0f
                };
            }};

            shootType = new BasicBulletType(){{
                width = 6; height = 12;
                speed = 3; lifetime = 120;

                homingPower = 0.4f;
                homingDelay = 30f;

                damage = 15f;
                pierceArmor = true;

                backColor = trailColor = Color.valueOf("975c43");
                frontColor = Color.valueOf("c89258");
                lightOpacity = 0f;
                layer = Layer.flyingUnitLow;
                hitEffect = despawnEffect = Fx.none;

                trailLength = 4;
                trailWidth = 1;
            }};

            drawer = new DrawTurret("clear-");
            drawTeamOverlay = false;
            outlineColor = Color.clear;

            buildVisibility = BuildVisibility.editorOnly;
        }};

        matrixShieldProj = new PolyForceProjector("matrix-shield-projector"){{
            health = 480;
            size = 3;
            shieldHealth = 500f;
            cooldownNormal = 2f;
            cooldownLiquid = 1.6f;
            cooldownBrokenBase = 0.5f;
            polygon = new float[]{
                -120, -40,
                120, -40,
                120, 40,
                -120, 40
            };
            consumePower(4f);
            requirements(Category.effect, with(diamond, 150, silicon, 200, vanadium, 125));
        }};
        beamMender = new MendBeamProjector("beam-mender"){{
            scaledHealth = 180;
            size = 2;
            range = 7;
            healPercent = 2.5f;
            reload = 60f;
            requirements(Category.effect, with(zinc, 50, silicon, 75, vanadium, 50));
        }};

        landMine = new CamoMine("land-mine"){{
            tileDamage = health; //this is a one-time use mine.
            teamAlpha = 0.1f;
            tendrils = 0;
            shots = 1;
            bullet = new ExplosionBulletType(240f, 20f){{
                shootEffect = Fx.blastExplosion;
            }};
            requirements(Category.effect, with(copper, 30, vanadium, 40));
        }};
        //endregion
        //region distribution
        spaceDuct = new SpaceDuct("space-duct"){{
            health = 10;
            size = 1;
            requirements(Category.distribution, BuildVisibility.debugOnly, with(rawNethratium, 1));
            envRequired = Env.space;
        }};
        spaceRouter = new DuctRouter("space-router"){{
            health = 10;
            size = 1;
            requirements(Category.distribution, BuildVisibility.debugOnly, with(rawNethratium, 3));
            envRequired = Env.space;
        }};
        spaceBridge = new DuctBridge("space-bridge"){{
            health = 10;
            size = 1;
            requirements(Category.distribution, BuildVisibility.debugOnly, with(rawNethratium, 5, rawElithite, 3));
            envRequired = Env.space;
        }};
        itemCatapult = new MassDriver("item-catapult"){{
            health = 480;
            size = 2;
            range = 120f * 8;
            bullet = new MassDriverBolt(){{
                speed = 0.2f;
                lifetime = 2400f;
                damage = 1f;
            }};
            consumePower(1f / 6f);
            requirements(Category.distribution, BuildVisibility.debugOnly, with(aluminium, 120, lithium, 75, silver, 100, titanium, 125));
            envRequired = envEnabled = Env.space;
        }};
        zincBelt = new PipeConveyor("tin-belt"){{
            health = 10;
            speed = 0.058f;
            displayedSpeed = 8f;
            researchCost = with(zinc, 30);
            requirements(Category.distribution, with(zinc, 1));
        }};
        brassBelt = new PipeConveyor("brass-belt"){{
            health = 10;
            speed = 0.087f;
            displayedSpeed = 12f;
            requirements(Category.distribution, with(brass, 1));
        }};
        zincJunction = new Junction("tin-junction"){{
            speed = 16f;
            capacity = 5;
            displayedSpeed = 12f;
            researchCost = with(zinc, 60);
            ((Conveyor) zincBelt).junctionReplacement = this;
            requirements(Category.distribution, with(zinc, 2));
        }};
        zincRouter = new Router("tin-router"){{
            researchCost = with(zinc, 90);
            requirements(Category.distribution, with(zinc, 3));
        }};
        zincDistributor = new Router("tin-distributor"){{
            size = 2;
            researchCost = with(zinc, 120);
            requirements(Category.distribution, with(zinc, 4));
        }};
        zincSorter = new Sorter("tin-sorter"){{
            researchCost = with(zinc, 60, copper, 60);
            requirements(Category.distribution, with(zinc, 2, copper, 2));
        }};
        flowGate = new FlowGate("flow-gate"){{
            researchCost = with(zinc, 60, copper, 60);
            requirements(Category.distribution, with(zinc, 2, copper, 2));
        }};
        zincBridge = new BufferedItemBridge("tin-bridge"){{
            fadeIn = moveArrows = false;
            range = 4;
            speed = 44f;
            arrowSpacing = 6f;
            bufferCapacity = 14;
            researchCost = with(zinc, 150);

            squareSprite = false;

            ((Conveyor) zincBelt).bridgeReplacement = this;
            ((Conveyor) brassBelt).bridgeReplacement = this;
            requirements(Category.distribution, with(zinc, 10));
        }};
        //endregion
        //region liquids
        copperPipe = new Conduit("copper-pipe"){{
            health = 50;
            liquidCapacity = 20f;
            requirements(Category.liquid, with(copper, 2));
        }};
        brassPipe = new ArmoredConduit("brass-pipe"){{
            health = 100;
            liquidCapacity = 20f;
            requirements(Category.liquid, with(brass, 1));
        }};
        fluidJunction = new LiquidJunction("fluid-junction"){{
            health = 50;
            solid = false;
            requirements(Category.liquid, with(zinc, 5, copper, 5));
            ((Conduit)copperPipe).junctionReplacement = this;
            ((Conduit)brassPipe).junctionReplacement = this;
        }};
        fluidBridge = new LiquidBridge("fluid-bridge"){{
            health = 100;
            range = 4;
            liquidCapacity = 20f;
            requirements(Category.liquid, with(zinc, 5, copper, 10));
            ((Conduit)copperPipe).bridgeReplacement = this;
            ((Conduit)brassPipe).bridgeReplacement = this;
        }};
        pneumaticPump = new Pump("pneumatic-pump"){{
            scaledHealth = 200;
            size = 2;
            pumpAmount = 0.1f;
            liquidCapacity = 120f;
            squareSprite = false;
            requirements(Category.liquid, with(zinc, 50, copper, 100));
            researchCostMultiplier = 0.2f;
        }};
        pumpjack = new Pump("pumpjack"){{
            scaledHealth = 60;
            size = 3;
            pumpAmount = 0.25f;
            liquidCapacity = 300f;
            squareSprite = false;
            consumePower(3f);
            requirements(Category.liquid, with(zinc, 150, silicon, 50, copper, 100, vanadium, 75));
        }};
        fluidRouter = new LiquidRouter("fluid-router"){{
            scaledHealth = 75;
            liquidCapacity = 30f;
            requirements(Category.liquid, with(copper, 3));
        }};
        fluidContainer = new LiquidRouter("fluid-container"){{
            scaledHealth = 75;
            size = 2;
            liquidCapacity = 300f;
            requirements(Category.liquid, with(copper, 15, brass, 10));
        }};
        fluidTank = new LiquidRouter("fluid-tank"){{
            scaledHealth = 75;
            size = 3;
            liquidCapacity = 1000f;
            requirements(Category.liquid, with(copper, 50, brass, 50, vanadium, 50));
        }};
        //endregion
        //region power
        copperWire = new PowerWire("copper-wire"){{
            health = 5;
            consumesPower = true;
            consumePower(0.5f / 60f);
            requirements(Category.power, with(copper, 2));

            researchCost = with(copper, 20);
        }};
        brassWire = new PowerWire("brass-wire"){{
            health = 8;
            //does not consume any power
            requirements(Category.power, with(brass, 1));
            researchCost = with(brass, 30);
        }};
        copperWirePole = new PowerWireNode("copper-wire-pole"){{
            health = 50;
            consumesPower = true;
            consumePower(10f / 60f);
            range = 7;
            fogRadius = 1;
            squareSprite = false;
            researchCostMultiplier = 0.5f;
            requirements(Category.power, with(copper, 10));

            ((PowerWire)copperWire).bridgeReplacement = this;
        }};
        brassWirePole = new PowerWireNode("brass-wire-pole"){{
            health = 80;
            //no power consumption
            range = 10;
            fogRadius = 1;
            squareSprite = false;
            researchCostMultiplier = 0.25f;
            requirements(Category.power, with(brass, 20, vanadium, 5));

            ((PowerWire)brassWire).bridgeReplacement = this;
        }};
        windTurbine = new WindTurbine("wind-turbine"){{
            health = 480;
            size = 2;
            powerProduction = 1.6f;
            requirements(Category.power, with(zinc, 125, copper, 75));
            researchCost = with(zinc, 125, copper, 75);

            squareSprite = false;
            clipSize += 56f;
            customShadow = false; // shadows will be drawn through drawers - they need to be above other blocks
            drawer = new DrawMulti(
                new DrawDefault(),

                new DrawRegion("-shadow"){{
                    layer = Layer.blockOver;
                    color = BlockRenderer.shadowColor;
                    drawPlan = false;
                }},
                new DrawRegion("-rotator-shadow", 4f){{
                    x -= 24; y -= 24;
                    layer = Layer.blockOver;
                    color = BlockRenderer.shadowColor;
                    drawPlan = false;
                }},
                new DrawRegion("-top-shadow"){{
                    x -= 24; y -= 24;
                    layer = Layer.blockOver;
                    color = BlockRenderer.shadowColor;
                    drawPlan = false;
                }},

                new DrawRegion("-rotator", 4f, true){{
                    layer = Layer.flyingUnitLow - 1f;
                }},
                new DrawRegion("-top"){{
                    layer = Layer.flyingUnitLow - 0.9f;
                }}
            );
        }};
        steamTurbine = new ConsumeGenerator("steam-turbine"){
            {
                health = 900;
                size = 3;
                liquidCapacity = 60f;
                powerProduction = 15f;
                generateEffect = FOSFx.generatorSmoke;
                effectChance = 0.05f;
                consume(new ConsumeLiquidFlammable(0.4f, 0.2f){{
                    filter = l -> l.flammability >= minFlammability && !l.gas;
                }});
                consumeLiquid(water, 0.5f);
                drawer = new DrawMulti(
                    new DrawRegion("-bottom"),
                    new DrawLiquidTile(arkycite, 8f),
                    new DrawLiquidTile(oil, 8f),
                    new DrawDefault()
                );
                requirements(Category.power, with(zinc, 75, brass, 150, vanadium, 100));
            }

            // ugh
            @Override
            public void setBars() {
                super.setBars();
                removeBar("power");
                addLiquidBar(build -> build.liquids.get(oil) > 0 ? oil : arkycite);
                addBar("power", (GeneratorBuild entity) -> new Bar(() ->
                    Core.bundle.format("bar.poweroutput",
                        Strings.fixed(entity.getPowerProduction() * 60 * entity.timeScale(), 1)),
                    () -> Pal.powerBar,
                    () -> entity.productionEfficiency));
            }
        };
        heatGenerator = new HeatGenerator("heat-generator"){{
            health = 480;
            size = 2;
            heatInput = 14f;
            powerProduction = 3f;
            envEnabled |= Env.space;
            requirements(Category.power, BuildVisibility.debugOnly, with(rawNethratium, 45));
            researchCost = with(rawNethratium, 135);
        }};
/*
        plasmaLauncher = new PlasmaLauncher("plasma-launcher"){{
            health = 1500;
            size = 3;
            envRequired = envEnabled = Env.space;
            requirements(Category.power, with(aluminium, 125, lithium, 90, titanium, 75, cuberium, 50));
            drawer = new DrawMulti(
                new DrawRegion("-base"),
                new DrawDefault()
            );
        }};
*/
        solarPanelMedium = new SolarGenerator("solar-panel-medium"){{
            size = 2;
            powerProduction = 0.5f;
            requirements(Category.power, BuildVisibility.debugOnly, with(lithium, 50, copper, 75, rawElithite, 50));
        }};

        copperBattery = new Battery("copper-battery"){{
            scaledHealth = 120;
            size = 1;
            consumePowerBuffered(3000);
            baseExplosiveness = 1f;
            drawer = new DrawMulti(
                new DrawPower(),
                new DrawDefault()
            );
            requirements(Category.power, with(zinc, 5, copper, 15));
        }};
        brassBattery = new Battery("brass-battery"){{
            scaledHealth = 120;
            size = 2;
            consumePowerBuffered(20000);
            baseExplosiveness = 3f;
            drawer = new DrawMulti(
                new DrawPower(),
                new DrawDefault()
            );
            requirements(Category.power, with(zinc, 25, brass, 60));
        }};
        //endregion
        //region environment & ores
        tokiciteFloor = new Floor("tokicite-floor", 0){{
            drownTime = 360f;
            status = FOSStatuses.tokiciteSlowed;
            speedMultiplier = 0.15f;
            liquidDrop = tokicite;
            isLiquid = true;
            cacheLayer = FOSCacheLayers.tokicite;
            albedo = 1f;
        }};
        cyaniumWater = new Floor("cyanium-water", 4){{
            isLiquid = true;
            status = StatusEffects.wet;
            liquidDrop = water;
            cacheLayer = CacheLayer.water;
            speedMultiplier = 0.8f;
            statusDuration = 50f;
            albedo = 0.9f;
            shallow = true;
            supportsOverlay = true;
        }};
        crimsonStoneWater = new Floor("crimson-stone-water", 4){{
            isLiquid = true;
            status = StatusEffects.wet;
            liquidDrop = water;
            cacheLayer = CacheLayer.water;
            speedMultiplier = 0.8f;
            statusDuration = 50f;
            albedo = 0.9f;
            shallow = true;
            supportsOverlay = true;
        }};
        anniteWater = new Floor("annite-water", 4){{
            isLiquid = true;
            status = StatusEffects.wet;
            liquidDrop = water;
            cacheLayer = CacheLayer.water;
            speedMultiplier = 0.8f;
            statusDuration = 50f;
            albedo = 0.9f;
            shallow = true;
            supportsOverlay = true;
        }};
/*
        blubluWater = new Floor("blublu-water", 4){{
            isLiquid = true;
            status = StatusEffects.wet;
            liquidDrop = water;
            cacheLayer = CacheLayer.water;
            speedMultiplier = 0.8f;
            statusDuration = 50f;
            albedo = 0.9f;
            shallow = true;
            supportsOverlay = true;
        }};
*/
        purpurWater = new Floor("purpur-water", 4){{
            isLiquid = true;
            status = StatusEffects.wet;
            liquidDrop = water;
            cacheLayer = CacheLayer.water;
            speedMultiplier = 0.8f;
            statusDuration = 50f;
            albedo = 0.9f;
            shallow = true;
            supportsOverlay = true;
        }};
        quartumWater = new Floor("quartum-water", 4){{
            isLiquid = true;
            status = StatusEffects.wet;
            liquidDrop = water;
            cacheLayer = CacheLayer.water;
            speedMultiplier = 0.8f;
            statusDuration = 50f;
            albedo = 0.9f;
            shallow = true;
            supportsOverlay = true;
        }};

        cyanium = new Floor("cyanium", 4);
        cyaniumWall = new StaticWall("cyanium-wall"){{
            cyaniumWater.asFloor().wall = this;
        }};
/*      TODO: this sucks
        cyaniumAlt = new Floor("cyanium-alt"){{
            variants = 4;
            wall = cyaniumWall;
        }};
*/
        crimsonStone = new Floor("crimson-stone", 4);
        crimsonStoneWall = new StaticWall("crimson-stone-wall"){{
            crimsonStoneWater.asFloor().wall = this;
        }};
        elithite = new Floor("elithite", 4){{
            itemDrop = rawElithite;
        }};
        elithiteWall = new StaticWall("elithite-wall");
        elbium = new Floor("elbium", 4){{
            itemDrop = rawElbium;
        }};
        elbiumWall = new StaticWall("elbium-wall");
        nethratium = new Floor("nethratium", 4){{
            itemDrop = rawNethratium;
        }};
        nethratiumWall = new StaticWall("nethratium-wall");
        annite = new Floor("annite", 4);
        anniteWall = new StaticWall("annite-wall"){{
            anniteWater.asFloor().wall = this;
        }};
/*
        blublu = new Floor("blublu", 4);
        blubluWall = new StaticWall("blublu-wall"){{
            blubluWater.asFloor().wall = this;
        }};
*/
        purpur = new Floor("purpur", 4);
        purpurWall = new StaticWall("purpur-wall"){{
            purpurWater.asFloor().wall = this;
        }};
        murmur = new Floor("murmur", 4);
        murmurWall = new StaticWall("murmur-wall"){{
            variants = 0;
        }};
        calcite = new Floor("calcite", 4){{
            cacheLayer = FOSCacheLayers.calcite;
        }};
        calciteWall = new StaticWall("calcite-wall"){{
            variants = 2;
        }};
        alienMoss = new OverlayFloor("alien-moss");

        oreAluminium = new OreBlock("ore-aluminium-surface"){{
            itemDrop = aluminium;
            // this is stupid - can't place this on shallow water without it.
            needsSurface = false;
        }};
        oreZinc = new UndergroundOreBlock("ore-tin"){{
            drop = zinc;
        }};
        oreZincSurface = new OreBlock("ore-tin-surface"){{
            itemDrop = zinc;
            // this is stupid x2.
            needsSurface = false;
        }};
        oreZincDeep = new OreBlock("ore-tin-deep"){{
            itemDrop = zinc;
        }};
        oreSilver = new UndergroundOreBlock("ore-silver"){{
            drop = silver;
        }};
        oreSilverDeep = new OreBlock("ore-silver-deep"){{
            itemDrop = silver;
        }};
        oreLithium = new OreBlock("ore-lithium"){{
            itemDrop = lithium;
        }};
        oreDiamond = new OreBlock("ore-diamond"){{
            itemDrop = diamond;
            // this is stupid x3
            needsSurface = false;
        }};
        oreVanadium = new UndergroundOreBlock("ore-vanadium"){{
            drop = vanadium;
        }};
        oreVanadiumDeep = new OreBlock("ore-vanadium-deep"){{
            itemDrop = vanadium;
        }};
/*
        oreIridium = new UndergroundOreBlock("ore-iridium"){{
            drop = nickel;
        }};
*/
        oreLuminium = new AnimatedOreBlock("ore-luminium", FOSShaders.los){{
            itemDrop = luminium;
            variants = 3;
            emitLight = true;
            lightColor = FOSPal.luminium1.cpy().a(0.3f);
            lightRadius = 18f;
        }};
        hiveFloor = new Floor("hive"){{
            variants = 5;
            walkSound = Sounds.plantBreak;
            placeableOn = false;
            speedMultiplier = 0.8f;
        }};
        bugSpawn = new BugSpawn("bug-spawn"){{
            scaledHealth = 400;
            size = 3;
            interval = 30 * 60;
            drawTeamOverlay = false;
            customShadow = true;
            createRubble = false;
            unitCapModifier = 15;

            forceTeam = Team.get(70);
        }};
	    ashStone = new Floor("ash-stone", 4);
	    ashStoneCraters = new Floor("ash-stone-craters", 4);
	    ashStoneWall = new StaticWall("ash-stone-wall"){{
            variants = 3;
            ashStone.asFloor().wall = ashStoneCraters.asFloor().wall = this;
        }};
	    quartum = new Floor("quartum", 4);
	    quartumWall = new StaticWall("quartum-wall");

        concreteEmpty = new Floor("concrete-empty", 0){{
            speedMultiplier = 1.1f;
        }};

        class ConcreteFloor extends Floor {
            ConcreteFloor(String name, int variants) {
                super(name, variants);
                blendGroup = concreteEmpty;
                speedMultiplier = 1.1f;
            }
        }
        concreteFull = new ConcreteFloor("concrete-full", 0);
        concreteT = new ConcreteFloor("concrete-t", 0);
        concreteB = new ConcreteFloor("concrete-b", 0);
        concreteL = new ConcreteFloor("concrete-l", 0);
        concreteR = new ConcreteFloor("concrete-r", 0);
        concreteTL = new ConcreteFloor("concrete-tl", 0);
        concreteTR = new ConcreteFloor("concrete-tr", 0);
        concreteBL = new ConcreteFloor("concrete-bl", 0);
        concreteBR = new ConcreteFloor("concrete-br", 0);
        concreteWall = new StaticWall("concrete-wall");

        softbush = new WobbleProp("softbush"){{
            variants = 3;
            annite.asFloor().decoration = this;
            breakSound = Sounds.plantBreak;
        }};
        calciteCrystal = new Prop("calcite-crystal"){{
            variants = 0;
            calcite.asFloor().decoration = this;
            customShadow = true;
            //size = 2;
            //cacheLayer = FOSCacheLayers.calciteCrystals;
        }};
        calciteMineral = new Prop("calcite-mineral"){{
            variants = 0;
            customShadow = true;
            //size = 3;
            //cacheLayer = FOSCacheLayers.calciteCrystals;
        }};
        blueTree = new ImprovedTreeBlock("blue-tree"){{
            // for visual elevation
            shadowOffset = -7f;
        }};
        ashStoneBoulder = new Prop("ash-stone-boulder"){{
            variants = 3;
            ashStone.asFloor().decoration = ashStoneCraters.asFloor().decoration = this;
        }};
	    quartumBoulder = new Prop("quartum-boulder"){{
            variants = 3;
            quartum.asFloor().decoration = this;
        }};
        cyaniumBush = new WobbleProp("cyanium-bush"){
            {
                variants = 0;
                layer = Layer.blockOver + 0.1f;
                cyanium.asFloor().decoration = this;
                customShadow = true;
            }

            @Override
            public void drawBase(Tile tile) {
                var region = variants > 0 ? variantRegions[Mathf.randomSeed(tile.pos(), 0, Math.max(0, variantRegions.length - 1))] : this.region;

                Draw.z(layer);
                Draw.rectv(region, tile.worldx(), tile.worldy(), region.width * region.scl(), region.height * region.scl(), 0, vec -> vec.add(
                    Mathf.sin(vec.y*3 + Time.time, wscl, wmag) + Mathf.sin(vec.x*3 - Time.time, 70 * wtscl, 0.8f * wmag2),
                    Mathf.cos(vec.x*3 + Time.time + 8, wscl + 6f, wmag * 1.1f) + Mathf.sin(vec.y*3 - Time.time, 50 * wtscl, 0.2f * wmag2)
                ));
            }
        };
        cyaniumGrass = new WobbleProp("cyanium-grass"){{
            variants = 3;
            customShadow = true;
        }};

        //endregion
        //region units
        upgradeCenter = new UpgradeCenter("upgrade-center"){{
            health = 1500;
            size = 3;
            solid = true;
            squareSprite = false;
            consumePower(3f);
            researchCost = with(zinc, 125, copper, 100);
            requirements(Category.units, with(zinc, 250, copper, 200));
            drawer = new DrawMulti(
                new DrawDefault(),
                new DrawFlame()
                // -top region is drawn inside draw() method
            );
        }};
        destroyerFactory = new UnitFactory("destroyer-factory"){{
            scaledHealth = 120;
            size = 3;
            configurable = false;
            consumePower(5f);
            requirements(Category.units, with(zinc, 100, copper, 75, silicon, 150));
            plans.add(
                new UnitPlan(FOSUnitTypes.assault, 20f * 60, with(silicon, 15, copper, 15))
            );

            regionSuffix = "-lumoni";
        }};
        eliminatorFactory = new UnitFactory("eliminator-factory"){{
            scaledHealth = 120;
            size = 3;
            configurable = false;
            consumePower(5f);
            requirements(Category.units, with(zinc, 100, copper, 75, silicon, 150));
            plans.add(
                new UnitPlan(FOSUnitTypes.radix, 20f * 60, with(silicon, 15, diamond, 10))
            );

            regionSuffix = "-lumoni";
        }};
        injectorFactory = new UnitFactory("injector-factory"){{
            scaledHealth = 120;
            size = 3;
            configurable = false;
            consumePower(5f);
            requirements(Category.units, with(zinc, 100, copper, 75, silicon, 150));
            plans.add(
                new UnitPlan(FOSUnitTypes.sergeant, 20f * 60, with(silicon, 15, zinc, 20))
            );

            regionSuffix = "-lumoni";
        }};
        simpleReconstructor = new Reconstructor("simple-reconstructor"){{
            scaledHealth = 160;
            size = 4;
            consumePower(8f);
            consumeItems(with(silicon, 50, diamond, 35));
            upgrades.addAll(
                new UnitType[]{assault, abrupt},
                new UnitType[]{radix, foetus},
                new UnitType[]{sergeant, lieutenant}
            );
            constructTime = 60f * 25;
            requirements(Category.units, with(copper, 150, silicon, 150, vanadium, 100));

            regionSuffix = "-lumoni";
        }};
/*
        droidConstructor = new OverdriveDroneCenter("droid-constructor"){{
            scaledHealth = 120;
            size = 3;
            unitsSpawned = 2;
            droneConstructTime = 1 * Time.toMinutes;
            droneRange = 80f;
            droneType = testOverdrive;
            requirements(Category.units, BuildVisibility.debugOnly, with(brass, 275, silicon, 400, nickel, 150));
        }};
*/
        draugFactory = new MinerUnitFactory("draug-factory"){{
            scaledHealth = 60;
            size = 4;
            consumePower(2);
            unitRequirements = with();
            maxSpawn = 1;
            unitType = draug;
            produceTime = 1200f;
            requirements(Category.units, with(zinc, 150, copper, 250, diamond, 50));
        }};
        //endregion
        //region storage
        coreColony = new DetectorCoreBlock("core-colony"){{
            //no radar
            radarRange = 0f;
            configurable = false;

            health = 1920;
            size = 2;
            breakable = true;
            itemCapacity = 0;
            unitCapModifier = 0;
            squareSprite = false;
            requirements(Category.effect, BuildVisibility.debugOnly, with(zinc, 1500));
        }};
        coreFortress = new DetectorCoreBlock("core-fortress"){{
            scaledHealth = 200; // 3200 total
            size = 4;
            unitCapModifier = 7;
            itemCapacity = 2500;
            unitType = FOSUnitTypes.lord;
            squareSprite = false;
            alwaysUnlocked = true;
            requirements(Category.effect, with(zinc, 2000, copper, 1250));
        }};
        coreCity = new DetectorCoreBlock("core-city"){{
            scaledHealth = 210; // 5250 total
            size = 5;
            unitCapModifier = 10;
            itemCapacity = 5000;
            unitType = FOSUnitTypes.king;
            squareSprite = false;
            researchCostMultiplier = 0.1f;

            radarRange = 30f * 8f;
            radarCone = 30f;
            speed = 0.6f;

            requirements(Category.effect, with(zinc, 2500, copper, 2000, diamond, 750, silicon, 2500, vanadium, 1500));
        }};
        coreMetropolis = new DetectorCoreBlock("core-metropolis"){{
            scaledHealth = 180; // 8820 total
            size = 7;
            unitCapModifier = 14;
            itemCapacity = 8000;
            unitType = FOSUnitTypes.king; //TODO: replace
            squareSprite = false;
            requirements(Category.effect, BuildVisibility.debugOnly, with(zinc, 150000));
        }};
        zincUnloader = new Unloader("zinc-unloader"){{
            health = 60;
            size = 1;
            speed = 60f / 8f;
            squareSprite = false;
            requirements(Category.effect, with(zinc, 20, copper, 25));
        }};
        smallCrate = new StorageBlock("small-crate"){{
            scaledHealth = 400;
            size = 2;
            itemCapacity = 200;
            coreMerge = false;
            squareSprite = false;
            requirements(Category.effect, with(zinc, 300, silicon, 75));
        }};
        //endregion
        //region special
        nukeLauncher = new NukeLauncher("rocket-silo"){{
            health = 7500;
            size = 5;
            hasItems = true;
            itemCapacity = 500;
            breakable = true;
            solid = true;
            update = true;
            configurable = true;
            consumePower(15);
            consumeItems(with(lead, 500, graphite, 500, silicon, 500, thorium, 500, surgeAlloy, 500));
            requirements(Category.effect, BuildVisibility.debugOnly, with(lead, 5000, silicon, 5000, titanium, 3500, thorium, 2500, phaseFabric, 1500, surgeAlloy, 1500));
        }};
        bigBoy = new GiantNukeLauncher("big-boy"){{
            health = 20000;
            size = 9;
            hasItems = true;
            itemCapacity = 5000;
            breakable = true;
            solid = true;
            update = true;
            configurable = true;
            buildCostMultiplier = 0.5f;
            consumePower(60);
            consumeItems(with(titanium, 5000, zinc, 5000, silver, 5000));
            requirements(Category.effect, BuildVisibility.debugOnly, with(aluminium, 10000, rawElithite, 8000, zinc, 16000, silver, 15000, titanium, 10000, cuberium, 8000));
        }};
        cliffDetonator = new CliffExplosive("cliff-detonator"){{
            health = 40;
            size = 1;
            requirements(Category.effect, BuildVisibility.debugOnly, with(titanium, 75, lithium, 150));
        }};
        surfaceDetonator = new SurfaceExplosive("surface-detonator"){{
            health = 160;
            size = 3;
            hasItems = true;
            itemCapacity = 15;
            consumeItem(sulphur, 15);
            requirements(Category.effect, with(diamond, 50, brass, 50, vanadium, 50));
        }};
        orbitalAccelerator = new OrbitalAccelerator("orbital-accelerator"){{
            health = 5000;
            size = 5;
            envEnabled |= Env.space;
            hasPower = true;
            hasLiquids = true;
            liquidCapacity = 300;
            buildCostMultiplier = 0.2f;
            consumePower(10f);
            consumeLiquid(hydrogen, 300);
            launchBlock = coreFortress;
            requirements(Category.effect, BuildVisibility.debugOnly, with(aluminium, 5000, titanium, 3000, lithium, 2500, zinc, 2500, copper, 2000, cuberium, 2000));
        }};
        archiveBlock = new ArchiveBlock("archive-block"){{
            size = 5;
        }};
/*
        mechResearchCore = new ResearchCore("mech-research-core"){{
            scaledHealth = 160;
            size = 3;
            hasPower = true;
            acceptsPayload = true;
            outputsPayload = false;
            consumePower(3f);
            requirements(Category.effect, BuildVisibility.debugOnly, with(zinc, 250, silver, 300, silicon, 150));
        }};
*/

        itemDisplay = new ItemDisplay("item-display"){{
            health = 480;
            size = 3;
            squareSprite = false;
            requirements(Category.logic, with(zinc, 25, copper, 25, silicon, 50));
        }};
        lantern = new LightBlock("lantern"){{
            health = 40;
            size = 1;
            radius = 80f;
            consumePower(0.05f);
            requirements(Category.logic, with(silicon, 10, diamond, 10));
        }};

        liquidConveyor = new LiquidConveyor("l-c"){{
            requirements(Category.distribution, BuildVisibility.debugOnly, with(Items.copper, 1));
            health = 45;
            speed = 0.03f;
            displayedSpeed = 4.2f;
            researchCost = with(Items.copper, 5);
        }};

        soontm = new PlaceholderBlock();
        citadelSpawner = new WaveSpawnerBlock("citadel-spawner"){{
            size = 4;
            unitType = citadel;
            wave = 10;
            spawnDelay = 300f;
            customShadow = true;
            buildVisibility = BuildVisibility.editorOnly;
            animationEffects = new Effect[]{FOSFx.citadelSteam, Fx.smokeCloud};
            drawer = new DrawMulti(
                new DrawPistons(){{
                    suffix = "-arm";
                    sides = 2;
                    lenOffset = 5f;
                    sinScl = 1f;
                    sinMag = 16f;
                }},
                new DrawDefault(),
                new DrawRegion("-cannon"){{
                    x = -8; y = -10;
                }},
                new DrawRegion("-cannon"){{
                    x = 8; y = -10;
                }}
            );
        }};

        metalFoorOrbitFloorPlacer = new OrbitFloorPlacer("metal-floor-orbit-floor-placer", Blocks.metalFloor){{
            requirements(Category.effect, with(copper, 1));
            alwaysUnlocked = true;
        }};

        orbitalPlatformDeconstructor = new OrbitFloorPlacer("orbit-floor-deconstructor", Blocks.empty){{
            requirements(Category.effect, with());
            ignoreBuildDarkness = false; // Must be used on existing floors, obviously
            buildTime = 0.5f;
            alwaysUnlocked = true;
        }};
    }
}
