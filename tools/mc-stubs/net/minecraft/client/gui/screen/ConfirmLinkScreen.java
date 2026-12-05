package net.minecraft.client.gui.screen;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.TextWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import java.net.URI;

public class ConfirmLinkScreen extends ConfirmScreen {
	private static Text WARNING;
	private static int BUTTON_WIDTH;
	private String link;
	private boolean drawWarning;
	public ConfirmLinkScreen(BooleanConsumer callback, String link, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public ConfirmLinkScreen(BooleanConsumer callback, Text title, String link, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public ConfirmLinkScreen(BooleanConsumer callback, Text title, URI link, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public ConfirmLinkScreen(BooleanConsumer callback, Text title, Text message, URI link, Text noText, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public ConfirmLinkScreen(BooleanConsumer callback, Text title, Text message, String link, Text noText, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	protected static MutableText getConfirmText(boolean linkTrusted, String link) { throw new UnsupportedOperationException(); }
	protected static MutableText getConfirmText(boolean linkTrusted) { throw new UnsupportedOperationException(); }
	protected void initExtras() { throw new UnsupportedOperationException(); }
	protected void addButtons(DirectionalLayoutWidget buttonLayout) { throw new UnsupportedOperationException(); }
	public void copyToClipboard() { throw new UnsupportedOperationException(); }
	public static void open(Screen parent, String url, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public static void open(Screen parent, URI uri, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public static void open(Screen parent, URI uri) { throw new UnsupportedOperationException(); }
	public static void open(Screen parent, String url) { throw new UnsupportedOperationException(); }
	public static ButtonWidget.PressAction opening(Screen parent, String url, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public static ButtonWidget.PressAction opening(Screen parent, URI uri, boolean linkTrusted) { throw new UnsupportedOperationException(); }
	public static ButtonWidget.PressAction opening(Screen parent, String url) { throw new UnsupportedOperationException(); }
	public static ButtonWidget.PressAction opening(Screen parent, URI uri) { throw new UnsupportedOperationException(); }
	public ConfirmLinkScreen() {}
}
