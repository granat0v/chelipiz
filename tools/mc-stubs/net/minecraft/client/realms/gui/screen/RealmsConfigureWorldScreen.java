package net.minecraft.client.realms.gui.screen;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.tab.LoadingTab;
import net.minecraft.client.gui.tab.Tab;
import net.minecraft.client.gui.tab.TabManager;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.RealmsError;
import net.minecraft.client.realms.ServiceQuality;
import net.minecraft.client.realms.dto.*;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.screen.tab.*;
import net.minecraft.client.realms.task.CloseServerTask;
import net.minecraft.client.realms.task.OpenServerTask;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class RealmsConfigureWorldScreen extends RealmsScreen {
	private static Logger LOGGER;
	private static Text PLAY_BUTTON_TEXT;
	private RealmsMainScreen parent;
	private RealmsServer server;
	private RealmsRegionDataList regionDataList;
	private Map<RealmsRegion, ServiceQuality> regions;
	private long serverId;
	private boolean stateChanged;
	private TabManager tabManager;
	private ButtonWidget playButton;
	private TabNavigationWidget tabNavigation;
	public ThreePartsLayoutWidget layout;
	public RealmsConfigureWorldScreen(RealmsMainScreen parent, long serverId, RealmsServer server, RealmsRegionDataList regionDataList) { throw new UnsupportedOperationException(); }
	public RealmsConfigureWorldScreen(RealmsMainScreen parent, long serverId) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	private void onTabLoaded(Tab tab) { throw new UnsupportedOperationException(); }
	private void onTabUnloaded(Tab tab) { throw new UnsupportedOperationException(); }
	public int getContentHeight() { throw new UnsupportedOperationException(); }
	public int getHeaderHeight() { throw new UnsupportedOperationException(); }
	public Screen getParent() { throw new UnsupportedOperationException(); }
	public Screen createErrorScreen(RealmsServiceException error) { throw new UnsupportedOperationException(); }
	public void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	private void updatePlayButton() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	protected void renderDarkening(DrawContext context) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void fetchRegionDataList() { throw new UnsupportedOperationException(); }
	public void fetchServerData(long worldId) { throw new UnsupportedOperationException(); }
	private void refresh() { throw new UnsupportedOperationException(); }
	public void saveSlotSettings(RealmsSlot slot) { throw new UnsupportedOperationException(); }
	public void saveSettings(String name, String description, RegionSelectionMethod regionSelectionMethod, RealmsRegion region) { throw new UnsupportedOperationException(); }
	public void openTheWorld(boolean join) { throw new UnsupportedOperationException(); }
	public void closeTheWorld() { throw new UnsupportedOperationException(); }
	public void stateChanged() { throw new UnsupportedOperationException(); }
	public boolean invite(long worldId, String profileName) { throw new UnsupportedOperationException(); }
	public RealmsConfigureWorldScreen getNewScreen() { throw new UnsupportedOperationException(); }
	public RealmsConfigureWorldScreen withServer(RealmsServer server) { throw new UnsupportedOperationException(); }
	public RealmsConfigureWorldScreen() {}
}
