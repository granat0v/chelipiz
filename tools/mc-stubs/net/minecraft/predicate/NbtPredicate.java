package net.minecraft.predicate;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.util.ErrorReporter;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public record NbtPredicate(NbtCompound nbt) {
	private static Logger LOGGER;
	public static Codec<NbtPredicate> CODEC;
	public static PacketCodec<ByteBuf, NbtPredicate> PACKET_CODEC;
	public static String SELECTED_ITEM_KEY;
	public boolean test(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean test(NbtElement element) { throw new UnsupportedOperationException(); }
	public static NbtCompound entityToNbt(Entity entity) { throw new UnsupportedOperationException(); }
}
