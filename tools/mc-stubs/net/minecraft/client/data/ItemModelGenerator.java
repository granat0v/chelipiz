package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemAsset;
import net.minecraft.client.render.item.model.BundleSelectedItemModel;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.RangeDispatchItemModel;
import net.minecraft.client.render.item.model.SelectItemModel;
import net.minecraft.client.render.item.model.special.ShieldModelRenderer;
import net.minecraft.client.render.item.model.special.TridentModelRenderer;
import net.minecraft.client.render.item.property.bool.BooleanProperty;
import net.minecraft.client.render.item.property.bool.BrokenProperty;
import net.minecraft.client.render.item.property.bool.BundleHasSelectedItemProperty;
import net.minecraft.client.render.item.property.bool.FishingRodCastProperty;
import net.minecraft.client.render.item.property.numeric.*;
import net.minecraft.client.render.item.property.select.ChargeTypeProperty;
import net.minecraft.client.render.item.property.select.DisplayContextProperty;
import net.minecraft.client.render.item.property.select.TrimMaterialProperty;
import net.minecraft.client.render.item.tint.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.Items;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.trim.ArmorTrimAssets;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;

public class ItemModelGenerator {
	private static int DEFAULT_LEATHER_COLOR;
	private static TintSource UNTINTED;
	public static Identifier HELMET_TRIM_ID_PREFIX;
	public static Identifier CHESTPLATE_TRIM_ID_PREFIX;
	public static Identifier LEGGINGS_TRIM_ID_PREFIX;
	public static Identifier BOOTS_TRIM_ID_PREFIX;
	public static List<ItemModelGenerator.TrimMaterial> TRIM_MATERIALS;
	public ItemModelOutput output;
	public BiConsumer<Identifier, ModelSupplier> modelCollector;
	public static Identifier getTrimAssetIdPrefix(String prefix) { throw new UnsupportedOperationException(); }
	public ItemModelGenerator(ItemModelOutput output, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public final void register(Item item) { throw new UnsupportedOperationException(); }
	public final Identifier upload(Item item, Model model) { throw new UnsupportedOperationException(); }
	public final void register(Item item, Model model) { throw new UnsupportedOperationException(); }
	public final Identifier registerSubModel(Item item, String suffix, Model model) { throw new UnsupportedOperationException(); }
	public final Identifier uploadWithTextureSource(Item item, Item textureSourceItem, Model model) { throw new UnsupportedOperationException(); }
	public final void registerWithTextureSource(Item item, Item textureSourceItem, Model model) { throw new UnsupportedOperationException(); }
	public final void registerWithTintedOverlay(Item item, TintSource tint) { throw new UnsupportedOperationException(); }
	public final void registerWithTintedLayer(Item item, String layer1Suffix, TintSource tint) { throw new UnsupportedOperationException(); }
	public final void registerDyeableWithOverlay(Item item, int defaultColor) { throw new UnsupportedOperationException(); }
	public final List<RangeDispatchItemModel.Entry> createCompassRangeDispatchEntries(Item item) { throw new UnsupportedOperationException(); }
	public final void registerCompass(Item item) { throw new UnsupportedOperationException(); }
	public final void registerRecoveryCompass(Item item) { throw new UnsupportedOperationException(); }
	public final void registerClock(Item clock) { throw new UnsupportedOperationException(); }
	public final Identifier uploadTwoLayers(Item item, Identifier layer0, Identifier layer1) { throw new UnsupportedOperationException(); }
	public final Identifier uploadArmor(Identifier id, Identifier layer0, Identifier layer1) { throw new UnsupportedOperationException(); }
	public final void uploadArmor(Identifier id, Identifier layer0, Identifier layer1, Identifier layer2) { throw new UnsupportedOperationException(); }
	public final void registerArmor(Item item, RegistryKey<EquipmentAsset> equipmentKey, Identifier trimIdPrefix, boolean dyeable) { throw new UnsupportedOperationException(); }
	public final void registerBundle(Item item) { throw new UnsupportedOperationException(); }
	public final Identifier uploadOpenBundleModel(Item item, Model model, String textureSuffix) { throw new UnsupportedOperationException(); }
	public final void registerBow(Item item) { throw new UnsupportedOperationException(); }
	public final void registerCrossbow(Item item) { throw new UnsupportedOperationException(); }
	public final void registerCondition(Item item, BooleanProperty property, ItemModel.Unbaked onTrue, ItemModel.Unbaked onFalse) { throw new UnsupportedOperationException(); }
	public final void registerWithBrokenCondition(Item item) { throw new UnsupportedOperationException(); }
	public final void registerBrush(Item item) { throw new UnsupportedOperationException(); }
	public final void registerFishingRod(Item item) { throw new UnsupportedOperationException(); }
	public final void registerGoatHorn(Item item) { throw new UnsupportedOperationException(); }
	public final void registerShield(Item item) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked createModelWithInHandVariant(ItemModel.Unbaked model, ItemModel.Unbaked inHandModel) { throw new UnsupportedOperationException(); }
	public final void registerWithInHandModel(Item item) { throw new UnsupportedOperationException(); }
	public final void registerTrident(Item item) { throw new UnsupportedOperationException(); }
	public final void registerSpear(Item item) { throw new UnsupportedOperationException(); }
	public final void registerPotionTinted(Item item, Identifier model) { throw new UnsupportedOperationException(); }
	public final void registerPotion(Item item) { throw new UnsupportedOperationException(); }
	public final void registerTippedArrow(Item item) { throw new UnsupportedOperationException(); }
	public final void registerDyeable(Item item, int defaultColor) { throw new UnsupportedOperationException(); }
	public final void registerWithDyeableOverlay(Item item) { throw new UnsupportedOperationException(); }
	public void register() { throw new UnsupportedOperationException(); }
	public record TrimMaterial(ArmorTrimAssets assets, RegistryKey<ArmorTrimMaterial> materialKey) {
	}
	public ItemModelGenerator() {}
}
