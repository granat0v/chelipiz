package net.minecraft.client.realms.dto;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.PopupScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public class RealmsNotification {
	static Logger LOGGER;
	private static String NOTIFICATION_UUID_KEY;
	private static String DISMISSABLE_KEY;
	private static String SEEN_KEY;
	private static String TYPE_KEY;
	private static String VISIT_URL_TYPE;
	private static String INFO_POPUP_TYPE;
	static Text OPEN_LINK_TEXT;
	public UUID uuid;
	public boolean dismissable;
	public boolean seen;
	public String type;
	public RealmsNotification(UUID uuid, boolean dismissable, boolean seen, String type) { throw new UnsupportedOperationException(); }
	public boolean isSeen() { throw new UnsupportedOperationException(); }
	public boolean isDismissable() { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	public static List<RealmsNotification> parse(String json) { throw new UnsupportedOperationException(); }
	private static RealmsNotification fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public static class InfoPopup extends RealmsNotification {
		private static String TITLE_KEY;
		private static String MESSAGE_KEY;
		private static String IMAGE_KEY;
		private static String URL_BUTTON_KEY;
		private RealmsText title;
		private RealmsText message;
		private Identifier image;
		private RealmsNotification.UrlButton urlButton;
		public InfoPopup(RealmsNotification parent, RealmsText title, RealmsText message, Identifier image, RealmsNotification.UrlButton urlButton) { throw new UnsupportedOperationException(); }
		public static RealmsNotification.InfoPopup fromJson(RealmsNotification parent, JsonObject json) { throw new UnsupportedOperationException(); }
		public PopupScreen createScreen(Screen backgroundScreen, Consumer<UUID> dismissCallback) { throw new UnsupportedOperationException(); }
		public InfoPopup() {}
	}
	record UrlButton(String url, RealmsText urlText) {
		private static String URL_KEY;
		private static String URL_TEXT_KEY;
		public static RealmsNotification.UrlButton fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	}
	public static class VisitUrl extends RealmsNotification {
		private static String URL_KEY;
		private static String BUTTON_TEXT_KEY;
		private static String MESSAGE_KEY;
		private String url;
		private RealmsText buttonText;
		private RealmsText message;
		public VisitUrl(RealmsNotification parent, String url, RealmsText buttonText, RealmsText message) { throw new UnsupportedOperationException(); }
		public static RealmsNotification.VisitUrl fromJson(RealmsNotification parent, JsonObject json) { throw new UnsupportedOperationException(); }
		public Text getDefaultMessage() { throw new UnsupportedOperationException(); }
		public ButtonWidget createButton(Screen currentScreen) { throw new UnsupportedOperationException(); }
		public VisitUrl() {}
	}
	public RealmsNotification() {}
}
