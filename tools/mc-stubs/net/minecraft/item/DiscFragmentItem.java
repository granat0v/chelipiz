package net.minecraft.item;

import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.function.Consumer;

public class DiscFragmentItem extends Item {
	public DiscFragmentItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) { throw new UnsupportedOperationException(); }
	public MutableText getDescription() { throw new UnsupportedOperationException(); }
	public DiscFragmentItem() {}
}
