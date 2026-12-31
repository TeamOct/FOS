package fos.world.blocks.orbit;

import arc.util.Log;
import mindustry.content.Blocks;
import mindustry.gen.Unit;
import mindustry.world.*;
import mindustry.world.blocks.environment.Floor;
import mindustry.world.meta.Env;

public class OrbitFloorPlacer extends Block {
    Floor floor;

    public OrbitFloorPlacer(String name, Floor floor) {
        super(name);
        this.floor = floor;

        variants = 0;
        solid = false;
        ignoreBuildDarkness = true;

        envRequired = envEnabled = Env.space;
    }

    @Override
    public void placeEnded(Tile tile, Unit builder, int rotation, Object config) {
        super.placeEnded(tile, builder, rotation, config);

        tile.setFloorNet(Blocks.metalFloor /*TODO: replace with floor variable later*/);
        tile.setBlock(Blocks.air);

        Log.infoList(tile, builder, rotation, config, floor);
    }
}
