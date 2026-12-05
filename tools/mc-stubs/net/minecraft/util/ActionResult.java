package net.minecraft.util;

import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public interface ActionResult {
	public static final ActionResult.Success SUCCESS = null;
	public static final ActionResult.Success SUCCESS_SERVER = null;
	public static final ActionResult.Success CONSUME = null;
	public static final ActionResult.Fail FAIL = null;
	public static final ActionResult.Pass PASS = null;
	public static final ActionResult.PassToDefaultBlockAction PASS_TO_DEFAULT_BLOCK_ACTION = null;
	default boolean isAccepted() { throw new UnsupportedOperationException(); }
	record Fail() implements ActionResult {
	}
	record ItemContext(boolean incrementStat, ItemStack newHandStack) {
		static ItemContext KEEP_HAND_STACK_NO_INCREMENT_STAT;
		static ItemContext KEEP_HAND_STACK;
	}
	record Pass() implements ActionResult {
	}
	record PassToDefaultBlockAction() implements ActionResult {
	}
	record Success(SwingSource swingSource, ItemContext itemContext) implements ActionResult {
		public boolean isAccepted() { throw new UnsupportedOperationException(); }
		public ActionResult.Success withNewHandStack(ItemStack newHandStack) { throw new UnsupportedOperationException(); }
		public ActionResult.Success noIncrementStat() { throw new UnsupportedOperationException(); }
		public boolean shouldIncrementStat() { throw new UnsupportedOperationException(); }
		public ItemStack getNewHandStack() { throw new UnsupportedOperationException(); }
	}
	enum SwingSource {
		NONE, CLIENT, SERVER;
	}
}
