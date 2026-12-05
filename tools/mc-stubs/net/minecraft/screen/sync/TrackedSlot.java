package net.minecraft.screen.sync;

import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public interface TrackedSlot {
	public static final TrackedSlot ALWAYS_IN_SYNC = null;
	void setReceivedStack(ItemStack receivedStack);
	void setReceivedHash(ItemStackHash receivedHash);
	boolean isInSync(ItemStack actualStack);
	class Impl implements TrackedSlot {
		private ComponentChangesHash.ComponentHasher hasher;
		private ItemStack receivedStack;
		private ItemStackHash receivedHash;
		public Impl(ComponentChangesHash.ComponentHasher hasher) { throw new UnsupportedOperationException(); }
		public void setReceivedStack(ItemStack receivedStack) { throw new UnsupportedOperationException(); }
		public void setReceivedHash(ItemStackHash receivedHash) { throw new UnsupportedOperationException(); }
		public boolean isInSync(ItemStack actualStack) { throw new UnsupportedOperationException(); }
		public void copyFrom(Impl slot) { throw new UnsupportedOperationException(); }
		public Impl() {}
	}
}
