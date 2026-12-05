package net.minecraft.client.realms.gui.screen;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.WorldTemplate;
import net.minecraft.client.realms.dto.WorldTemplatePaginatedList;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.task.LongRunningTask;
import net.minecraft.client.realms.task.ResettingWorldTemplateTask;
import net.minecraft.client.realms.task.SwitchSlotTask;
import net.minecraft.client.realms.task.WorldCreationTask;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;

public class RealmsCreateWorldScreen extends RealmsScreen {
	static Logger LOGGER;
	private static Text CREATE_REALM_TITLE;
	private static Text CREATE_REALM_SUBTITLE;
	private static Text CREATE_WORLD_TITLE;
	private static Text CREATE_WORLD_SUBTITLE;
	private static Text NEW_WORLD_BUTTON_TEXT;
	private static Text RESET_WORLD_TITLE;
	private static Text RESET_WORLD_SUBTITLE;
	public static Text CREATING_TEXT;
	private static Text RESETTING_TEXT;
	private static Text TEMPLATE_TEXT;
	private static Text ADVENTURE_TEXT;
	private static Text EXPERIENCE_TEXT;
	private static Text INSPIRATION_TEXT;
	private Screen parent;
	private RealmsServer serverData;
	private Text subtitle;
	private Text taskTitle;
	private static Identifier UPLOAD_TEXTURE;
	private static Identifier ADVENTURE_TEXTURE;
	private static Identifier SURVIVAL_SPAWN_TEXTURE;
	private static Identifier NEW_WORLD_TEXTURE;
	private static Identifier EXPERIENCE_TEXTURE;
	private static Identifier INSPIRATION_TEXTURE;
	public WorldTemplatePaginatedList normalWorldTemplates;
	public WorldTemplatePaginatedList adventureWorldTemplates;
	public WorldTemplatePaginatedList experienceWorldTemplates;
	public WorldTemplatePaginatedList inspirationWorldTemplates;
	public int slot;
	private WorldCreationTask creationTask;
	private Runnable callback;
	private ThreePartsLayoutWidget layout;
	public RealmsCreateWorldScreen(Screen parent, RealmsServer serverData, int slot, Text title, Text subtitle, Text text, Runnable runnable) { throw new UnsupportedOperationException(); }
	public RealmsCreateWorldScreen(Screen parent, RealmsServer serverData, int slot, Text title, Text subtitle, Text text, WorldCreationTask worldCreationTask, Runnable runnable) { throw new UnsupportedOperationException(); }
	public static RealmsCreateWorldScreen newRealm(Screen parent, RealmsServer serverData, WorldCreationTask creationTask, Runnable callback) { throw new UnsupportedOperationException(); }
	public static RealmsCreateWorldScreen newWorld(Screen parent, int slot, RealmsServer serverData, Runnable callback) { throw new UnsupportedOperationException(); }
	public static RealmsCreateWorldScreen resetWorld(Screen parent, RealmsServer serverData, Runnable callback) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void onSelectWorldTemplate(WorldTemplate template) { throw new UnsupportedOperationException(); }
	private void runTasks(LongRunningTask task) { throw new UnsupportedOperationException(); }
	class FrameButton extends ButtonWidget {
		private static Identifier TEXTURE;
		private static int SIZE;
		private static int TEXTURE_MARGIN;
		private static int TEXTURE_SIZE;
		private Identifier image;
		public FrameButton(TextRenderer textRenderer, net.minecraft.text.Text message, Identifier image, ButtonWidget.PressAction onPress) { throw new UnsupportedOperationException(); }
		public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public FrameButton() {}
	}
	public RealmsCreateWorldScreen() {}
}
