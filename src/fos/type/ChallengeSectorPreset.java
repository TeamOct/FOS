package fos.type;

import arc.Core;
import mindustry.type.Planet;

public class ChallengeSectorPreset extends FOSSectorPreset {
    public ChallengeSectorPreset(String name, Planet planet, int sector) {
        super(name, planet, sector);

        details = Core.bundle.get("sector.challenge");
        hideDetails = false;

        difficulty = 8; // Extreme threat by default
    }
}
