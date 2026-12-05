package net.minecraft.item.equipment.trim;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProvidesTrimMaterialComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Optional;

public class ArmorTrimMaterials {
	public static RegistryKey<ArmorTrimMaterial> QUARTZ;
	public static RegistryKey<ArmorTrimMaterial> IRON;
	public static RegistryKey<ArmorTrimMaterial> NETHERITE;
	public static RegistryKey<ArmorTrimMaterial> REDSTONE;
	public static RegistryKey<ArmorTrimMaterial> COPPER;
	public static RegistryKey<ArmorTrimMaterial> GOLD;
	public static RegistryKey<ArmorTrimMaterial> EMERALD;
	public static RegistryKey<ArmorTrimMaterial> DIAMOND;
	public static RegistryKey<ArmorTrimMaterial> LAPIS;
	public static RegistryKey<ArmorTrimMaterial> AMETHYST;
	public static RegistryKey<ArmorTrimMaterial> RESIN;
	public static void bootstrap(Registerable<ArmorTrimMaterial> registry) { throw new UnsupportedOperationException(); }
	public static Optional<RegistryEntry<ArmorTrimMaterial>> get(RegistryWrapper.WrapperLookup registries, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<ArmorTrimMaterial> registry, RegistryKey<ArmorTrimMaterial> key, Style style, ArmorTrimAssets assets) { throw new UnsupportedOperationException(); }
	private static RegistryKey<ArmorTrimMaterial> of(String id) { throw new UnsupportedOperationException(); }
}
