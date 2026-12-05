package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RealmsSlot;
import net.minecraft.client.realms.dto.WorldDownload;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.gui.RealmsWorldSlotButton;
import net.minecraft.client.realms.task.OpenServerTask;
import net.minecraft.client.realms.task.SwitchSlotTask;
import net.minecraft.client.realms.util.RealmsTextureManager;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RealmsBrokenWorldScreen extends RealmsScreen {
	private static Identifier SLOT_FRAME_TEXTURE;
	private static Logger LOGGER;
	private static int BUTTON_WIDTH;
	private Screen parent;
	private RealmsServer serverData;
	private long serverId;
	private Text[] message;
	private int left_x;
	private List<Integer> slotsThatHasBeenDownloaded;
	private int animTick;
	public RealmsBrokenWorldScreen(Screen parent, long serverId, boolean minigame) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	private void addButtons() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private int getFramePositionX(int i) { throw new UnsupportedOperationException(); }
	public Screen createErrorScreen(RealmsServiceException error) { throw new UnsupportedOperationException(); }
	private void fetchServerData(long worldId) { throw new UnsupportedOperationException(); }
	public void play() { throw new UnsupportedOperationException(); }
	private void downloadWorld(int slotId) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private boolean isMinigame() { throw new UnsupportedOperationException(); }
	private void drawSlotFrame(DrawContext context, int x, int y, int mouseX, int mouseY, boolean activeSlot, String slotName, int slotId, long templateId, String templateImage, boolean empty) { throw new UnsupportedOperationException(); }
	public RealmsBrokenWorldScreen() {}
}
