package fos.mod;

import arc.Core;
import arc.discord.DiscordRPC;
import arc.util.*;
import fos.core.FOSVars;
import mindustry.gen.Groups;

import static arc.discord.DiscordRPC.RichPresence;
import static mindustry.Vars.*;

public class RichPresenceHandler {
    public static final long appId = 1281506459309441074L;
    public static RichPresence presence = new RichPresence();

    public static void init() {
        if (mobile || !Core.settings.getBool("fos-moddedrichpresence", true)) return;

        presence.startTimestamp = System.currentTimeMillis();

        try {
            // close vanilla RP
            Log.info("[FOS] Closing vanilla Discord rich presence.");
            DiscordRPC.close();
            // there's no way Vars.platform isn't DesktopLauncher at any given moment
            Reflect.set(platform, "useDiscord", false);

            // then open our own one
            Log.info("[FOS] Opening modded Discord rich presence.");
            DiscordRPC.connect(appId);

            send();
        } catch (DiscordRPC.NoDiscordClientException e) {
            Log.err("[FOS] Modded rich presence failed to initialize - no discord client.");
            return;
        } catch (Exception e) {
            Log.err("[FOS] Modded rich presence failed to initialize!", e);
            return;
        }

        Timer.schedule(RichPresenceHandler::send, 0f, 5f, -1);
    }

    static void send() {
        boolean useDiscord = !OS.hasProp("nodiscord");
        if (useDiscord) {
            try {
                var planet = state.rules.planet;
                boolean isFOS = planet != null && !planet.isVanilla() && planet.minfo.mod == FOSVars.mod;

                String gameMode = "", gamePlayersSuffix = "", uiState = "";

                if (state.isGame()) {
                    String gameMapWithWave;
                    gameMapWithWave = Strings.capitalize(Strings.stripColors(state.map.name()));

                    if (state.rules.waves) {
                        gameMapWithWave += " | Wave " + state.wave;
                    }
                    gameMode = state.rules.pvp ? "PvP" : state.rules.attackMode ? "Attack" : state.rules.infiniteResources ? "Sandbox" : "Survival";
                    if (net.active() && Groups.player.size() > 1) {
                        gamePlayersSuffix = " | " + Groups.player.size() + " Players";
                    }

                    var isDev = OS.username.equals("Slotterleet");
                    presence.details = isDev ? "Working on some cool stuff!" : (isFOS ? "[FOS] " : "") + gameMapWithWave;
                    presence.state = isDev ? "\uD83D\uDC41\uFE0F\uD83D\uDC41\uFE0F" : gameMode + gamePlayersSuffix;
                } else {
                    if (ui.editor != null && ui.editor.isShown()) {
                        uiState = "In Editor";
                    } else if (ui.planet != null && ui.planet.isShown()) {
                        uiState = "In Launch Selection";
                    } else {
                        uiState = "In Menu";
                    }

                    presence.details = "";
                    presence.state = uiState;
                }

                presence.largeImageKey = "logo";
                presence.label1 = "Try FOS now!";
                presence.url1 = "https://github.com/teamoct/fos/releases/latest";

                DiscordRPC.send(presence);


            } catch (Exception e) {
                Log.err("[FOS] Rich Presence failed to send!", e);
            }
        }
    }
}
