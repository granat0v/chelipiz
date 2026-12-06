package net.minecraft.client.gui;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.WoodType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.render.state.*;
import net.minecraft.client.gui.render.state.special.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.HoveredTooltipPositioner;
import net.minecraft.client.gui.tooltip.TooltipBackgroundRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.model.Model;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.block.entity.model.BannerFlagBlockModel;
import net.minecraft.client.render.entity.model.BookModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.item.KeyedItemRenderState;
import net.minecraft.client.resource.metadata.GuiResourceMetadata;
import net.minecraft.client.texture.*;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.Window;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.text.*;
import net.minecraft.util.*;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.ProfilerTiming;
import net.minecraft.world.World;
import org.joml.*;
import java.lang.Math;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class DrawContext {
	private static int BACKGROUND_MARGIN;
	public MinecraftClient client;
	private Matrix3x2fStack matrices;
	public DrawContext.ScissorStack scissorStack;
	private SpriteHolder spriteHolder;
	private SpriteAtlasTexture spriteAtlasTexture;
	public GuiRenderState state;
	private Cursor cursor;
	public int mouseX;
	public int mouseY;
	private Runnable tooltipDrawer;
	public Style hoverStyle;
	public Style clickStyle;
	public DrawContext(MinecraftClient client, Matrix3x2fStack matrices, GuiRenderState state, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public DrawContext(MinecraftClient client, GuiRenderState state, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void setCursor(Cursor cursor) { throw new UnsupportedOperationException(); }
	public void applyCursorTo(Window window) { throw new UnsupportedOperationException(); }
	public int getScaledWindowWidth() { throw new UnsupportedOperationException(); }
	public int getScaledWindowHeight() { throw new UnsupportedOperationException(); }
	public void createNewRootLayer() { throw new UnsupportedOperationException(); }
	public void applyBlur() { throw new UnsupportedOperationException(); }
	public Matrix3x2fStack getMatrices() { throw new UnsupportedOperationException(); }
	public void drawHorizontalLine(int x1, int x2, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawVerticalLine(int x, int y1, int y2, int color) { throw new UnsupportedOperationException(); }
	public void enableScissor(int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public void disableScissor() { throw new UnsupportedOperationException(); }
	public boolean scissorContains(int x, int y) { throw new UnsupportedOperationException(); }
	public void fill(int x1, int y1, int x2, int y2, int color) { throw new UnsupportedOperationException(); }
	public void fill(RenderPipeline pipeline, int x1, int y1, int x2, int y2, int color) { throw new UnsupportedOperationException(); }
	public void fillGradient(int startX, int startY, int endX, int endY, int colorStart, int colorEnd) { throw new UnsupportedOperationException(); }
	public void fill(RenderPipeline pipeline, TextureSetup textureSetup, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	private void fill(RenderPipeline pipeline, TextureSetup textureSetup, int x1, int y1, int x2, int y2, int color, Integer color2) { throw new UnsupportedOperationException(); }
	public void drawSelection(int x1, int y1, int x2, int y2, boolean invert) { throw new UnsupportedOperationException(); }
	public void drawCenteredTextWithShadow(TextRenderer textRenderer, String text, int centerX, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawCenteredTextWithShadow(TextRenderer textRenderer, Text text, int centerX, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawCenteredTextWithShadow(TextRenderer textRenderer, OrderedText text, int centerX, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawTextWithShadow(TextRenderer textRenderer, String text, int x, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawText(TextRenderer textRenderer, String text, int x, int y, int color, boolean shadow) { throw new UnsupportedOperationException(); }
	public void drawTextWithShadow(TextRenderer textRenderer, OrderedText text, int x, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawText(TextRenderer textRenderer, OrderedText text, int x, int y, int color, boolean shadow) { throw new UnsupportedOperationException(); }
	public void drawTextWithShadow(TextRenderer textRenderer, Text text, int x, int y, int color) { throw new UnsupportedOperationException(); }
	public void drawText(TextRenderer textRenderer, Text text, int x, int y, int color, boolean shadow) { throw new UnsupportedOperationException(); }
	public void drawWrappedTextWithShadow(TextRenderer textRenderer, StringVisitable text, int x, int y, int width, int color) { throw new UnsupportedOperationException(); }
	public void drawWrappedText(TextRenderer textRenderer, StringVisitable text, int x, int y, int width, int color, boolean shadow) { throw new UnsupportedOperationException(); }
	public void drawTextWithBackground(TextRenderer textRenderer, Text text, int x, int y, int width, int color) { throw new UnsupportedOperationException(); }
	public void drawStrokedRectangle(int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, float alpha) { throw new UnsupportedOperationException(); }
	private static Scaling getScaling(Sprite sprite) { throw new UnsupportedOperationException(); }
	public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int textureWidth, int textureHeight, int u, int v, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int textureWidth, int textureHeight, int u, int v, int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	public void drawSpriteStretched(RenderPipeline pipeline, Sprite sprite, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public void drawSpriteStretched(RenderPipeline pipeline, Sprite sprite, int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	private void drawSpriteRegion(RenderPipeline pipeline, Sprite sprite, int textureWidth, int textureHeight, int u, int v, int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	private void drawSpriteNineSliced(RenderPipeline pipeline, Sprite sprite, Scaling.NineSlice nineSlice, int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	private void drawInnerSprite(RenderPipeline pipeline, Scaling.NineSlice nineSlice, Sprite sprite, int x, int y, int width, int height, int u, int v, int tileWidth, int tileHeight, int textureWidth, int textureHeight, int color) { throw new UnsupportedOperationException(); }
	private void drawSpriteTiled(RenderPipeline pipeline, Sprite sprite, int x, int y, int width, int height, int u, int v, int tileWidth, int tileHeight, int textureWidth, int textureHeight, int color) { throw new UnsupportedOperationException(); }
	public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight, int color) { throw new UnsupportedOperationException(); }
	public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
	public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int regionWidth, int regionHeight, int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
	public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int regionWidth, int regionHeight, int textureWidth, int textureHeight, int color) { throw new UnsupportedOperationException(); }
	public void drawTexturedQuad(Identifier sprite, int x1, int y1, int x2, int y2, float u1, float u2, float v1, float v2) { throw new UnsupportedOperationException(); }
	private void drawTexturedQuad(RenderPipeline pipeline, Identifier sprite, int x1, int x2, int y1, int y2, float u1, float u2, float v1, float v2, int color) { throw new UnsupportedOperationException(); }
	private void drawTexturedQuad(RenderPipeline pipeline, GpuTextureView texture, GpuSampler sampler, int x1, int y1, int x2, int y2, float u1, float v1, float u2, float v2, int color) { throw new UnsupportedOperationException(); }
	private void drawTiledTexturedQuad(RenderPipeline pipeline, GpuTextureView texture, GpuSampler sampler, int tileWidth, int tileHeight, int x0, int y0, int x1, int y1, float u0, float v0, float u1, float v1, int color) { throw new UnsupportedOperationException(); }
	public void drawItem(ItemStack item, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawItem(ItemStack stack, int x, int y, int seed) { throw new UnsupportedOperationException(); }
	public void drawItemWithoutEntity(ItemStack stack, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawItemWithoutEntity(ItemStack stack, int x, int y, int seed) { throw new UnsupportedOperationException(); }
	public void drawItem(LivingEntity entity, ItemStack stack, int x, int y, int seed) { throw new UnsupportedOperationException(); }
	private void drawItem(LivingEntity entity, World world, ItemStack stack, int x, int y, int seed) { throw new UnsupportedOperationException(); }
	public void drawStackOverlay(TextRenderer textRenderer, ItemStack stack, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawStackOverlay(TextRenderer textRenderer, ItemStack stack, int x, int y, String stackCountText) { throw new UnsupportedOperationException(); }
	public void drawTooltip(Text text, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawTooltip(List<OrderedText> text, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawItemTooltip(TextRenderer textRenderer, ItemStack stack, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, List<Text> text, Optional<TooltipData> data, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, List<Text> text, Optional<TooltipData> data, int x, int y, Identifier texture) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, Text text, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, Text text, int x, int y, Identifier texture) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, List<Text> text, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, List<Text> text, int x, int y, Identifier texture) { throw new UnsupportedOperationException(); }
	public void drawOrderedTooltip(TextRenderer textRenderer, List<? extends OrderedText> text, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawOrderedTooltip(TextRenderer textRenderer, List<? extends OrderedText> text, int x, int y, Identifier texture) { throw new UnsupportedOperationException(); }
	public void drawTooltip(TextRenderer textRenderer, List<OrderedText> text, TooltipPositioner positioner, int x, int y, boolean focused) { throw new UnsupportedOperationException(); }
	private void drawTooltip(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, Identifier texture, boolean focused) { throw new UnsupportedOperationException(); }
	public void drawTooltipImmediately(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, Identifier texture) { throw new UnsupportedOperationException(); }
	public void drawDeferredElements() { throw new UnsupportedOperationException(); }
	private static int ITEM_BAR_X_OFFSET;
	private static int ITEM_BAR_Y_OFFSET;
	private static int ITEM_BAR_WIDTH;
	private static int ITEM_BAR_HEIGHT;
	private static int ITEM_BAR_COLOR_BLACK;
	private static int ITEM_SIZE;
	private static int STACK_COUNT_X_OFFSET;
	private static int STACK_COUNT_Y_OFFSET;
	private void drawItemBar(ItemStack stack, int x, int y) { throw new UnsupportedOperationException(); }
	private void drawStackCount(TextRenderer textRenderer, ItemStack stack, int x, int y, String stackCountText) { throw new UnsupportedOperationException(); }
	private void drawCooldownProgress(ItemStack stack, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawHoverEvent(TextRenderer textRenderer, Style style, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void drawMap(MapRenderState mapState) { throw new UnsupportedOperationException(); }
	public void addEntity(EntityRenderState entityState, float scale, Vector3f translation, Quaternionf rotation, Quaternionf overrideCameraAngle, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public void addPlayerSkin(PlayerEntityModel playerModel, Identifier texture, float scale, float xRotation, float yRotation, float yPivot, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public void addBookModel(BookModel bookModel, Identifier texture, float scale, float open, float flip, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public void addBannerResult(BannerFlagBlockModel bannerModel, DyeColor baseColor, BannerPatternsComponent resultBannerPatterns, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public void addSign(Model.SinglePartModel model, float scale, WoodType woodType, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public void addProfilerChart(List<ProfilerTiming> chartData, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public Sprite getSprite(SpriteIdentifier id) { throw new UnsupportedOperationException(); }
	public DrawnTextConsumer getHoverListener(ClickableWidget widget, DrawContext.HoverType hoverType) { throw new UnsupportedOperationException(); }
	public DrawnTextConsumer getTextConsumer() { throw new UnsupportedOperationException(); }
	public DrawnTextConsumer getTextConsumer(DrawContext.HoverType hoverType) { throw new UnsupportedOperationException(); }
	public DrawnTextConsumer getTextConsumer(DrawContext.HoverType hoverType, Consumer<Style> styleCallback) { throw new UnsupportedOperationException(); }
	private DrawnTextConsumer.Transformation getTransformationForCurrentState(float opacity) { throw new UnsupportedOperationException(); }
	public enum HoverType {
		NONE, TOOLTIP_ONLY, TOOLTIP_AND_CURSOR;
		HoverType() {}
		public boolean tooltip;
		public boolean cursor;
		HoverType(boolean tooltip, boolean cursor) { throw new UnsupportedOperationException(); }
		public static HoverType fromTooltip(boolean tooltip) { throw new UnsupportedOperationException(); }
	}
	public static class ScissorStack {
		private Deque<ScreenRect> stack;
		public ScissorStack() { throw new UnsupportedOperationException(); }
		public ScreenRect push(ScreenRect rect) { throw new UnsupportedOperationException(); }
		public ScreenRect pop() { throw new UnsupportedOperationException(); }
		public ScreenRect peekLast() { throw new UnsupportedOperationException(); }
		public boolean contains(int x, int y) { throw new UnsupportedOperationException(); }
	}
	class TextConsumerImpl implements DrawnTextConsumer, Consumer<Style> {
		private DrawnTextConsumer.Transformation transformation;
		private HoverType hoverType;
		private Consumer<Style> styleCallback;
		public TextConsumerImpl(DrawnTextConsumer.Transformation transformation, HoverType hoverType, Consumer<Style> styleCallback) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.Transformation getTransformation() { throw new UnsupportedOperationException(); }
		public void setTransformation(DrawnTextConsumer.Transformation transformation) { throw new UnsupportedOperationException(); }
		public void accept(Style style) { throw new UnsupportedOperationException(); }
		public void text(Alignment alignment, int x, int y, DrawnTextConsumer.Transformation transformation, OrderedText text) { throw new UnsupportedOperationException(); }
		public void marqueedText(Text text, int x, int left, int right, int top, int bottom, DrawnTextConsumer.Transformation transformation) { throw new UnsupportedOperationException(); }
		public TextConsumerImpl() {}
	}
	public DrawContext() {}
    public int drawText(net.minecraft.client.font.TextRenderer textRenderer, String text,
            int x, int y, int color, boolean shadow) { return 0; }
}
