package fos.core;

import arc.Core;
import arc.struct.*;
import fos.ai.FOSPathfinder;
import fos.content.FOSSectors;
import fos.files.InternalFileTree;
import fos.graphics.FOSOreRenderer;
import fos.graphics.chainrenderer.ChainRenderer;
import fos.misc.bus.Bus;
import fos.mod.*;
import fos.ui.FOSHints;
import fos.ui.menus.FOSMenuRenderer;
import mindustry.ai.Pathfinder;
import mindustry.entities.units.BuildPlan;
import mindustry.mod.Mods;

import java.util.*;

import static mindustry.Vars.*;

public class FOSVars {
    /** Capsules creator **/
    public static CapsulesController capsulesController;

    /** Contains the map for recent unit deaths. Used in insect AI. */
    public static DeathMapController deathMapController = new DeathMapController();
    /** An additional modded pathfinder for insect AI. Should not affect vanilla {@link Pathfinder}. */
    public static FOSPathfinder pathfinder = new FOSPathfinder();

    // Debug variables
    public static boolean planetDebug = Core.settings.getBool("fos-planet-debug", false);
    public static boolean pathfinderDebug = Core.settings.getBool("fos-pathfinder-debug", false);
    public static boolean caldemoltDebug = Core.settings.getBool("fos-caldemolt-debug", false);
    public static boolean logDebug = Core.settings.getBool("fos-log-debug", false);
    // TODO disable in release version
    /** Early access **/
    public static final boolean earlyAccess = true;

    /** Current date & time. */
    public static Calendar date = new GregorianCalendar();

    public static boolean isAprilFools = FOSVars.date.get(Calendar.MONTH) == Calendar.APRIL && FOSVars.date.get(Calendar.DAY_OF_MONTH) == 1;

    /** JAR internal navigation **/
    public static InternalFileTree internalTree = new InternalFileTree(FOSMod.class);

    /** Main menu renderer **/
    public static FOSMenuRenderer menuRenderer = new FOSMenuRenderer();

    /** Ore cache renderer **/
    public static FOSOreRenderer oreRenderer;

    /** Modular renderer **/
    public static ChainRenderer chainRenderer;

    /** Mod level event bus **/
    public static Bus eventBus = new Bus();

    /** Mod reference **/
    public static Mods.LoadedMod mod;

    /** Placement plans stored for wire bridging. Internal; do not modify! */
    public static Seq<BuildPlan> wirePlans = new Seq<>();

    /** Insect evolution controller. */
    public static EvolutionController evoController = new EvolutionController();
    /** Wind power controller. */
    public static WindPowerController windController = new WindPowerController();

    /** Hint handler. */
    public static FOSHints hints = new FOSHints();

    /** Names of outlined sprites. Internal. */
    public static final ObjectSet<String> outlined = new ObjectSet<>();

    public static boolean mapStarted() {
        return state.rules.sector != null && state.rules.sector == FOSSectors.awakening.sector ?
            state.tick >= 160 :
            renderer.getLandTime() <= 0;
    }
}
