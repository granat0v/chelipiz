package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public record ContainerLootComponent(RegistryKey<LootTable> lootTable, long seed) implements TooltipAppender {
	private static Text UNKNOWN_LOOT_TABLE_TOOLTIP_TEXT;
	public static Codec<ContainerLootComponent> CODEC;
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
