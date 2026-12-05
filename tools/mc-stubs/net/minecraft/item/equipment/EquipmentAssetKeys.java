package net.minecraft.item.equipment;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Map;

public interface EquipmentAssetKeys {
	public static final RegistryKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY = null;
	public static final RegistryKey<EquipmentAsset> LEATHER = null;
	public static final RegistryKey<EquipmentAsset> COPPER = null;
	public static final RegistryKey<EquipmentAsset> CHAINMAIL = null;
	public static final RegistryKey<EquipmentAsset> IRON = null;
	public static final RegistryKey<EquipmentAsset> GOLD = null;
	public static final RegistryKey<EquipmentAsset> DIAMOND = null;
	public static final RegistryKey<EquipmentAsset> TURTLE_SCUTE = null;
	public static final RegistryKey<EquipmentAsset> NETHERITE = null;
	public static final RegistryKey<EquipmentAsset> ARMADILLO_SCUTE = null;
	public static final RegistryKey<EquipmentAsset> ELYTRA = null;
	public static final RegistryKey<EquipmentAsset> SADDLE = null;
	public static final Map<DyeColor, RegistryKey<EquipmentAsset>> CARPET_FROM_COLOR = null;
	public static final RegistryKey<EquipmentAsset> TRADER_LLAMA = null;
	public static final Map<DyeColor, RegistryKey<EquipmentAsset>> HARNESS_FROM_COLOR = null;
	static RegistryKey<EquipmentAsset> register(String name) { throw new UnsupportedOperationException(); }
}
