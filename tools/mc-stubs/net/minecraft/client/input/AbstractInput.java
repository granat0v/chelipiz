package net.minecraft.client.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.InputUtil;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface AbstractInput {
	public static final int KEY_ESCAPE = 0;
	public static final int KEY_ENTER = 0;
	public static final int KEY_TAB = 0;
	public static final int KEY_RIGHT = 0;
	public static final int KEY_LEFT = 0;
	public static final int KEY_DOWN = 0;
	public static final int KEY_UP = 0;
	public static final int KEY_KP_ENTER = 0;
	public static final int KEY_A = 0;
	public static final int KEY_C = 0;
	public static final int KEY_V = 0;
	public static final int KEY_X = 0;
	public static final int KEY_SPACE = 0;
	public static final int KEY_0 = 0;
	public static final int KEY_9 = 0;
	public static final int MOD_SHIFT = 0;
	public static final int MOD_CTRL = 0;
	public static final int MOD_ALT = 0;
	public static final int NOT_A_NUMBER = 0;
	int getKeycode();
	int modifiers();
	default boolean isEnterOrSpace() { throw new UnsupportedOperationException(); }
	default boolean isEnter() { throw new UnsupportedOperationException(); }
	default boolean isEscape() { throw new UnsupportedOperationException(); }
	default boolean isLeft() { throw new UnsupportedOperationException(); }
	default boolean isRight() { throw new UnsupportedOperationException(); }
	default boolean isUp() { throw new UnsupportedOperationException(); }
	default boolean isDown() { throw new UnsupportedOperationException(); }
	default boolean isTab() { throw new UnsupportedOperationException(); }
	default int asNumber() { throw new UnsupportedOperationException(); }
	default boolean hasAlt() { throw new UnsupportedOperationException(); }
	default boolean hasShift() { throw new UnsupportedOperationException(); }
	default boolean hasCtrl() { throw new UnsupportedOperationException(); }
	default boolean hasCtrlOrCmd() { throw new UnsupportedOperationException(); }
	default boolean isSelectAll() { throw new UnsupportedOperationException(); }
	default boolean isCopy() { throw new UnsupportedOperationException(); }
	default boolean isPaste() { throw new UnsupportedOperationException(); }
	default boolean isCut() { throw new UnsupportedOperationException(); }
	@interface Modifier {
	}
}
