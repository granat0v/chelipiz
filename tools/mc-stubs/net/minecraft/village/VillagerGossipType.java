package net.minecraft.village;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum VillagerGossipType implements StringIdentifiable {
	MAJOR_NEGATIVE, MINOR_NEGATIVE, MINOR_POSITIVE, MAJOR_POSITIVE, TRADING;
	VillagerGossipType() {}
	public static int MAX_TRADING_REPUTATION;
	public static int MIN_GOSSIP_VALUE;
	public static int TRADING_GOSSIP_DECAY;
	public static Codec<VillagerGossipType> CODEC;
	public String id;
	public int multiplier;
	public int maxValue;
	public int decay;
	public int shareDecrement;
	VillagerGossipType(String id, int multiplier, int maxReputation, int decay, int shareDecrement) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
