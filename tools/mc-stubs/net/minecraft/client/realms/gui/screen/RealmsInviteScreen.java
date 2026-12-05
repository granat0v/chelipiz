package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.concurrent.CompletableFuture;

public class RealmsInviteScreen extends RealmsScreen {
	private static Text INVITE_TEXT;
	private static Text INVITE_PROFILE_NAME_TEXT;
	private static Text INVITING_TEXT;
	private static Text PLAYER_ERROR_TEXT;
	private static Text PLAYER_NOT_FOUND_ERROR;
	private ThreePartsLayoutWidget layout;
	private TextFieldWidget nameWidget;
	private ButtonWidget inviteButton;
	private RealmsServer serverData;
	private RealmsConfigureWorldScreen configureScreen;
	private Text errorMessage;
	public RealmsInviteScreen(RealmsConfigureWorldScreen configureScreen, RealmsServer serverData) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	private void onInvite() { throw new UnsupportedOperationException(); }
	private void showError(Text errorMessage) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public RealmsInviteScreen() {}
}
