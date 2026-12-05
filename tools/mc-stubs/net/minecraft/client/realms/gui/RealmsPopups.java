package net.minecraft.client.realms.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.PopupScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public class RealmsPopups {
	private static int INFO_TEXT_COLOR;
	private static Text INFO_TEXT;
	private static Text WARNING_TEXT;
	public static PopupScreen createCustomPopup(Screen parent, Text title, Text message, Consumer<PopupScreen> onContinuePressed) { throw new UnsupportedOperationException(); }
	public static PopupScreen createInfoPopup(Screen parent, Text message, Consumer<PopupScreen> onContinuePressed) { throw new UnsupportedOperationException(); }
	public static PopupScreen createContinuableWarningPopup(Screen parent, Text message, Consumer<PopupScreen> onContinuePressed) { throw new UnsupportedOperationException(); }
	public static PopupScreen createNonContinuableWarningPopup(Screen parent, Text message, Consumer<PopupScreen> onOkPressed) { throw new UnsupportedOperationException(); }
}
