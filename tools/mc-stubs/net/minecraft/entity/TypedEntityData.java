package net.minecraft.entity;

import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import java.util.UUID;
import java.util.function.Consumer;

public final class TypedEntityData<IdType> implements TooltipAppender {
	private static Logger LOGGER;
	private static String ID_KEY;
	public IdType type;
	public NbtCompound nbt;
	public static <T>Codec<TypedEntityData<T>> createCodec(Codec<T> typeCodec) { throw new UnsupportedOperationException(); }
	public static <B extends ByteBuf, T>PacketCodec<B, TypedEntityData<T>> createPacketCodec(PacketCodec<B, T> typePacketCodec) { throw new UnsupportedOperationException(); }
	public TypedEntityData(IdType type, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static <T>TypedEntityData<T> create(T type, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static NbtCompound stripId(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public IdType getType() { throw new UnsupportedOperationException(); }
	public boolean contains(String key) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void applyToEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean applyToBlockEntity(BlockEntity blockEntity, RegistryWrapper.WrapperLookup registryLookup) { throw new UnsupportedOperationException(); }
	private NbtCompound getNbtWithoutIdInternal() { throw new UnsupportedOperationException(); }
	public NbtCompound getNbtWithoutId() { throw new UnsupportedOperationException(); }
	public NbtCompound copyNbtWithoutId() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public TypedEntityData() {}
}
