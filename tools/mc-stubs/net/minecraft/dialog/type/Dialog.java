package net.minecraft.dialog.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.dialog.DialogCommonData;
import net.minecraft.dialog.action.DialogAction;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public interface Dialog {
	public static final Codec<Integer> WIDTH_CODEC = null;
	public static final Codec<Dialog> CODEC = null;
	public static final Codec<RegistryEntry<Dialog>> ENTRY_CODEC = null;
	public static final Codec<RegistryEntryList<Dialog>> ENTRY_LIST_CODEC = null;
	public static final PacketCodec<RegistryByteBuf, RegistryEntry<Dialog>> ENTRY_PACKET_CODEC = null;
	public static final PacketCodec<ByteBuf, Dialog> PACKET_CODEC = null;
	DialogCommonData common();
	MapCodec<? extends Dialog> getCodec();
	Optional<DialogAction> getCancelAction();
}
