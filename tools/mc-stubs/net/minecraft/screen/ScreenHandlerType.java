package net.minecraft.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;

public class ScreenHandlerType<T> implements ToggleableFeature {
	public static ScreenHandlerType<GenericContainerScreenHandler> GENERIC_9X1;
	public static ScreenHandlerType<GenericContainerScreenHandler> GENERIC_9X2;
	public static ScreenHandlerType<GenericContainerScreenHandler> GENERIC_9X3;
	public static ScreenHandlerType<GenericContainerScreenHandler> GENERIC_9X4;
	public static ScreenHandlerType<GenericContainerScreenHandler> GENERIC_9X5;
	public static ScreenHandlerType<GenericContainerScreenHandler> GENERIC_9X6;
	public static ScreenHandlerType<Generic3x3ContainerScreenHandler> GENERIC_3X3;
	public static ScreenHandlerType<CrafterScreenHandler> CRAFTER_3X3;
	public static ScreenHandlerType<AnvilScreenHandler> ANVIL;
	public static ScreenHandlerType<BeaconScreenHandler> BEACON;
	public static ScreenHandlerType<BlastFurnaceScreenHandler> BLAST_FURNACE;
	public static ScreenHandlerType<BrewingStandScreenHandler> BREWING_STAND;
	public static ScreenHandlerType<CraftingScreenHandler> CRAFTING;
	public static ScreenHandlerType<EnchantmentScreenHandler> ENCHANTMENT;
	public static ScreenHandlerType<FurnaceScreenHandler> FURNACE;
	public static ScreenHandlerType<GrindstoneScreenHandler> GRINDSTONE;
	public static ScreenHandlerType<HopperScreenHandler> HOPPER;
	public static ScreenHandlerType<LecternScreenHandler> LECTERN;
	public static ScreenHandlerType<LoomScreenHandler> LOOM;
	public static ScreenHandlerType<MerchantScreenHandler> MERCHANT;
	public static ScreenHandlerType<ShulkerBoxScreenHandler> SHULKER_BOX;
	public static ScreenHandlerType<SmithingScreenHandler> SMITHING;
	public static ScreenHandlerType<SmokerScreenHandler> SMOKER;
	public static ScreenHandlerType<CartographyTableScreenHandler> CARTOGRAPHY_TABLE;
	public static ScreenHandlerType<StonecutterScreenHandler> STONECUTTER;
	private FeatureSet requiredFeatures;
	private Factory<T> factory;
	public ScreenHandlerType(Factory<T> factory, FeatureSet requiredFeatures) { throw new UnsupportedOperationException(); }
	public T create(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	private static <T extends ScreenHandler>ScreenHandlerType<T> register(String id, Factory<T> factory) { throw new UnsupportedOperationException(); }
	private static <T extends ScreenHandler>ScreenHandlerType<T> register(String id, Factory<T> factory, FeatureFlag... requiredFeatures) { throw new UnsupportedOperationException(); }
	public interface Factory<T> {
		T create(int syncId, PlayerInventory playerInventory);
	}
	public ScreenHandlerType() {}
}
