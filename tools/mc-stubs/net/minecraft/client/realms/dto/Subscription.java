package net.minecraft.client.realms.dto;

import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.util.LenientJsonParser;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Instant;

public record Subscription(Instant startDate, int daysLeft, Subscription.SubscriptionType type) {
	private static Logger LOGGER;
	public static Subscription parse(String json) { throw new UnsupportedOperationException(); }
	private static Subscription.SubscriptionType typeFrom(String subscriptionType) { throw new UnsupportedOperationException(); }
	public static enum SubscriptionType {
		NORMAL, RECURRING;
	}
}
