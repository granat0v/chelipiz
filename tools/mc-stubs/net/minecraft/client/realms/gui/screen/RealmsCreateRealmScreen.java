package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.NoticeScreen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.task.WorldCreationTask;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Util;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

public class RealmsCreateRealmScreen extends RealmsScreen {
	private static Text TITLE_TEXT;
	private static Text WORLD_NAME_TEXT;
	private static Text WORLD_DESCRIPTION_TEXT;
	private static int NAME_MAX_LENGTH;
	private static int DESCRIPTION_MAX_LENGTH;
	private RealmsMainScreen parent;
	private ThreePartsLayoutWidget layout;
	private TextFieldWidget nameBox;
	private TextFieldWidget descriptionBox;
	private Runnable worldCreator;
	public RealmsCreateRealmScreen(RealmsMainScreen parent, RealmsServer server, boolean prerelease) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	private void createWorld(RealmsServer realmsServer, boolean prerelease) { throw new UnsupportedOperationException(); }
	private static RealmsServer createPrereleaseServer(RealmsServer parent) { throw new UnsupportedOperationException(); }
	private void createWorld(RealmsServer server) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public RealmsCreateRealmScreen() {}
}
