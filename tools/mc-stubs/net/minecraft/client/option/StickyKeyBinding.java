package net.minecraft.client.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.InputUtil;
import java.util.function.BooleanSupplier;

public class StickyKeyBinding extends KeyBinding {
	private BooleanSupplier toggleGetter;
	private boolean resetOnScreenClose;
	private boolean restore;
	public StickyKeyBinding(String id, int code, KeyBinding.Category category, BooleanSupplier toggleGetter, boolean restore) { throw new UnsupportedOperationException(); }
	public StickyKeyBinding(String id, InputUtil.Type type, int code, KeyBinding.Category category, BooleanSupplier toggleGetter, boolean restore) { throw new UnsupportedOperationException(); }
	protected boolean shouldSetOnGameFocus() { throw new UnsupportedOperationException(); }
	public void setPressed(boolean pressed) { throw new UnsupportedOperationException(); }
	protected void reset() { throw new UnsupportedOperationException(); }
	public boolean shouldRestoreOnScreenClose() { throw new UnsupportedOperationException(); }
	protected void untoggle() { throw new UnsupportedOperationException(); }
	public StickyKeyBinding() {}
}
