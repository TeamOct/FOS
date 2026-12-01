package fos.content;

import arc.struct.Seq;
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
import static mindustry.content.Liquids.*;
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
                    node(abrupt, Seq.with(new Research(simpleReconstructor)), () -> {
                        soontm();
                    });
                });
            });
            node(eliminatorFactory, ItemStack.with(), Seq.with(new Research(destroyerFactory)), () -> {
                node(radix, ItemStack.with(), Seq.with(new Research(eliminatorFactory)), () -> {
                    node(foetus, Seq.with(new Research(simpleReconstructor)), () -> {
                        soontm();
                    });
                });
            });
            node(injectorFactory, ItemStack.with(), Seq.with(new Research(destroyerFactory)), () -> {
                node(sergeant, ItemStack.with(), Seq.with(new Research(injectorFactory)), () -> {
                    node(lieutenant, Seq.with(new Research(simpleReconstructor)), () -> {
                        soontm();
                    });
                });
            });
            node(simpleReconstructor, Seq.with(new OnSector(conflict)), () -> {
                soontm();
            });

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
                    node(draugFactory, Seq.with(new SectorComplete(zincMiningSite)), () ->
                        node(draug, ItemStack.with(), Seq.with(new Research(draugFactory)), () -> {})
                    );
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
                node(standard1, () ->
                    node(standard2, () ->
                        node(standard3, () ->
                            soontm())
                    )
                );
/*
                            node(standard4, TODO: sector handicap,
                                () ->
                                node(standard5, () -> {}
                                )
                            )
                        )
                    )
                );
*/

                //SHOTGUNS
                node(shotgun1, Seq.with(new SectorComplete(FOSSectors.citadel)), () ->
                    node(shotgun2, () ->
                        node(shotgun3, () ->
                            soontm()
                        )
                    )
                );
/*
                            node(shotgun4, *//* TODO: sector handicap *//* () ->
                                node(shotgun5, () -> {}
                                )
                            )
                        )
                    )
                );
*/
                //TODO: artillery
                soontm();
                // SUPPORT
                node(support1, Seq.with(new SectorComplete(rwf)), () ->
                    node(support2, () ->
                        node(support3, () ->
                            soontm()
                        )
                    )
                );
                // BOSS-SPECIFIC WEAPONS
                node(legionFabricator, Seq.with(new DefeatBoss(legion)), () -> {
                    node(citadelStickyLauncher, Seq.with(new DefeatBoss(citadel)), () -> {
                        soontm();
                    });
                });
            });

            // ITEMS
            nodeProduce(zinc, () -> {
                nodeProduce(diamond, () -> {
                    node(quartz, Seq.with(new Research(siliconSynthesizer)), () -> {
                        nodeProduce(silicon, () -> {});
                    });
                    nodeProduce(vanadium, () -> {
                        nodeProduce(sulphur, Seq.with(new Research(arkyciteRefinery)), () -> {});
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
                nodeProduce(arkycite, () -> {
                    nodeProduce(oil, () -> {});
                });
            });

            // SECTORS
            node(awakening, () -> {
                node(rwf, Seq.with(new SectorComplete(awakening)), () -> {
                    node(intruders, Seq.with(new SectorComplete(rwf)), () -> {
                        node(conflict, Seq.with(new SectorComplete(intruders)), () -> {
                            soontm();
                        });
                        node(zincMiningSite, Seq.with(new SectorComplete(intruders)), () -> {
                            soontm();
                        });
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
                bugNode(bugWorker, 10, () -> {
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
}
