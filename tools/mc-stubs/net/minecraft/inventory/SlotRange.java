package net.minecraft.inventory;

import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.util.StringIdentifiable;

public interface SlotRange extends StringIdentifiable {
	IntList getSlotIds();
	default int getSlotCount() { throw new UnsupportedOperationException(); }
	static SlotRange create(String name, IntList slotIds) { throw new UnsupportedOperationException(); }
}
