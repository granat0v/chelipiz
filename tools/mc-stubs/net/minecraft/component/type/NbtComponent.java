package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentType;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.function.Consumer;

public final class NbtComponent {
	public static NbtComponent DEFAULT;
	public static Codec<NbtCompound> COMPOUND_CODEC;
	public static Codec<NbtComponent> CODEC;
	public static PacketCodec<ByteBuf, NbtComponent> PACKET_CODEC;
	private NbtCompound nbt;
	public NbtComponent(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static NbtComponent of(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public boolean matches(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static void set(ComponentType<NbtComponent> type, ItemStack stack, Consumer<NbtCompound> nbtSetter) { throw new UnsupportedOperationException(); }
	public static void set(ComponentType<NbtComponent> type, ItemStack stack, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtComponent apply(Consumer<NbtCompound> nbtConsumer) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public NbtCompound copyNbt() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public NbtComponent() {}
}
