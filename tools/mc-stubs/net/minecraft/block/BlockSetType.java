package net.minecraft.block;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import java.util.Map;
import java.util.stream.Stream;

public record BlockSetType(String name, boolean canOpenByHand, boolean canOpenByWindCharge, boolean canButtonBeActivatedByArrows, BlockSetType.ActivationRule pressurePlateSensitivity, BlockSoundGroup soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen, SoundEvent pressurePlateClickOff, SoundEvent pressurePlateClickOn, SoundEvent buttonClickOff, SoundEvent buttonClickOn) {
	private static Map<String, BlockSetType> VALUES;
	public static Codec<BlockSetType> CODEC;
	public static BlockSetType IRON;
	public static BlockSetType COPPER;
	public static BlockSetType GOLD;
	public static BlockSetType STONE;
	public static BlockSetType POLISHED_BLACKSTONE;
	public static BlockSetType OAK;
	public static BlockSetType SPRUCE;
	public static BlockSetType BIRCH;
	public static BlockSetType ACACIA;
	public static BlockSetType CHERRY;
	public static BlockSetType JUNGLE;
	public static BlockSetType DARK_OAK;
	public static BlockSetType PALE_OAK;
	public static BlockSetType CRIMSON;
	public static BlockSetType WARPED;
	public static BlockSetType MANGROVE;
	public static BlockSetType BAMBOO;
	private static BlockSetType register(BlockSetType blockSetType) { throw new UnsupportedOperationException(); }
	public static Stream<BlockSetType> stream() { throw new UnsupportedOperationException(); }
	public enum ActivationRule {
		EVERYTHING, MOBS;
	}
}
