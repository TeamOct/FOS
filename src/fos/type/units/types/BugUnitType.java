package fos.type.units.types;

import arc.*;
import arc.graphics.Color;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.Vec2;
import arc.util.*;
import fos.ai.bugs.*;
import fos.content.*;
import fos.gen.*;
import fos.mod.FOSEventTypes;
import mindustry.Vars;
import mindustry.content.StatusEffects;
import mindustry.entities.abilities.Ability;
import mindustry.entities.part.DrawPart;
import mindustry.entities.units.WeaponMount;
import mindustry.gen.*;
import mindustry.graphics.Layer;
import mindustry.type.UnitType;
import mindustry.world.meta.BlockFlag;

import static arc.graphics.g2d.Draw.xscl;

/** Just a template for bugs. */
public class BugUnitType extends FOSUnitType {
    public <T extends Unit> BugUnitType(String name, Class<T> type) {
        this(name, type, false);
    }

    public <T extends Unit> BugUnitType(String name, Class<T> type, boolean flying) {
        super(name, type);
        isEnemy = false;
        canDrown = false; // FIXME: they still drown for some reason
        omniMovement = flying;
        this.flying = flying;
        targetAir = flying;
        targetGround = true;
        immunities.addAll(FOSStatuses.hacked, FOSStatuses.injected, StatusEffects.sapped, FOSStatuses.dissolving);

        playerControllable = false;
        targetFlags = new BlockFlag[]{BlockFlag.generator, BlockFlag.drill, BlockFlag.factory, BlockFlag.core};
        controller = u -> flying ? new FlyingBugAI() : new BugAI();

        lightOpacity = lightRadius = 0f;
        drawCell = false;
        drawBody = false;
        outlineColor = Color.valueOf("452319");
        //createWreck = false;
        createScorch = false;
        deathExplosionEffect = FOSFx.bugDeath1;
        deathSound = Sounds.plantBreak;
        groundLayer = Layer.legUnit - 0.01f;
    }
    public <T extends Unit> BugUnitType(String name, Class<T> type, boolean flying, boolean melee) {
        this(name, type, flying);

        // weaponless unit's range depends on its mineRange, apparently...
        if (melee) this.mineRange = 0.01f;
    }

    @Override
    public void init() {
        super.init();

        Unit example = constructor.get();
        allowLegStep = example instanceof Legsc || example instanceof FOSCrawlc;
    }

    public void draw(Unit unit){
        float scl = xscl;
        if(unit.inFogTo(Vars.player.team())) return;
        Vec2 legOffset = Reflect.get(UnitType.class, "legOffset");

        boolean isPayload = !unit.isAdded();

        if(buildSpeed > 0f && !isPayload){
            unit.drawBuilding();
        }

        if(unit.mining() && !isPayload){
            drawMining(unit);
        }

        Mechc mech = unit instanceof Mechc m ? m : null;
        Segmentc seg = unit instanceof Segmentc c ? c : null;
        float z =
            isPayload ? Draw.z() :
                //dead flying units are assumed to be falling, and to prevent weird clipping issue with the dark "fog", they always draw above it
                unit.elevation > 0.5f || (flying && unit.dead) ? (flyingLayer) :
                    seg != null ? groundLayer + seg.segmentIndex() / 4000f * Mathf.sign(segmentLayerOrder) + (!segmentLayerOrder ? 0.01f : 0f) :
                        groundLayer + Mathf.clamp(hitSize / 4000f, 0, 0.01f);

        if(!isPayload && (unit.isFlying() || shadowElevation > 0)){
            Draw.z(Math.min(Layer.darkness, z - 1f));
            drawShadow(unit);
        }

        Draw.z(z - 0.02f);

        if(mech != null){
            drawMech(mech);

            //side
            legOffset.trns(mech.baseRotation(), 0f, Mathf.lerp(Mathf.sin(mech.walkExtend(true), 2f/Mathf.PI, 1) * mechSideSway, 0f, unit.elevation));

            //front
            legOffset.add(Tmp.v1.trns(mech.baseRotation() + 90, 0f, Mathf.lerp(Mathf.sin(mech.walkExtend(true), 1f/Mathf.PI, 1) * mechFrontSway, 0f, unit.elevation)));

            unit.trns(legOffset.x, legOffset.y);
        }

        if(unit instanceof Tankc){
            drawTank((Unit & Tankc)unit);
        }

        if(unit instanceof Legsc && !isPayload){
            drawLegs((Unit & Legsc)unit);
        }

        Draw.z(Math.min(z - 0.01f, Layer.bullet - 1f));

        if(unit instanceof Payloadc){
            drawPayload((Unit & Payloadc)unit);
        }

        if(drawSoftShadow) drawSoftShadow(unit);

        Draw.z(z);

        if(unit instanceof FOSCrawlc c){
            if(isPayload){
                c.segmentRot(c.rotation());
            }
            drawCrawl(c);
        }

        if(drawBody) drawOutline(unit);
        drawWeaponOutlines(unit);
        if(engineLayer > 0) Draw.z(engineLayer);
        if(trailLength > 0 && !naval && (unit.isFlying() || !useEngineElevation)){
            drawTrail(unit);
        }
        if(engines.size > 0) drawEngines(unit);
        Draw.z(z);
        if(drawBody) drawBody(unit);
        if(drawCell && !(unit instanceof FOSCrawlc)) drawCell(unit);
        Draw.scl(scl); //TODO this is a hack for neoplasm turrets
        drawWeapons(unit);
        if(drawItems) drawItems(unit);
        if(!isPayload){
            drawLight(unit);
        }

        if(unit.shieldAlpha > 0 && drawShields){
            drawShield(unit);
        }

        //TODO how/where do I draw under?
        if(parts.size > 0){
            for(int i = 0; i < parts.size; i++){
                var part = parts.get(i);

                WeaponMount mount = unit.mounts.length > part.weaponIndex ? unit.mounts[part.weaponIndex] : null;
                if(mount != null){
                    DrawPart.params.set(mount.warmup, mount.reload / mount.weapon.reload, mount.smoothReload, mount.heat, mount.recoil, mount.charge, unit.x, unit.y, unit.rotation);
                }else{
                    DrawPart.params.set(0f, 0f, 0f, 0f, 0f, 0f, unit.x, unit.y, unit.rotation);
                }

                if(unit instanceof Scaled s){
                    DrawPart.params.life = s.fin();
                }

                applyColor(unit);
                part.draw(DrawPart.params);
            }
        }

        if(!isPayload){
            for(Ability a : unit.abilities){
                Draw.reset();
                a.draw(unit);
            }
        }

        if(mech != null){
            unit.trns(-legOffset.x, -legOffset.y);
        }

        Draw.reset();
    }

    public void drawCrawl(FOSCrawlc crawl){
        Unit unit = (Unit)crawl;
        applyColor(unit);

        float crawlTime =
            crawl instanceof Segmentc seg && seg.headSegment() instanceof FOSCrawlc head ? head.crawlTime() + seg.segmentIndex() * segmentPhase * segments :
                crawl.crawlTime();

        for(int p = 0; p < 2; p++){
            TextureRegion[] regions = p == 0 ? segmentOutlineRegions : segmentRegions;

            for(int i = 0; i < segments; i++){
                float trns = Mathf.sin(crawlTime + i * segmentPhase, segmentScl, segmentMag);

                //at segment 0, rotation = segmentRot, but at the last segment it is rotation
                float rot = Mathf.slerp(crawl.segmentRot(), unit.rotation, i / (float)(segments - 1));
                float tx = Angles.trnsx(rot, trns), ty = Angles.trnsy(rot, trns);

                //shadow
                //Draw.color(0f, 0f, 0f, 0.2f);
                //Draw.rect(regions[i], unit.x + tx + 2f, unit.y + ty - 2f, rot - 90);

                //applyColor(unit);

                //TODO merge outlines?
                Draw.rect(regions[i], unit.x + tx, unit.y + ty, rot - 90);

                // Draws the cells
                if(drawCell && p != 0 && segmentCellRegions[i].found()){
                    Draw.color(cellColor(unit));
                    Draw.rect(segmentCellRegions[i], unit.x + tx, unit.y + ty, rot - 90);
                    Draw.reset();
                }
            }
        }
    }

    @Override
    public void update(Unit unit) {
        super.update(unit);

        if (!(unit instanceof Bugc b)) return;

        // aggro immediately after being attacked.
        if (b.health() < b.maxHealth()) {
            if (b.isFollowed()) {
                b.invading(true);
            } else if (b.following() instanceof Bugc other) {
                other.invading(true);
            }
            Events.fire(new FOSEventTypes.InsectInvasionEvent());
        }
    }

    @Override
    public void killed(Unit unit) {
        super.killed(unit);
        Events.fire(new FOSEventTypes.InsectDeathEvent(unit.tileOn()));

        // keep track of killed bugs for bestiary
        if (Vars.state.isCampaign() && !Vars.net.client()) {
            int cur = Core.settings.getInt(name + "-count", 0);
            cur++;
            Core.settings.put(name + "-count", cur);
        }
    }
}
