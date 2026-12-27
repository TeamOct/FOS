package fos.world.blocks.power;

import arc.Core;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.*;
import arc.struct.Seq;
import arc.util.*;
import fos.content.FOSAttributes;
import fos.core.FOSVars;
import mindustry.Vars;
import mindustry.game.Team;
import mindustry.graphics.Drawf;
import mindustry.input.Placement;
import mindustry.world.Tile;
import mindustry.world.blocks.power.PowerGenerator;
import mindustry.world.meta.*;

import static mindustry.Vars.*;

public class WindTurbine extends PowerGenerator {
    public Attribute attr = FOSAttributes.windPower;
    public int noBuildRadius = 5;

    public WindTurbine(String name) {
        super(name);
        noUpdateDisabled = true;
    }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid) {
        super.drawPlace(x, y, rotation, valid);

        Drawf.dashCircle(x*8 + offset, y*8 + offset, noBuildRadius * 8, Team.crux.color);
        drawPlaceText(Core.bundle.formatFloat("bar.efficiency", Mathf.round((attr.env()) * 100), 0), x, y, valid);
    }

    @Override
    public boolean canPlaceOn(Tile tile, Team team, int rotation) {
        return Vars.indexer.findTile(team, tile.worldx() + offset, tile.worldy() + offset, noBuildRadius * tilesize, b -> b instanceof WindTurbineBuild) == null;
    }

    @Override
    public void changePlacementPath(Seq<Point2> points, int rotation){
        Placement.calculateNodes(points, this, rotation, (point, other) -> overlaps(world.tile(point.x, point.y), world.tile(other.x, other.y)));
    }

    public boolean overlaps(@Nullable Tile src, @Nullable Tile other){
        if(src == null || other == null) return true;
        return Intersector.overlaps(Tmp.cr1.set(src.worldx() + offset, src.worldy() + offset, (noBuildRadius + 1) * tilesize), Tmp.r1.setSize(size * tilesize).setCenter(other.worldx() + offset, other.worldy() + offset));
    }

    @Override
    public void setStats() {
        super.setStats();

        stats.remove(generationType);
        stats.add(generationType, powerProduction * 60.0f, StatUnit.powerSecond);
    }

    @Override
    public TextureRegion[] icons() {
        return Core.atlas.has(name + "-full") ? new TextureRegion[]{fullIcon} : super.icons();
    }

    @SuppressWarnings("unused")
    public class WindTurbineBuild extends GeneratorBuild {
        public float totalProgress;

        @Override
        public float totalProgress() {
            return totalProgress;
        }

        @Override
        public void created() {
            super.created();

            FOSVars.windController.turbineEfficiencies.put(this, productionEfficiency);
        }

        @Override
        public void updateTile() {
            productionEfficiency = Mathf.lerpDelta(productionEfficiency, attr.env() * FOSVars.windController.windPower, 0.01f);

/*
            int no = 0;
            Point2[] edges = block.getEdges();
            for (Point2 edge : edges) {
                Tile t = Vars.world.tile(this.tileX() + edge.x, this.tileY() + edge.y);
                if (t != null && t.solid()) {
                    no++;
                }
            }

            productionEfficiency = Math.min(productionEfficiency, 1f - (1 / (size * 2f)) * no);
*/
            productionEfficiency = Math.max(0, productionEfficiency);

            totalProgress += Time.delta * productionEfficiency;
        }
    }
}
