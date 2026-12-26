package whocraft.tardis_refined.compat.create;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import whocraft.tardis_refined.common.capability.tardis.TardisLevelOperator;
import whocraft.tardis_refined.common.tardis.TardisNavLocation;
import whocraft.tardis_refined.common.util.MiscHelper;
import whocraft.tardis_refined.common.util.Platform;
import whocraft.tardis_refined.compat.ModCompatChecker;
import whocraft.tardis_refined.compat.valkyrienskies.VSHelper;
import whocraft.tardis_refined.constants.ModMessages;

import java.util.ArrayList;
import java.util.List;


public final class TardisDisplayLines {

    private TardisDisplayLines() {
    }

    public static TardisNavLocation currentLocation(TardisLevelOperator operator) {
        TardisNavLocation currentLoc = operator.getPilotingManager().getCurrentLocation();
        if (ModCompatChecker.valkyrienSkies() && Platform.getServer() != null) {
            currentLoc = VSHelper.toWorldLocation(currentLoc);
        }
        return currentLoc;
    }

    public static TardisNavLocation destination(TardisLevelOperator operator) {
        return operator.getPilotingManager().getTargetLocation();
    }

    public static List<MutableComponent> summary(TardisLevelOperator operator) {
        List<MutableComponent> list = new ArrayList<>();
        TardisNavLocation currentLoc = currentLocation(operator);
        list.add(Component.translatable(ModMessages.IN_FLIGHT, operator.getPilotingManager().isInFlight()));
        list.add(Component.translatable(ModMessages.POSITION, currentLoc.getPosition().toShortString()));
        list.add(Component.translatable(ModMessages.DIMENSION, MiscHelper.getTranslatableDimensionName(currentLoc.getDimensionKey())));
        list.add(fuel(operator));
        list.add(Component.translatable(ModMessages.SHELL, operator.getAestheticHandler().getShellTheme().getPath()));
        list.add(Component.translatable(ModMessages.JOURNEY_PROGRESS, operator.getPilotingManager().getFlightPercentageCovered() * 100 + "%"));
        return list;
    }

    public static List<MutableComponent> navLocation(TardisNavLocation location) {
        List<MutableComponent> components = new ArrayList<>();
        components.add(Component.translatable(ModMessages.POSITION, location.getPosition().toShortString()));
        components.add(Component.translatable(ModMessages.DIRECTION, location.getDirection().getName()));
        components.add(Component.translatable(ModMessages.DIMENSION, MiscHelper.getTranslatableDimensionName(location.getDimensionKey())));
        return components;
    }

    public static MutableComponent fuel(TardisLevelOperator operator) {
        return Component.translatable(ModMessages.FUEL, String.valueOf(Math.round(operator.getPilotingManager().getFuelPercentage() * 100))).append("%");
    }

    public static MutableComponent doorStatus(TardisLevelOperator operator) {
        boolean open = operator.getInternalDoor() != null && operator.getInternalDoor().isOpen();
        return Component.translatable(ModMessages.DOOR_STATUS, String.valueOf(open));
    }

    public static MutableComponent lockStatus(TardisLevelOperator operator) {
        return Component.translatable(ModMessages.LOCK_STATUS, String.valueOf(operator.getExteriorManager().locked()));
    }

    public static MutableComponent offline() {
        return Component.translatable(ModMessages.HARDWARE_OFFLINE);
    }
}
