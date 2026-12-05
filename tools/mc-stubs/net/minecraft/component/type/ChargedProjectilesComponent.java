package net.minecraft.component.type;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.List;
import java.util.function.Consumer;

public final class ChargedProjectilesComponent implements TooltipAppender {
	public static ChargedProjectilesComponent DEFAULT;
	public static Codec<ChargedProjectilesComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, ChargedProjectilesComponent> PACKET_CODEC;
	private List<ItemStack> projectiles;
	public ChargedProjectilesComponent(List<ItemStack> projectiles) { throw new UnsupportedOperationException(); }
	public static ChargedProjectilesComponent of(ItemStack projectile) { throw new UnsupportedOperationException(); }
	public static ChargedProjectilesComponent of(List<ItemStack> projectiles) { throw new UnsupportedOperationException(); }
	public boolean contains(Item item) { throw new UnsupportedOperationException(); }
	public List<ItemStack> getProjectiles() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	private static void appendProjectileTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, ItemStack projectile, int count) { throw new UnsupportedOperationException(); }
	public ChargedProjectilesComponent() {}
}
