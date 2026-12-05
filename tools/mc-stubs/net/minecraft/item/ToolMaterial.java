package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.component.type.WeaponComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import java.util.List;

public record ToolMaterial(TagKey<Block> incorrectBlocksForDrops, int durability, float speed, float attackDamageBonus, int enchantmentValue, TagKey<Item> repairItems) {
	public static ToolMaterial WOOD;
	public static ToolMaterial STONE;
	public static ToolMaterial COPPER;
	public static ToolMaterial IRON;
	public static ToolMaterial DIAMOND;
	public static ToolMaterial GOLD;
	public static ToolMaterial NETHERITE;
	private Item.Settings applyBaseSettings(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public Item.Settings applyToolSettings(Item.Settings settings, TagKey<Block> effectiveBlocks, float attackDamage, float attackSpeed, float disableBlockingForSeconds) { throw new UnsupportedOperationException(); }
	private AttributeModifiersComponent createToolAttributeModifiers(float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
	public Item.Settings applySwordSettings(Item.Settings settings, float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
	private AttributeModifiersComponent createSwordAttributeModifiers(float attackDamage, float attackSpeed) { throw new UnsupportedOperationException(); }
}
