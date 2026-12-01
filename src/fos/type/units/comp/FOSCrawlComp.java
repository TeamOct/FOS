package fos.type.units.comp;

import arc.math.*;
import arc.util.Time;
import mindustry.Vars;
import mindustry.content.*;
import mindustry.entities.EntityCollisions;
import mindustry.game.Team;
import mindustry.gen.*;
import mindustry.type.UnitType;
import mindustry.world.Tile;
import mindustry.world.blocks.environment.Floor;

import static ent.anno.Annotations.*;
import static mindustry.Vars.*;

/**
 * Re-worked implementation of the vanilla {@code CrawlComp} class -
 * slightly more polished out than the original.
 * Note: To implement, the modded UnitType inheritor has to replace all mentions of {@code Crawlc} with {@code FOSCrawlc}.
 * Methods to override: {@code init()}, {@code draw(Unit)}. New method: {@code drawCrawl(FOSCrawlc)}.
 * Yes, this is a mess. No, I don't know how else.
 * @see fos.type.units.types.BugUnitType
 * @author Anuke
 * @author Slotterleet
 */
@EntityComponent @SuppressWarnings("unused")
abstract class FOSCrawlComp implements Posc, Rotc, Hitboxc, Unitc {
    @Import float x, y, speedMultiplier, rotation, hitSize;
    @Import UnitType type;
    @Import Team team;

    transient Floor lastDeepFloor;
    transient float lastCrawlSlowdown = 1f;
    transient float segmentRot, crawlTime = Mathf.random(100f);

    @Override @Replace
    public EntityCollisions.SolidPred solidity(){
        return ignoreSolids() ? null : EntityCollisions::legsSolid;
    }

    @Override @Replace
    public float floorSpeedMultiplier(){
        Floor on = isFlying() ? Blocks.air.asFloor() : floorOn();
        //TODO take into account extra blocks
        return ((float)Math.pow(on.isDeep() ? 0.45f : on.speedMultiplier, type.floorMultiplier)) * speedMultiplier * lastCrawlSlowdown;
    }

    @Override
    public void add(){
        //reset segment rotation on add
        segmentRot = rotation;
    }

    @Override @Replace
    public Floor drownFloor(){
        return lastDeepFloor;
    }

    @Override
    public void update() {
        if(moving()){
            segmentRot = Angles.moveToward(segmentRot, rotation, type.segmentRotSpeed * Time.delta);

            // why the heck did the dust particles need to have doubled radius??????
            int radius = Math.max(0, Mathf.ceil(hitSize / tilesize));
            int count = 0, solids = 0, deeps = 0;
            lastDeepFloor = null;

            //calculate tiles under this unit, and apply slowdown + particle effects
            for(int cx = -radius; cx <= radius; cx++){
                for(int cy = -radius; cy <= radius; cy++){
                    if(cx*cx + cy*cy <= radius){
                        count ++;
                        Tile t = Vars.world.tileWorld(x + cx*tilesize, y + cy*tilesize);
                        if(t != null){

                            if(t.solid()){
                                solids ++;
                            }

                            if(t.floor().isDeep()){
                                deeps ++;
                                lastDeepFloor = t.floor();
                            }

                            // area damage to units is already handled by Bugc's update()
                            if(t.build != null && t.build.team != team){
                                t.build.damage(team, type.crushDamage * Time.delta * state.rules.unitDamage(team));
                            }

                            if(Vars.fogControl.isVisibleTile(Vars.player.team(), t.x, t.y) && Mathf.chanceDelta(0.025)){
                                Fx.crawlDust.at(t.worldx(), t.worldy(), t.getFloorColor());
                            }
                        }else{
                            solids ++;
                        }
                    }
                }
            }

            //when most blocks under this unit cannot be drowned in, do not drown
            if((float)deeps / count < 0.75f){
                lastDeepFloor = null;
            }

            lastCrawlSlowdown = Mathf.lerpDelta(1f, type.crawlSlowdown, Mathf.clamp((float)solids / count / type.crawlSlowdownFrac));
        }
        segmentRot = Angles.clampRange(segmentRot, rotation, type.segmentMaxRot);

        crawlTime += deltaLen();
    }
}
