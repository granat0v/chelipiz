package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public record ToolComponent(List<ToolComponent.Rule> rules, float defaultMiningSpeed, int damagePerBlock, boolean canDestroyBlocksInCreative) {
	public static Codec<ToolComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, ToolComponent> PACKET_CODEC;
	public float getSpeed(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isCorrectForDrops(BlockState state) { throw new UnsupportedOperationException(); }
	public record Rule(RegistryEntryList<Block> blocks, Optional<Float> speed, Optional<Boolean> correctForDrops) {
		public static Codec<ToolComponent.Rule> CODEC;
		public static PacketCodec<RegistryByteBuf, ToolComponent.Rule> PACKET_CODEC;
		public static ToolComponent.Rule ofAlwaysDropping(RegistryEntryList<Block> blocks, float speed) { throw new UnsupportedOperationException(); }
		public static ToolComponent.Rule ofNeverDropping(RegistryEntryList<Block> blocks) { throw new UnsupportedOperationException(); }
		public static ToolComponent.Rule of(RegistryEntryList<Block> blocks, float speed) { throw new UnsupportedOperationException(); }
	}
}
