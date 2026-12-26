package whocraft.tardis_refined.compat.create.legacy;

import com.simibubi.create.content.redstone.displayLink.AllDisplayBehaviours;
import com.simibubi.create.content.redstone.displayLink.DisplayBehaviour;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import whocraft.tardis_refined.TardisRefined;
import whocraft.tardis_refined.common.capability.tardis.TardisLevelOperator;
import whocraft.tardis_refined.compat.create.TardisDisplayLines;
import whocraft.tardis_refined.registry.TRBlockEntityRegistry;

import java.util.List;
import java.util.function.Function;

public class LegacyCreateIntegrations {

    private static boolean registered = false;

    public static void initAssignments() {
        if (registered) return;
        registered = true;

        TardisRefined.LOGGER.info("Registering Create (0.5.1) TARDIS Display Sources");

        register("tardis_bigdata", TardisDisplayLines::summary);
        register("fuel", operator -> List.of(TardisDisplayLines.fuel(operator)));
        register("door", operator -> List.of(TardisDisplayLines.doorStatus(operator)));
        register("locked", operator -> List.of(TardisDisplayLines.lockStatus(operator)));
        register("gps", operator -> TardisDisplayLines.navLocation(TardisDisplayLines.currentLocation(operator)));
        register("destination", operator -> TardisDisplayLines.navLocation(TardisDisplayLines.destination(operator)));
    }

    private static void register(String id, Function<TardisLevelOperator, List<MutableComponent>> provider) {
        DisplayBehaviour behaviour = AllDisplayBehaviours.register(new ResourceLocation(TardisRefined.MODID, id), new LegacyTardisDisplaySource(provider));
        AllDisplayBehaviours.assignBlockEntity(behaviour, TRBlockEntityRegistry.FLIGHT_DETECTOR.get());
    }
}
