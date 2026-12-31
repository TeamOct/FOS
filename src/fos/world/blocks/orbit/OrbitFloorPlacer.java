package fos.world.blocks.orbit;

import arc.util.Log;
import mindustry.gen.Unit;
import mindustry.world.Block;
import mindustry.world.Tile;
import mindustry.world.blocks.environment.Floor;

public class OrbitFloorPlacer extends Block {
    Floor floor;

    public OrbitFloorPlacer(String name, Floor floor) {
        super(name);
        this.floor = floor;

        variants = 0;
        placeableOn = false;
        solid = false;
    }

    @Override
    public void placeEnded(Tile tile, Unit builder, int rotation, Object config) {
        super.placeEnded(tile, builder, rotation, config);
        Log.infoList(tile, builder, rotation, config, floor);
    }
}
