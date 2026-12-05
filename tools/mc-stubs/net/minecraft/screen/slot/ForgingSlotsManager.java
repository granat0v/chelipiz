package net.minecraft.screen.slot;

import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ForgingSlotsManager {
	private List<ForgingSlot> inputSlots;
	private ForgingSlot resultSlot;
	public ForgingSlotsManager(List<ForgingSlot> inputSlots, ForgingSlot resultSlot) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	public ForgingSlot getInputSlot(int index) { throw new UnsupportedOperationException(); }
	public ForgingSlot getResultSlot() { throw new UnsupportedOperationException(); }
	public List<ForgingSlot> getInputSlots() { throw new UnsupportedOperationException(); }
	public int getInputSlotCount() { throw new UnsupportedOperationException(); }
	public int getResultSlotIndex() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private List<ForgingSlot> inputs;
		private ForgingSlot resultSlot;
		public Builder input(int slotId, int x, int y, Predicate<ItemStack> mayPlace) { throw new UnsupportedOperationException(); }
		public Builder output(int slotId, int x, int y) { throw new UnsupportedOperationException(); }
		public ForgingSlotsManager build() { throw new UnsupportedOperationException(); }
	}
	public record ForgingSlot(int slotId, int x, int y, Predicate<ItemStack> mayPlace) {
		static ForgingSlot DEFAULT;
	}
	public ForgingSlotsManager() {}
}
