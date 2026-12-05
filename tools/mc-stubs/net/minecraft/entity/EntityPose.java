package net.minecraft.entity;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import lombok.Getter;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum EntityPose implements StringIdentifiable {
	STANDING, GLIDING, SLEEPING, SWIMMING, SPIN_ATTACK, CROUCHING, LONG_JUMPING, DYING, CROAKING, USING_TONGUE, SITTING, ROARING, SNIFFING, EMERGING, DIGGING, SLIDING, SHOOTING, INHALING;
	EntityPose() {}
	public static IntFunction<EntityPose> INDEX_TO_VALUE;
	public static Codec<EntityPose> CODEC;
	public static PacketCodec<ByteBuf, EntityPose> PACKET_CODEC;
	private int index;
	private String name;
	EntityPose(int index, String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
