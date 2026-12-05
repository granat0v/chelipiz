package net.minecraft.screen;

import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.Slot;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class BeaconScreenHandler extends ScreenHandler {
	private static int PAYMENT_SLOT_ID;
	private static int PROPERTY_COUNT;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private static int PROP_LEVEL;
	private static int PROP_PRIMARY_EFFECT;
	private static int PROP_SECONDARY_EFFECT;
	private Inventory payment;
	private PaymentSlot paymentSlot;
	private ScreenHandlerContext context;
	private PropertyDelegate propertyDelegate;
	public BeaconScreenHandler(int syncId, Inventory inventory) { throw new UnsupportedOperationException(); }
	public BeaconScreenHandler(int syncId, Inventory inventory, PropertyDelegate propertyDelegate, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setProperty(int id, int value) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public int getProperties() { throw new UnsupportedOperationException(); }
	public static int getRawIdForStatusEffect(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<StatusEffect> getStatusEffectForRawId(int id) { throw new UnsupportedOperationException(); }
	public RegistryEntry<StatusEffect> getPrimaryEffect() { throw new UnsupportedOperationException(); }
	public RegistryEntry<StatusEffect> getSecondaryEffect() { throw new UnsupportedOperationException(); }
	public void setEffects(Optional<RegistryEntry<StatusEffect>> primary, Optional<RegistryEntry<StatusEffect>> secondary) { throw new UnsupportedOperationException(); }
	public boolean hasPayment() { throw new UnsupportedOperationException(); }
	static class PaymentSlot extends Slot {
		public PaymentSlot(Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
		public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
		public int getMaxItemCount() { throw new UnsupportedOperationException(); }
		public PaymentSlot() {}
	}
	public BeaconScreenHandler() {}
}
