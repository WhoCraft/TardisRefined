package com.simibubi.create.content.redstone.displayLink.source;

import com.simibubi.create.content.redstone.displayLink.DisplayBehaviour;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import net.minecraft.network.chat.MutableComponent;

import java.util.List;

public abstract class DisplaySource extends DisplayBehaviour {

    public abstract List<MutableComponent> provideText(DisplayLinkContext context, DisplayTargetStats stats);

    public int getPassiveRefreshTicks() {
        return 100;
    }
}
