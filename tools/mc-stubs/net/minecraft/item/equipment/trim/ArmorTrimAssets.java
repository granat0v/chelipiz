package net.minecraft.item.equipment.trim;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.Map;

public record ArmorTrimAssets(ArmorTrimAssets.AssetId base, Map<RegistryKey<EquipmentAsset>, ArmorTrimAssets.AssetId> overrides) {
	public static String MATERIAL_SEPARATOR;
	public static MapCodec<ArmorTrimAssets> CODEC;
	public static PacketCodec<ByteBuf, ArmorTrimAssets> PACKET_CODEC;
	public static ArmorTrimAssets QUARTZ;
	public static ArmorTrimAssets IRON;
	public static ArmorTrimAssets NETHERITE;
	public static ArmorTrimAssets REDSTONE;
	public static ArmorTrimAssets COPPER;
	public static ArmorTrimAssets GOLD;
	public static ArmorTrimAssets EMERALD;
	public static ArmorTrimAssets DIAMOND;
	public static ArmorTrimAssets LAPIS;
	public static ArmorTrimAssets AMETHYST;
	public static ArmorTrimAssets RESIN;
	public static ArmorTrimAssets of(String suffix) { throw new UnsupportedOperationException(); }
	public static ArmorTrimAssets of(String suffix, Map<RegistryKey<EquipmentAsset>, String> overrides) { throw new UnsupportedOperationException(); }
	public ArmorTrimAssets.AssetId getAssetId(RegistryKey<EquipmentAsset> equipmentAsset) { throw new UnsupportedOperationException(); }
	public record AssetId(String suffix) {
		public static Codec<ArmorTrimAssets.AssetId> CODEC;
		public static PacketCodec<ByteBuf, ArmorTrimAssets.AssetId> PACKET_CODEC;
	}
}
