package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Scroller;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.BundleItemSelectedC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.joml.Vector2i;

public class BundleTooltipSubmenuHandler implements TooltipSubmenuHandler {
	private static int NO_SELECTION;
	private MinecraftClient client;
	private Scroller scroller;
	public BundleTooltipSubmenuHandler(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public boolean isApplicableTo(Slot slot) { throw new UnsupportedOperationException(); }
	public boolean onScroll(double horizontal, double vertical, int slotId, ItemStack item) { throw new UnsupportedOperationException(); }
	public void reset(Slot slot) { throw new UnsupportedOperationException(); }
	public void onMouseClick(Slot slot, SlotActionType actionType) { throw new UnsupportedOperationException(); }
	public void reset(ItemStack item, int slotId) { throw new UnsupportedOperationException(); }
	private void sendPacket(ItemStack item, int slotId, int selectedItemIndex) { throw new UnsupportedOperationException(); }
	public BundleTooltipSubmenuHandler() {}
}
