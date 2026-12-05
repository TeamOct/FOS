package fos.ui;

import arc.Events;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.scene.*;
import arc.scene.ui.ImageButton;
import arc.scene.ui.layout.Table;
import arc.util.Reflect;
import fos.core.FOSVars;
import fos.ui.menus.*;
import mindustry.Vars;
import mindustry.ctype.UnlockableContent;
import mindustry.game.*;
import mindustry.gen.Tex;
import mindustry.graphics.*;
import mindustry.mod.Mods;
import mindustry.ui.Styles;
import mindustry.ui.dialogs.PlanetDialog;

import static arc.Core.*;
import static mindustry.Vars.*;

public class UIHandler {
    public static void init() {
        // disclaimer for non-debug
        preReleaseDisclaimer();

        // unsupported on bleeding-edge notice
        bleedingEdgeIsBroken();

        // unlock every planet if debug
        if (FOSVars.planetDebug)
            PlanetDialog.debugSelect = true;

        // check for "Fictional Octo System OST" mod. if it doesn't exist, prompt to download from GitHub
        ostPrompt();

        // menu background (can be space or surface)
        modifyMenu();

        // 2 more team buttons in editor UI
        modifyEditorUI();

        // debug-only insect pathfinder test
        pathfinderDebug();
    }

    static void preReleaseDisclaimer() {
        if (FOSVars.earlyAccess)
            ui.showOkText("@fos.earlyaccesstitle", bundle.get("fos.earlyaccess"), () -> {});
    }

    static void bleedingEdgeIsBroken() {
        if (becontrol.active())
            ui.showOkText("@fos.beunsupportedtitle", bundle.get("fos.beunsupported"), () -> {});
    }

    static void ostPrompt() {
        Mods.LoadedMod ost = mods.getMod("fosost");
        if (ost == null) {
            if (!settings.getBool("fos-ostdontshowagain")) {
                ui.showCustomConfirm("@fos.noosttitle", bundle.get("fos.noost"),
                    "@mods.browser.add", "@no",
                    () -> {
                        ui.mods.githubImportMod("TeamOct/FOS-OST", true, true);
                    },
                    () -> { /* no means no. do nothing */ });
            }
        } else if (!ost.enabled()) {
            ui.showCustomConfirm("@fos.ostdisabledtitle", bundle.get("fos.ostdisabled"),
                "@yes", "@no",
                () -> {
                    mods.setEnabled(ost, true);
                    ui.showInfoOnHidden("@mods.reloadexit", () -> app.exit());
                }, () -> {});
        }
    }

    static void modifyMenu() {
        Element menu = ((Element) Reflect.get(ui.menufrag, "container")).parent.parent;
        Group menuCont = menu.parent;
        menuCont.addChildBefore(menu, new Element(){
            @Override
            public void draw() {
                FOSVars.menuRenderer.render();
            }
        });
        int tn = settings.getInt("fos-menutheme");
        MenuBackground bg = (
            tn == 2 ? FOSMenus.uxerdSpace :
            tn == 3 ? FOSMenus.lumoniSpace :
            tn == 4 ? FOSMenus.random :
            tn == 5 ? FOSMenus.solarSystem :
            tn == 6 ? FOSMenus.caldemoltSystem :
            tn == 7 ? FOSMenus.lumoniTerrain : null);
        if (bg != null) {
            FOSVars.menuRenderer.changeBackground(bg);
        }
    }

    static void modifyEditorUI() {
        ui.editor.shown(() -> {
            // java sucks
            Element teambuttons = ui.editor.getChildren().get(0);
            teambuttons = ((Group)teambuttons).getChildren().get(0);
            teambuttons = ((Group)teambuttons).getChildren().get(0);

            ((Table)teambuttons).row();

            for (int i = 69; i <= 70; i++) {
                Team team = Team.get(i);

                ImageButton button = new ImageButton(Tex.whiteui, Styles.clearNoneTogglei);
                button.margin(4f);
                button.getImageCell().grow();
                button.getStyle().imageUpColor = team.color;
                button.clicked(() -> editor.drawTeam = team);
                button.update(() -> button.setChecked(editor.drawTeam == team));

                ((Table)teambuttons).add(button);
            }
        });
    }

    static void pathfinderDebug() {
        if (FOSVars.pathfinderDebug) {
            Events.run(EventType.Trigger.draw, () -> {
                for (int i = 0; i < FOSVars.deathMapController.deathMap.length; i++) {
                    if (FOSVars.deathMapController.deathMap[i] == 0) continue;

                    Draw.z(Layer.endPixeled);

                    Drawf.text(String.valueOf(FOSVars.deathMapController.deathMap[i]), world.tiles.geti(i).worldx(), world.tiles.geti(i).worldy(),
                        Color.rgb(FOSVars.deathMapController.deathMap[i]*5, 255-FOSVars.deathMapController.deathMap[i]*5, 0));

                    Draw.reset();
                }
            });
        }
    }

    static boolean unlocked(UnlockableContent content) {
        return (!Vars.state.isCampaign() && !Vars.state.isMenu()) || content.unlocked();
    }
}
