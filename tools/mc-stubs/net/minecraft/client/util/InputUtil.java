package net.minecraft.client.util;

import com.google.common.base.Suppliers;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Language;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.*;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodType;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class InputUtil {
	private static MethodHandle GLFW_RAW_MOUSE_MOTION_SUPPORTED_HANDLE;
	private static int GLFW_RAW_MOUSE_MOTION;
	public static int GLFW_KEY_0;
	public static int GLFW_KEY_1;
	public static int GLFW_KEY_2;
	public static int GLFW_KEY_3;
	public static int GLFW_KEY_4;
	public static int GLFW_KEY_5;
	public static int GLFW_KEY_6;
	public static int GLFW_KEY_7;
	public static int GLFW_KEY_8;
	public static int GLFW_KEY_9;
	public static int GLFW_KEY_A;
	public static int GLFW_KEY_B;
	public static int GLFW_KEY_C;
	public static int GLFW_KEY_D;
	public static int GLFW_KEY_E;
	public static int GLFW_KEY_F;
	public static int GLFW_KEY_G;
	public static int GLFW_KEY_H;
	public static int GLFW_KEY_I;
	public static int GLFW_KEY_J;
	public static int GLFW_KEY_K;
	public static int GLFW_KEY_L;
	public static int GLFW_KEY_M;
	public static int GLFW_KEY_N;
	public static int GLFW_KEY_O;
	public static int GLFW_KEY_P;
	public static int GLFW_KEY_Q;
	public static int GLFW_KEY_R;
	public static int GLFW_KEY_S;
	public static int GLFW_KEY_T;
	public static int GLFW_KEY_U;
	public static int GLFW_KEY_V;
	public static int GLFW_KEY_W;
	public static int GLFW_KEY_X;
	public static int GLFW_KEY_Y;
	public static int GLFW_KEY_Z;
	public static int GLFW_KEY_F1;
	public static int GLFW_KEY_F2;
	public static int GLFW_KEY_F3;
	public static int GLFW_KEY_F4;
	public static int GLFW_KEY_F5;
	public static int GLFW_KEY_F6;
	public static int GLFW_KEY_F7;
	public static int GLFW_KEY_F8;
	public static int GLFW_KEY_F9;
	public static int GLFW_KEY_F10;
	public static int GLFW_KEY_F11;
	public static int GLFW_KEY_F12;
	public static int GLFW_KEY_F13;
	public static int GLFW_KEY_F14;
	public static int GLFW_KEY_F15;
	public static int GLFW_KEY_F16;
	public static int GLFW_KEY_F17;
	public static int GLFW_KEY_F18;
	public static int GLFW_KEY_F19;
	public static int GLFW_KEY_F20;
	public static int GLFW_KEY_F21;
	public static int GLFW_KEY_F22;
	public static int GLFW_KEY_F23;
	public static int GLFW_KEY_F24;
	public static int GLFW_KEY_F25;
	public static int GLFW_KEY_NUM_LOCK;
	public static int GLFW_KEY_KP_0;
	public static int GLFW_KEY_KP_1;
	public static int GLFW_KEY_KP_2;
	public static int GLFW_KEY_KP_3;
	public static int GLFW_KEY_KP_4;
	public static int GLFW_KEY_KP_5;
	public static int GLFW_KEY_KP_6;
	public static int GLFW_KEY_KP_7;
	public static int GLFW_KEY_KP_8;
	public static int GLFW_KEY_KP_9;
	public static int GLFW_KEY_KP_DECIMAL;
	public static int GLFW_KEY_KP_DIVIDE;
	public static int GLFW_KEY_KP_MULTIPLY;
	public static int GLFW_KEY_KP_SUBTRACT;
	public static int GLFW_KEY_KP_ADD;
	public static int GLFW_KEY_KP_ENTER;
	public static int GLFW_KEY_KP_EQUAL;
	public static int GLFW_KEY_DOWN;
	public static int GLFW_KEY_LEFT;
	public static int GLFW_KEY_RIGHT;
	public static int GLFW_KEY_UP;
	public static int GLFW_KEY_APOSTROPHE;
	public static int GLFW_KEY_BACKSLASH;
	public static int GLFW_KEY_COMMA;
	public static int GLFW_KEY_EQUAL;
	public static int GLFW_KEY_GRAVE_ACCENT;
	public static int GLFW_KEY_LEFT_BRACKET;
	public static int GLFW_KEY_MINUS;
	public static int GLFW_KEY_PERIOD;
	public static int GLFW_KEY_RIGHT_BRACKET;
	public static int GLFW_KEY_SEMICOLON;
	public static int GLFW_KEY_SLASH;
	public static int GLFW_KEY_SPACE;
	public static int GLFW_KEY_TAB;
	public static int GLFW_KEY_LEFT_ALT;
	public static int GLFW_KEY_LEFT_CONTROL;
	public static int GLFW_KEY_LEFT_SHIFT;
	public static int GLFW_KEY_LEFT_SUPER;
	public static int GLFW_KEY_RIGHT_ALT;
	public static int GLFW_KEY_RIGHT_CONTROL;
	public static int GLFW_KEY_RIGHT_SHIFT;
	public static int GLFW_KEY_RIGHT_SUPER;
	public static int GLFW_KEY_ENTER;
	public static int GLFW_KEY_ESCAPE;
	public static int GLFW_KEY_BACKSPACE;
	public static int GLFW_KEY_DELETE;
	public static int GLFW_KEY_END;
	public static int GLFW_KEY_HOME;
	public static int GLFW_KEY_INSERT;
	public static int GLFW_KEY_PAGE_DOWN;
	public static int GLFW_KEY_PAGE_UP;
	public static int GLFW_KEY_CAPS_LOCK;
	public static int GLFW_KEY_PAUSE;
	public static int GLFW_KEY_SCROLL_LOCK;
	public static int GLFW_KEY_PRINT_SCREEN;
	public static int GLFW_KEY_MENU;
	public static int GLFW_KEY_WORLD_1;
	public static int GLFW_KEY_WORLD_2;
	public static int GLFW_PRESS;
	public static int GLFW_RELEASE;
	public static int GLFW_REPEAT;
	public static int GLFW_MOUSE_BUTTON_LEFT;
	public static int GLFW_MOUSE_BUTTON_RIGHT;
	public static int GLFW_MOUSE_BUTTON_MIDDLE;
	public static int GLFW_MOUSE_BUTTON_4;
	public static int GLFW_MOUSE_BUTTON_5;
	public static int GLFW_MOUSE_BUTTON_6;
	public static int GLFW_MOUSE_BUTTON_7;
	public static int GLFW_MOUSE_BUTTON_1;
	public static int GLFW_MOD_SHIFT;
	public static int GLFW_MOD_CONTROL;
	public static int GLFW_MOD_ALT;
	public static int GLFW_MOD_SUPER;
	public static int GLFW_MOD_CAPS_LOCK;
	public static int GLFW_MOD_NUM_LOCK;
	public static int GLFW_CURSOR;
	public static int GLFW_CURSOR_DISABLED;
	public static int GLFW_CURSOR_NORMAL;
	public static Key UNKNOWN_KEY;
	public static Key fromKeyCode(KeyInput key) { throw new UnsupportedOperationException(); }
	public static Key fromTranslationKey(String translationKey) { throw new UnsupportedOperationException(); }
	public static boolean isKeyPressed(Window window, int code) { throw new UnsupportedOperationException(); }
	public static void setKeyboardCallbacks(Window window, GLFWKeyCallbackI keyCallback, GLFWCharModsCallbackI charModsCallback) { throw new UnsupportedOperationException(); }
	public static void setMouseCallbacks(Window window, GLFWCursorPosCallbackI cursorPosCallback, GLFWMouseButtonCallbackI mouseButtonCallback, GLFWScrollCallbackI scrollCallback, GLFWDropCallbackI dropCallback) { throw new UnsupportedOperationException(); }
	public static void setCursorParameters(Window window, int inputModeValue, double x, double y) { throw new UnsupportedOperationException(); }
	public static boolean isRawMouseMotionSupported() { throw new UnsupportedOperationException(); }
	public static void setRawMouseMotionMode(Window window, boolean enabled) { throw new UnsupportedOperationException(); }
	public static final class Key {
		static Map<String, Key> KEYS;
		private String translationKey;
		private Type type;
		private int code;
		private Supplier<Text> localizedText;
		public Key(String translationKey, Type type, int code) { throw new UnsupportedOperationException(); }
		public Type getCategory() { throw new UnsupportedOperationException(); }
		public int getCode() { throw new UnsupportedOperationException(); }
		public String getTranslationKey() { throw new UnsupportedOperationException(); }
		public Text getLocalizedText() { throw new UnsupportedOperationException(); }
		public OptionalInt toInt() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Key() {}
	}
	public @interface Keycode {
	}
	public enum Type {
		KEYSYM, SCANCODE, MOUSE;
		Type() {}
		private static String UNKNOWN_TRANSLATION_KEY;
		private Int2ObjectMap<Key> map;
		public String name;
		public BiFunction<Integer, String, Text> textTranslator;
		Type(String name, BiFunction<Integer, String, Text> textTranslator) { throw new UnsupportedOperationException(); }
		public Key createFromCode(int code) { throw new UnsupportedOperationException(); }
		private static void mapKey(Type type, String translationKey, int keyCode) { throw new UnsupportedOperationException(); }
	}
}
