package fos.world.blocks.orbit;

import arc.util.Log;
import fos.content.FOSBlocks;
import mindustry.Vars;
import mindustry.content.Blocks;
import mindustry.game.Team;
import mindustry.gen.Unit;
import mindustry.type.ItemStack;
import mindustry.world.*;
import mindustry.world.blocks.environment.Floor;
import mindustry.world.meta.Env;

public class OrbitFloorPlacer extends Block {
    Floor floor;

    public OrbitFloorPlacer(String name, Block floor) {
        super(name);
        this.floor = floor.asFloor();

        variants = 0;
        solid = false;
        ignoreBuildDarkness = true;
        destructible = true;

        envRequired = envEnabled = Env.space;
    }

    @Override
    public boolean canPlaceOn(Tile tile, Team team, int rotation) {
        return floor == Blocks.empty || tile.floor() == Blocks.empty;
    }

    @Override
    public void placeEnded(Tile tile, Unit builder, int rotation, Object config) {
        super.placeEnded(tile, builder, rotation, config);

        tile.setFloorNet(floor);
        if (floor == Blocks.empty) {
            for (ItemStack stack : FOSBlocks.metalFoorOrbitFloorPlacer.requirements) {
                builder.core().items.add(stack.item, (int) (stack.amount * Vars.state.rules.deconstructRefundMultiplier));
            }
        }
        tile.setBlock(Blocks.air);

        Log.infoList(tile, builder, rotation, config, floor);
    }
}
