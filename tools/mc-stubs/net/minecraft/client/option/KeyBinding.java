package net.minecraft.client.option;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class KeyBinding implements Comparable<KeyBinding> {
	private static Map<String, KeyBinding> KEYS_BY_ID;
	private static Map<InputUtil.Key, List<KeyBinding>> KEY_TO_BINDINGS;
	private String id;
	private InputUtil.Key defaultKey;
	private KeyBinding.Category category;
	private int sortOrder;
	public InputUtil.Key boundKey;
	private boolean pressed;
	private int timesPressed;
	public static void onKeyPressed(InputUtil.Key key) { throw new UnsupportedOperationException(); }
	public static void setKeyPressed(InputUtil.Key key, boolean pressed) { throw new UnsupportedOperationException(); }
	private static void forAllKeyBinds(InputUtil.Key key, Consumer<KeyBinding> keyConsumer) { throw new UnsupportedOperationException(); }
	public static void updatePressedStates() { throw new UnsupportedOperationException(); }
	public static void unpressAll() { throw new UnsupportedOperationException(); }
	public static void restoreToggleStates() { throw new UnsupportedOperationException(); }
	public static void untoggleStickyKeys() { throw new UnsupportedOperationException(); }
	public static void updateKeysByCode() { throw new UnsupportedOperationException(); }
	public KeyBinding(String id, int code, KeyBinding.Category category) { throw new UnsupportedOperationException(); }
	public KeyBinding(String id, InputUtil.Type type, int code, KeyBinding.Category category) { throw new UnsupportedOperationException(); }
	public KeyBinding(String id, InputUtil.Type type, int code, KeyBinding.Category category, int sortOrder) { throw new UnsupportedOperationException(); }
	public boolean isPressed() { throw new UnsupportedOperationException(); }
	public KeyBinding.Category getCategory() { throw new UnsupportedOperationException(); }
	public boolean wasPressed() { throw new UnsupportedOperationException(); }
	protected void reset() { throw new UnsupportedOperationException(); }
	protected boolean shouldSetOnGameFocus() { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public InputUtil.Key getDefaultKey() { throw new UnsupportedOperationException(); }
	public void setBoundKey(InputUtil.Key boundKey) { throw new UnsupportedOperationException(); }
	public int compareTo(KeyBinding other) { throw new UnsupportedOperationException(); }
	public static Supplier<Text> getLocalizedName(String id) { throw new UnsupportedOperationException(); }
	public boolean equals(KeyBinding other) { throw new UnsupportedOperationException(); }
	public boolean isUnbound() { throw new UnsupportedOperationException(); }
	public boolean matchesKey(KeyInput key) { throw new UnsupportedOperationException(); }
	public boolean matchesMouse(Click click) { throw new UnsupportedOperationException(); }
	public Text getBoundKeyLocalizedText() { throw new UnsupportedOperationException(); }
	public boolean isDefault() { throw new UnsupportedOperationException(); }
	public String getBoundKeyTranslationKey() { throw new UnsupportedOperationException(); }
	public void setPressed(boolean pressed) { throw new UnsupportedOperationException(); }
	private void registerBinding(InputUtil.Key key) { throw new UnsupportedOperationException(); }
	public static KeyBinding byId(String id) { throw new UnsupportedOperationException(); }
	public record Category(Identifier id) {
		static List<KeyBinding.Category> CATEGORIES;
		public static KeyBinding.Category MOVEMENT;
		public static KeyBinding.Category MISC;
		public static KeyBinding.Category MULTIPLAYER;
		public static KeyBinding.Category GAMEPLAY;
		public static KeyBinding.Category INVENTORY;
		public static KeyBinding.Category CREATIVE;
		public static KeyBinding.Category SPECTATOR;
		public static KeyBinding.Category DEBUG;
		private static KeyBinding.Category create(String name) { throw new UnsupportedOperationException(); }
		public static KeyBinding.Category create(Identifier id) { throw new UnsupportedOperationException(); }
		public Text getLabel() { throw new UnsupportedOperationException(); }
	}
	public KeyBinding() {}
}
