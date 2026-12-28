package fos.maps.planet;

import arc.math.Mathf;
import mindustry.content.Loadouts;
import mindustry.game.Schematics;
import mindustry.maps.generators.BlankPlanetGenerator;
import mindustry.type.Sector;

import static mindustry.content.Blocks.*;

public class SpaceStationGenerator extends BlankPlanetGenerator {
    /** Map width and height. */
    public int size;

    /** Side length of the station's starting area. */
    public int startStationSize = 10;

    public SpaceStationGenerator(int size) {
        super();
        this.size = size;
        defaultLoadout = Loadouts.basicNucleus;
    }

    @Override
    protected void generate() {
        // Step 1: floor
        pass((x, y) -> {
            floor = empty;

            boolean center = Mathf.dst(x, y, tiles.width/2, tiles.height/2) <= 10;

            if (center) {
                floor = metalFloor;
            }
        });

        // Step 2: core
        Schematics.placeLaunchLoadout(tiles.width/2, tiles.height/2);
    }

    @Override
    public int getSectorSize(Sector sector) {
        return size;
    }
}
