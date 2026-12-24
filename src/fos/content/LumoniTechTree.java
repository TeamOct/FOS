package fos.content;

import arc.struct.Seq;
import fos.type.WeaponSet;
import mindustry.type.*;

import static fos.content.FOSBlocks.*;
import static fos.content.FOSFluids.tokicite;
import static fos.content.FOSItems.*;
import static fos.content.FOSObjectives.*;
import static fos.content.FOSSectors.*;
import static fos.content.FOSStatuses.bestiary;
import static fos.content.FOSUnitTypes.*;
import static fos.content.FOSUnitTypes.citadel;
import static fos.content.FOSWeaponModules.*;
import static mindustry.content.Items.*;
import static mindustry.content.Liquids.water;
import static mindustry.content.TechTree.*;
import static mindustry.game.Objectives.*;

public class LumoniTechTree {
    public static void load() {
        FOSPlanets.lumoni.techTree = nodeRoot("@planet.fos-lumoni.name", coreFortress, true, () -> {
            // CORES
            node(coreCity, () ->
                soontm()
/*
                node(coreMetropolis)
*/
            );

            // TRANSPORT. TODO
            node(zincBelt, () -> {
                node(brassBelt);
                node(zincJunction, () ->
                    node(zincRouter, () -> {
                        node(zincDistributor);
                        node(zincSorter, () ->
                            node(flowGate)
                        );
                        node(zincBridge);
                    })
                );
                node(smallCrate, () -> {
                    node(zincUnloader);
                });
            });

            // POWER. TODO
            node(windTurbine, () -> {
                node(zincWire, () -> {
                    node(zincWirePole);
                    node(copperWire, () -> {
                        node(copperWirePole);
                        node(brassWire, () -> {
                            node(brassWirePole);
                        });
                    });
                });
                node(copperBattery, () ->
                    node(brassBattery)
                );
                node(beamMender, () -> {
                    soontm();
                });
                soontm();
            });

            // WALLS
            node(zincWall, () -> {
                node(zincWallLarge);
                node(diamondWall, () -> {
                    node(diamondWallLarge);
                    node(vanadiumWall, () -> {
                        node(vanadiumWallLarge);
                        soontm();
                    });
                });
            });

            // UNIT FACTORIES. TODO
            node(destroyerFactory, Seq.with(new SectorComplete(intruders)), () -> {
                node(assault, ItemStack.with(), Seq.with(new Research(destroyerFactory)), () -> {
                    soontm();
/*
                    node(abrupt, Seq.with(new Research(simpleReconstructor)), () -> {
                        soontm();
                    });
*/
                });
            });
            node(eliminatorFactory, ItemStack.with(), Seq.with(new Research(destroyerFactory)), () -> {
                node(radix, ItemStack.with(), Seq.with(new Research(eliminatorFactory)), () -> {
                    soontm();
/*
                    node(foetus, Seq.with(new Research(simpleReconstructor)), () -> {
                        soontm();
                    });
*/
                });
            });
            node(injectorFactory, ItemStack.with(), Seq.with(new Research(destroyerFactory)), () -> {
                node(sergeant, ItemStack.with(), Seq.with(new Research(injectorFactory)), () -> {
                    soontm();
/*
                    node(lieutenant, Seq.with(new Research(simpleReconstructor)), () -> {
                        soontm();
                    });
*/
                });
            });
/*
            node(simpleReconstructor, Seq.with(new OnSector(conflict)), () -> {
                soontm();
            });
*/

            // DEFENCE
            node(helix, Seq.with(new OnSector(rwf), new FindInArchives()), () -> {
                node(sticker, Seq.with(new FindInArchives()), () -> {
                    node(sludge, Seq.with(new FindInArchives()), () -> {
                        //node(firefly, /* TODO: sector handicap */ () -> {});
                    });
                    node(particulator, () -> {
                        soontm();
                        //node(cluster)
                    });
                });
                node(dot, () -> {
                    soontm();
                    node(landMine, () -> {
                        node(matrixShieldProj);
                    });
/*
                    node(pulse);
                    node(thunder, () -> {
                        //TODO: make them researchable at the same time
                        node(judge);
                        node(newJudge);
                    });
*/
                });
            });

            // DRILLS
            node(crudeDrill, () -> {
                node(improvedDrill, Seq.with(new OnSector(rwf)), () -> {
/*
                    node(draugFactory, Seq.with(new SectorComplete(zincMiningSite)), () ->
                        node(draug, ItemStack.with(), Seq.with(new Research(draugFactory)), () -> {})
                    );
*/
                    soontm();
/*
                    node(proficientDrill));
*/
                });
            });

            // UNDERGROUND DRILLS
            node(zincDrill, () ->
                node(diamondDrill, Seq.with(new OnSector(intruders)), () -> {
                    node(surfaceDetonator);
                    soontm();
                })
            );

            // FLUID BLOCKS
            node(pneumaticPump, () -> {
                node(capsuleLoader, () -> {
                    node(capsuleUnloader);
                });
                node(pumpjack);
                node(copperPipe, () -> {
                    node(brassPipe);
                    node(fluidRouter, () -> {
                        node(fluidContainer, () -> {
                            node(fluidTank);
                        });
                    });
                    node(fluidJunction, () ->
                        node(fluidBridge)
                    );
                });
            });

            // ORE DETECTORS
            node(oreDetector, () -> {
                node(oreDetectorOverclocked);
                node(oreDetectorReinforced);
            });

            // FACTORIES. TODO
            node(siliconSynthesizer, Seq.with(new OnSector(rwf)), () -> {
                node(brassSmelter, () -> {
                    soontm();
/*
                    node(arkyciteRefinery, (sector handicap), () -> {
                        // TODO: a certain other refinery block
                        soontm();
                    });
*/
                });
            });

            // LOGIC BLOCKS
            node(itemDisplay, () -> {
                node(lantern);
            });

            // CORE UNIT WEAPON MODULES
            node(upgradeCenter, () -> {
                //RIFLES
                weaponNode(standard1, () ->
                    weaponNode(standard2, () ->
                        weaponNode(standard3, () ->
                            soontm())
                    )
                );
/*
                            weaponNode(standard4, TODO: sector handicap,
                                () ->
                                weaponNode(standard5, () -> {}
                                )
                            )
                        )
                    )
                );
*/

                //SHOTGUNS
                weaponNode(shotgun1, Seq.with(new SectorComplete(FOSSectors.citadel)), () ->
                    weaponNode(shotgun2, () ->
                        weaponNode(shotgun3, () ->
                            soontm()
                        )
                    )
                );
/*
                            weaponNode(shotgun4, *//* TODO: sector handicap *//* () ->
                                weaponNode(shotgun5, () -> {}
                                )
                            )
                        )
                    )
                );
*/
                //TODO: artillery
                soontm();
                // SUPPORT
                weaponNode(support1, Seq.with(new SectorComplete(rwf)), () ->
                    weaponNode(support2, () ->
                        weaponNode(support3, () ->
                            soontm()
                        )
                    )
                );
                // BOSS-SPECIFIC WEAPONS
                weaponNode(legionFabricator, Seq.with(new DefeatBoss(legion)), () -> {
                    weaponNode(citadelStickyLauncher, Seq.with(new DefeatBoss(citadel)), () -> {
                        soontm();
                    });
                });
            });

            // ITEMS
            nodeProduce(zinc, () -> {
                node(quartz, () -> {
                    nodeProduce(silicon, Seq.with(new Research(siliconSynthesizer)), () -> {});
                });
                nodeProduce(diamond, () -> {
                    nodeProduce(vanadium, () -> {
                        soontm();
/*
                        nodeProduce(sulphur, Seq.with(new Research(arkyciteRefinery)), () -> {});
*/
                        soontm();
/*
                        nodeProduce(nickel)
*/
                    });
                });
                nodeProduce(copper, () ->
                    nodeProduce(brass, () -> {})
                );
            });

            // FLUIDS
            nodeProduce(water, () -> {
                nodeProduce(tokicite, () -> {});
                soontm();
/*
                nodeProduce(arkycite, () -> {
                    nodeProduce(oil, () -> {});
                });
*/
            });

            // SECTORS
            node(awakening, () -> {
                node(rwf, Seq.with(new SectorComplete(awakening)), () -> {
                    node(intruders, Seq.with(new SectorComplete(rwf)), () -> {
                        soontm();
/*
                        node(conflict, Seq.with(new SectorComplete(intruders)), () -> {
                            soontm();
                        });
*/
/*
                        node(zincMiningSite, Seq.with(new SectorComplete(intruders)), () -> {
                            soontm();
                        });
*/
                        node(hostiles, Seq.with(new SectorComplete(intruders)), () -> {});
                    });
                    node(FOSSectors.citadel, Seq.with(new SectorComplete(rwf)), () -> {
                        soontm();
                    });
                });
            });

            // INSECT/DRONE BESTIARY
            node(bestiary, Seq.with(new SectorComplete(awakening)), () -> {
                bugNode(bugSmall, 20, () -> {
                    bugNode(bugMedium, 15, () -> {
                        bugNode(grain, 3, () -> {
                            soontm();
                        });
                    });
                });
                bugNode(spewer, 20, () -> {
                    bugNode(purger, 15, () -> {
                        soontm();
                    });
                });
                bugNode(bugWorker, 5, () -> {
                    bugNode(bugScout, 5, () -> {});
                });

                bossNode(legion, () -> {
                    node(legionnaire, Seq.with(new DefeatBoss(legion)), () -> {});
                    bossNode(FOSUnitTypes.citadel, () -> {
                        soontm();
                    });
                });
            });
        });
    }
    
    public static void soontm() {
        node(soontm, Seq.with(new TBDObjective()), () -> {});
    }

    public static void bugNode(UnitType type, int amount, Runnable node) {
        node(type, Seq.with(new DefeatBugs(type, amount)), node);
    }

    public static void bossNode(UnitType type, Runnable node) {
        node(type, Seq.with(new DefeatBoss(type)), node);
    }

    public static void weaponNode(WeaponSet set) {
        weaponNode(set, () -> {});
    }

    public static void weaponNode(WeaponSet set, Runnable node) {
        weaponNode(set, new Seq<>(), node);
    }

    public static void weaponNode(WeaponSet set, Seq<Objective> objectives, Runnable node) {
        for (ItemStack stack : set.reqs) {
            objectives.add(new Research(stack.item));
        }

        node(set, objectives, node);
    }
}
