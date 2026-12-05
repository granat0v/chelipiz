package net.minecraft.item;

import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.List;
import java.util.function.Consumer;

public class SmithingTemplateItem extends Item {
	private static Formatting TITLE_FORMATTING;
	private static Formatting DESCRIPTION_FORMATTING;
	private static Text INGREDIENTS_TEXT;
	private static Text APPLIES_TO_TEXT;
	private static Text SMITHING_TEMPLATE_TEXT;
	private static Text ARMOR_TRIM_APPLIES_TO_TEXT;
	private static Text ARMOR_TRIM_INGREDIENTS_TEXT;
	private static Text ARMOR_TRIM_BASE_SLOT_DESCRIPTION_TEXT;
	private static Text ARMOR_TRIM_ADDITIONS_SLOT_DESCRIPTION_TEXT;
	private static Text NETHERITE_UPGRADE_APPLIES_TO_TEXT;
	private static Text NETHERITE_UPGRADE_INGREDIENTS_TEXT;
	private static Text NETHERITE_UPGRADE_BASE_SLOT_DESCRIPTION_TEXT;
	private static Text NETHERITE_UPGRADE_ADDITIONS_SLOT_DESCRIPTION_TEXT;
	private static Identifier EMPTY_ARMOR_SLOT_HELMET_TEXTURE;
	private static Identifier EMPTY_ARMOR_SLOT_CHESTPLATE_TEXTURE;
	private static Identifier EMPTY_ARMOR_SLOT_LEGGINGS_TEXTURE;
	private static Identifier EMPTY_ARMOR_SLOT_BOOTS_TEXTURE;
	private static Identifier EMPTY_SLOT_HOE_TEXTURE;
	private static Identifier EMPTY_SLOT_AXE_TEXTURE;
	private static Identifier EMPTY_SLOT_SWORD_TEXTURE;
	private static Identifier EMPTY_SLOT_SHOVEL_TEXTURE;
	private static Identifier EMPTY_SLOT_SPEAR_TEXTURE;
	private static Identifier EMPTY_SLOT_PICKAXE_TEXTURE;
	private static Identifier EMPTY_SLOT_INGOT_TEXTURE;
	private static Identifier EMPTY_SLOT_REDSTONE_DUST_TEXTURE;
	private static Identifier EMPTY_SLOT_QUARTZ_TEXTURE;
	private static Identifier EMPTY_SLOT_EMERALD_TEXTURE;
	private static Identifier EMPTY_SLOT_DIAMOND_TEXTURE;
	private static Identifier EMPTY_SLOT_LAPIS_LAZULI_TEXTURE;
	private static Identifier EMPTY_SLOT_AMETHYST_SHARD_TEXTURE;
	private static Identifier EMPTY_SLOT_NAUTILUS_ARMOR_TEXTURE;
	private Text appliesToText;
	private Text ingredientsText;
	private Text baseSlotDescriptionText;
	private Text additionsSlotDescriptionText;
	private List<Identifier> emptyBaseSlotTextures;
	private List<Identifier> emptyAdditionsSlotTextures;
	public SmithingTemplateItem(Text appliesToText, Text ingredientsText, Text baseSlotDescriptionText, Text additionsSlotDescriptionText, List<Identifier> emptyBaseSlotTextures, List<Identifier> emptyAdditionsSlotTextures, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public static SmithingTemplateItem of(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public static SmithingTemplateItem createNetheriteUpgrade(Item.Settings settings) { throw new UnsupportedOperationException(); }
	private static List<Identifier> getArmorTrimEmptyBaseSlotTextures() { throw new UnsupportedOperationException(); }
	private static List<Identifier> getArmorTrimEmptyAdditionsSlotTextures() { throw new UnsupportedOperationException(); }
	private static List<Identifier> getNetheriteUpgradeEmptyBaseSlotTextures() { throw new UnsupportedOperationException(); }
	private static List<Identifier> getNetheriteUpgradeEmptyAdditionsSlotTextures() { throw new UnsupportedOperationException(); }
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) { throw new UnsupportedOperationException(); }
	public Text getBaseSlotDescription() { throw new UnsupportedOperationException(); }
	public Text getAdditionsSlotDescription() { throw new UnsupportedOperationException(); }
	public List<Identifier> getEmptyBaseSlotTextures() { throw new UnsupportedOperationException(); }
	public List<Identifier> getEmptyAdditionsSlotTextures() { throw new UnsupportedOperationException(); }
	public SmithingTemplateItem() {}
}
