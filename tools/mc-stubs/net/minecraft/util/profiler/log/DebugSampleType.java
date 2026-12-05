package net.minecraft.util.profiler.log;

import net.minecraft.world.debug.DebugSubscriptionType;
import net.minecraft.world.debug.DebugSubscriptionTypes;

public enum DebugSampleType {
	TICK_TIME;
	DebugSampleType() {}
	private DebugSubscriptionType<?> subscriptionType;
	DebugSampleType(DebugSubscriptionType<?> subscriptionType) { throw new UnsupportedOperationException(); }
	public DebugSubscriptionType<?> getSubscriptionType() { throw new UnsupportedOperationException(); }
}
