package whocraft.tardis_refined.compat;

import whocraft.tardis_refined.common.util.Platform;

public class ModCompatChecker {

    public static boolean immersivePortals() {
        try {
            Class.forName("qouteall.q_misc_util.MiscHelper");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static boolean create() {
        return Platform.isModLoaded("create");
    }

    public static boolean createModern() {
        return create() && classExists("com.simibubi.create.api.behaviour.display.DisplaySource");
    }

    public static boolean createLegacy() {
        return create() && !createModern() && classExists("com.simibubi.create.content.redstone.displayLink.AllDisplayBehaviours");
    }

    private static boolean classExists(String name) {
        try {
            Class.forName(name, false, ModCompatChecker.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException | LinkageError e) {
            return false;
        }
    }

    public static boolean valkyrienSkies() {
        return Platform.isModLoaded("valkyrienskies");
    }
}
