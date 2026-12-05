package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.realms.RealmsError;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;

public class RealmsGenericErrorScreen extends RealmsScreen {
	private static Text DEFAULT_ERROR_TITLE;
	private Screen parent;
	private Text errorDetail;
	private MultilineText errorDetailMultiline;
	public RealmsGenericErrorScreen(RealmsServiceException realmsServiceException, Screen parent) { throw new UnsupportedOperationException(); }
	public RealmsGenericErrorScreen(Text description, Screen parent) { throw new UnsupportedOperationException(); }
	public RealmsGenericErrorScreen(Text title, Text description, Screen parent) { throw new UnsupportedOperationException(); }
	public RealmsGenericErrorScreen(RealmsGenericErrorScreen.ErrorMessages errorMessages, Screen screen) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	record ErrorMessages(Text title, Text detail) {
		static RealmsGenericErrorScreen.ErrorMessages fromException(RealmsServiceException realmsServiceException) { throw new UnsupportedOperationException(); }
	}
	public RealmsGenericErrorScreen() {}
}
