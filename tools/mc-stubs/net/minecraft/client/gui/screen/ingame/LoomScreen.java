package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.model.BannerFlagBlockModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.Sprite;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BannerItem;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.LoomScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class LoomScreen extends HandledScreen<LoomScreenHandler> {
	private static Identifier BANNER_SLOT_TEXTURE;
	private static Identifier DYE_SLOT_TEXTURE;
	private static Identifier PATTERN_SLOT_TEXTURE;
	private static Identifier SCROLLER_TEXTURE;
	private static Identifier SCROLLER_DISABLED_TEXTURE;
	private static Identifier PATTERN_SELECTED_TEXTURE;
	private static Identifier PATTERN_HIGHLIGHTED_TEXTURE;
	private static Identifier PATTERN_TEXTURE;
	private static Identifier ERROR_TEXTURE;
	private static Identifier TEXTURE;
	private static int PATTERN_LIST_COLUMNS;
	private static int PATTERN_LIST_ROWS;
	private static int SCROLLBAR_WIDTH;
	private static int SCROLLBAR_HEIGHT;
	private static int PATTERN_ENTRY_SIZE;
	private static int SCROLLBAR_AREA_HEIGHT;
	private static int PATTERN_LIST_OFFSET_X;
	private static int PATTERN_LIST_OFFSET_Y;
	private static float PATTERN_LIST_WIDTH;
	private static float PATTERN_LIST_HEIGHT;
	private static int MAX_BANNER_PATTERNS;
	private BannerFlagBlockModel bannerField;
	private BannerPatternsComponent bannerPatterns;
	private ItemStack banner;
	private ItemStack dye;
	private ItemStack pattern;
	private boolean canApplyDyePattern;
	private boolean hasTooManyPatterns;
	private float scrollPosition;
	private boolean scrollbarClicked;
	private int visibleTopRow;
	public LoomScreen(LoomScreenHandler screenHandler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private int getRows() { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawBanner(DrawContext context, int drawX, int drawY, Sprite sprite) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	protected boolean isClickOutsideBounds(double mouseX, double mouseY, int left, int top) { throw new UnsupportedOperationException(); }
	private int getMaxScroll() { throw new UnsupportedOperationException(); }
	private void onInventoryChanged() { throw new UnsupportedOperationException(); }
	public LoomScreen() {}
}
