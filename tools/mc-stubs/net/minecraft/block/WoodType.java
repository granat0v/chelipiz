package net.minecraft.block;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import java.util.Map;
import java.util.stream.Stream;

public record WoodType(String name, BlockSetType setType, BlockSoundGroup soundType, BlockSoundGroup hangingSignSoundType, SoundEvent fenceGateClose, SoundEvent fenceGateOpen) {
	private static Map<String, WoodType> VALUES;
	public static Codec<WoodType> CODEC;
	public static WoodType OAK;
	public static WoodType SPRUCE;
	public static WoodType BIRCH;
	public static WoodType ACACIA;
	public static WoodType CHERRY;
	public static WoodType JUNGLE;
	public static WoodType DARK_OAK;
	public static WoodType PALE_OAK;
	public static WoodType CRIMSON;
	public static WoodType WARPED;
	public static WoodType MANGROVE;
	public static WoodType BAMBOO;
	private static WoodType register(WoodType type) { throw new UnsupportedOperationException(); }
	public static Stream<WoodType> stream() { throw new UnsupportedOperationException(); }
}
