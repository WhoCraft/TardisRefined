package whocraft.tardis_refined.compat.create;

import whocraft.tardis_refined.TardisRefined;
import whocraft.tardis_refined.compat.ModCompatChecker;
import whocraft.tardis_refined.compat.create.legacy.LegacyCreateIntegrations;

public class CreateCompat {

    public static void init() {
        if (ModCompatChecker.createModern()) {
            CreateIntergrationsInit.init();
        } else if (ModCompatChecker.createLegacy()) {
        } else if (ModCompatChecker.create()) {
            TardisRefined.LOGGER.warn("Create detected but its Display Link API wasn't recognised - TARDIS display sources will be unavailable.");
        }
    }

    public static void initAssignments() {
        if (ModCompatChecker.createModern()) {
            CreateIntergrationsInit.initAssignments();
        } else if (ModCompatChecker.createLegacy()) {
            LegacyCreateIntegrations.initAssignments();
        }
    }
}
