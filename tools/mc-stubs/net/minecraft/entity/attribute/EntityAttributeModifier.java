package net.minecraft.entity.attribute;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public record EntityAttributeModifier(Identifier id, double value, Operation operation) {
	public static MapCodec<EntityAttributeModifier> MAP_CODEC;
	public static Codec<EntityAttributeModifier> CODEC;
	public static PacketCodec<ByteBuf, EntityAttributeModifier> PACKET_CODEC;
	public boolean idMatches(Identifier otherId) { throw new UnsupportedOperationException(); }
	public enum Operation implements StringIdentifiable {
		ADD_VALUE, ADD_MULTIPLIED_BASE, ADD_MULTIPLIED_TOTAL;
		Operation() {}
		public static IntFunction<Operation> ID_TO_VALUE;
		public static PacketCodec<ByteBuf, Operation> PACKET_CODEC;
		public static Codec<Operation> CODEC;
		private String name;
		private int id;
		Operation(String name, int id) { throw new UnsupportedOperationException(); }
		public int getId() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
