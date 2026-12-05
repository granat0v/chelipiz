package net.minecraft.client.gui.screen.multiplayer;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ReconfiguringScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.WarningScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.LayoutWidget;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;

public class CodeOfConductScreen extends WarningScreen {
	private static Text TITLE_TEXT;
	private static Text CHECK_TEXT;
	private ServerInfo serverInfo;
	private String rawCodeOfConduct;
	private BooleanConsumer callback;
	private Screen backgroundScreen;
	public CodeOfConductScreen(ServerInfo serverInfo, Screen screen, Text text, String rawCodeOfConduct, BooleanConsumer callback) { throw new UnsupportedOperationException(); }
	public CodeOfConductScreen(ServerInfo serverInfo, Screen screen, String rawCodeOfConduct, BooleanConsumer callback) { throw new UnsupportedOperationException(); }
	protected LayoutWidget getLayout() { throw new UnsupportedOperationException(); }
	private void onAnswer(boolean acknowledged) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public CodeOfConductScreen() {}
}
