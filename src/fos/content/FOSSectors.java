package fos.content;

import fos.type.FOSSectorPreset;
import mindustry.game.Team;
import mindustry.type.SectorPreset;

import static fos.content.FOSPlanets.lumoni;

public class FOSSectors {
    public static SectorPreset
    /* Serpulo */ siloTerminal,
    /* Lumoni */ awakening, rwf, invaders, hostiles, citadel, zincMiningSite, conflict;

    public static void load() {
/*
        //TODO: probably remove and/or move to lumoni
        siloTerminal = new SectorPreset("siloTerminal", Planets.serpulo, 95){{
            difficulty = 7;
        }};
*/

        awakening = new FOSSectorPreset("awakening", lumoni, 89){{
            alwaysUnlocked = true;
            difficulty = 1;
            captureWave = 3;

            rules = r -> {
                r.winWave = captureWave;
                r.coreCapture = true;
            };

            rulesOverride = r -> {
                r.fog = r.staticFog = true;
            };
        }};

        rwf = new SectorPreset("rwf", lumoni, 26){{
            difficulty = 3;
            captureWave = 11;
        }};

        invaders = new SectorPreset("invaders", lumoni, 67){{
            difficulty = 5;
            captureWave = 31;

            rules = r -> {
                r.winWave = captureWave;
                r.waveTeam = Team.sharded;
            };
        }};

        hostiles = new SectorPreset("hostiles", lumoni, 68){{
            difficulty = 8;
            captureWave = 16;

            rules = r -> {
                r.winWave = captureWave;
                r.waveTeam = Team.sharded;
            };
        }};

        citadel = new SectorPreset("citadel", lumoni, 44){{
            difficulty = 4;
            captureWave = 21;
        }};

        zincMiningSite = new SectorPreset("zinc-mining-site", lumoni, 71){{
            difficulty = 5;
        }};

        conflict = new SectorPreset("conflict", lumoni, 18){{
            difficulty = 6;
        }};
    }
}
