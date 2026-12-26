package whocraft.tardis_refined.compat.create.legacy;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.DisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import whocraft.tardis_refined.common.capability.tardis.TardisLevelOperator;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class LegacyTardisDisplaySource extends DisplaySource {

    private final Function<TardisLevelOperator, List<MutableComponent>> provider;

    public LegacyTardisDisplaySource(Function<TardisLevelOperator, List<MutableComponent>> provider) {
        this.provider = provider;
    }

    @Override
    public List<MutableComponent> provideText(DisplayLinkContext context, DisplayTargetStats stats) {
        if (context.level() instanceof ServerLevel serverLevel) {
            Optional<TardisLevelOperator> operator = TardisLevelOperator.get(serverLevel);
            if (operator.isPresent()) {
                return provider.apply(operator.get());
            }
        }
        return List.of(whocraft.tardis_refined.compat.create.TardisDisplayLines.offline());
    }

    @Override
    public int getPassiveRefreshTicks() {
        return 10;
    }
}
