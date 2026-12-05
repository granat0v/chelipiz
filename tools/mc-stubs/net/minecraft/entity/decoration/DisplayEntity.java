package net.minecraft.entity.decoration;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.PositionInterpolator;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.AffineTransformation;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;

public abstract class DisplayEntity extends Entity {
	static Logger LOGGER;
	public static int NO_GLOW_COLOR_OVERRIDE;
	private static TrackedData<Integer> START_INTERPOLATION;
	private static TrackedData<Integer> INTERPOLATION_DURATION;
	private static TrackedData<Integer> TELEPORT_DURATION;
	private static TrackedData<Vector3fc> TRANSLATION;
	private static TrackedData<Vector3fc> SCALE;
	private static TrackedData<Quaternionfc> LEFT_ROTATION;
	private static TrackedData<Quaternionfc> RIGHT_ROTATION;
	private static TrackedData<Byte> BILLBOARD;
	private static TrackedData<Integer> BRIGHTNESS;
	private static TrackedData<Float> VIEW_RANGE;
	private static TrackedData<Float> SHADOW_RADIUS;
	private static TrackedData<Float> SHADOW_STRENGTH;
	private static TrackedData<Float> WIDTH;
	private static TrackedData<Float> HEIGHT;
	private static TrackedData<Integer> GLOW_COLOR_OVERRIDE;
	private static IntSet RENDERING_DATA_IDS;
	private static int DEFAULT_INTERPOLATION_DURATION;
	private static int DEFAULT_START_INTERPOLATION;
	private static int DEFAULT_TELEPORT_DURATION;
	private static float DEFAULT_SHADOW_RADIUS;
	private static float DEFAULT_SHADOW_STRENGTH;
	private static float DEFAULT_VIEW_RANGE;
	private static float DEFAULT_DISPLAY_WIDTH;
	private static float DEFAULT_DISPLAY_HEIGHT;
	private static int DEFAULT_BRIGHTNESS;
	private static int MAX_TELEPORT_DURATION;
	public static String TELEPORT_DURATION_KEY;
	public static String INTERPOLATION_DURATION_KEY;
	public static String START_INTERPOLATION_KEY;
	public static String TRANSFORMATION_NBT_KEY;
	public static String BILLBOARD_NBT_KEY;
	public static String BRIGHTNESS_NBT_KEY;
	public static String VIEW_RANGE_NBT_KEY;
	public static String SHADOW_RADIUS_NBT_KEY;
	public static String SHADOW_STRENGTH_NBT_KEY;
	public static String WIDTH_NBT_KEY;
	public static String HEIGHT_NBT_KEY;
	public static String GLOW_COLOR_OVERRIDE_NBT_KEY;
	private long interpolationStart;
	private int interpolationDuration;
	private float lerpProgress;
	private Box visibilityBoundingBox;
	private boolean tooSmallToRender;
	protected boolean renderingDataSet;
	private boolean startInterpolationSet;
	private boolean interpolationDurationSet;
	private RenderState renderProperties;
	private PositionInterpolator interpolator;
	public DisplayEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private static AffineTransformation getTransformation(DataTracker dataTracker) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	protected abstract void refreshData(boolean shouldLerp, float lerpProgress);
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public final void setTransformation(AffineTransformation transformation) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public Box getVisibilityBoundingBox() { throw new UnsupportedOperationException(); }
	public boolean shouldRender() { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public boolean canAvoidTraps() { throw new UnsupportedOperationException(); }
	public RenderState getRenderState() { throw new UnsupportedOperationException(); }
	public final void setInterpolationDuration(int interpolationDuration) { throw new UnsupportedOperationException(); }
	public final int getInterpolationDuration() { throw new UnsupportedOperationException(); }
	public final void setStartInterpolation(int startInterpolation) { throw new UnsupportedOperationException(); }
	public final int getStartInterpolation() { throw new UnsupportedOperationException(); }
	public final void setTeleportDuration(int teleportDuration) { throw new UnsupportedOperationException(); }
	public final int getTeleportDuration() { throw new UnsupportedOperationException(); }
	public final void setBillboardMode(BillboardMode billboardMode) { throw new UnsupportedOperationException(); }
	public final BillboardMode getBillboardMode() { throw new UnsupportedOperationException(); }
	public final void setBrightness(Brightness brightness) { throw new UnsupportedOperationException(); }
	public final Brightness getBrightnessUnpacked() { throw new UnsupportedOperationException(); }
	public final int getBrightness() { throw new UnsupportedOperationException(); }
	public final void setViewRange(float viewRange) { throw new UnsupportedOperationException(); }
	public final float getViewRange() { throw new UnsupportedOperationException(); }
	public final void setShadowRadius(float shadowRadius) { throw new UnsupportedOperationException(); }
	public final float getShadowRadius() { throw new UnsupportedOperationException(); }
	public final void setShadowStrength(float shadowStrength) { throw new UnsupportedOperationException(); }
	public final float getShadowStrength() { throw new UnsupportedOperationException(); }
	public final void setDisplayWidth(float width) { throw new UnsupportedOperationException(); }
	public final float getDisplayWidth() { throw new UnsupportedOperationException(); }
	public final void setDisplayHeight(float height) { throw new UnsupportedOperationException(); }
	public final float getDisplayHeight() { throw new UnsupportedOperationException(); }
	public final int getGlowColorOverride() { throw new UnsupportedOperationException(); }
	public final void setGlowColorOverride(int glowColorOverride) { throw new UnsupportedOperationException(); }
	public float getLerpProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public void setPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	private void updateVisibilityBoundingBox() { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public int getTeamColorValue() { throw new UnsupportedOperationException(); }
	private RenderState copyRenderState() { throw new UnsupportedOperationException(); }
	private RenderState getLerpedRenderState(RenderState state, float progress) { throw new UnsupportedOperationException(); }
	public interface AbstractInterpolator<T> {
		static <T>AbstractInterpolator<T> constant(T value) { throw new UnsupportedOperationException(); }
		T interpolate(float delta);
	}
	record AffineTransformationInterpolator(AffineTransformation previous, AffineTransformation current) implements AbstractInterpolator<AffineTransformation> {
		public AffineTransformation interpolate(float delta) { throw new UnsupportedOperationException(); }
	}
	record ArgbLerper(int previous, int current) implements IntLerper {
		public int lerp(float delta) { throw new UnsupportedOperationException(); }
	}
	public enum BillboardMode implements StringIdentifiable {
		FIXED, VERTICAL, HORIZONTAL, CENTER;
		BillboardMode() {}
		public static Codec<BillboardMode> CODEC;
		public static IntFunction<BillboardMode> FROM_INDEX;
		private byte index;
		private String name;
		BillboardMode(byte index, String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		byte getIndex() { throw new UnsupportedOperationException(); }
	}
	public static class BlockDisplayEntity extends DisplayEntity {
		public static String BLOCK_STATE_NBT_KEY;
		private static TrackedData<BlockState> BLOCK_STATE;
		private BlockDisplayEntity.Data data;
		public BlockDisplayEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
		protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
		public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
		public final BlockState getBlockState() { throw new UnsupportedOperationException(); }
		public final void setBlockState(BlockState state) { throw new UnsupportedOperationException(); }
		protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
		protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
		public BlockDisplayEntity.Data getData() { throw new UnsupportedOperationException(); }
		protected void refreshData(boolean shouldLerp, float lerpProgress) { throw new UnsupportedOperationException(); }
		public record Data(BlockState blockState) {
		}
		public BlockDisplayEntity() {}
	}
	public interface FloatLerper {
		static FloatLerper constant(float value) { throw new UnsupportedOperationException(); }
		float lerp(float delta);
	}
	record FloatLerperImpl(float previous, float current) implements FloatLerper {
		public float lerp(float delta) { throw new UnsupportedOperationException(); }
	}
	public interface IntLerper {
		static IntLerper constant(int value) { throw new UnsupportedOperationException(); }
		int lerp(float delta);
	}
	record IntLerperImpl(int previous, int current) implements IntLerper {
		public int lerp(float delta) { throw new UnsupportedOperationException(); }
	}
	public static class ItemDisplayEntity extends DisplayEntity {
		private static String ITEM_NBT_KEY;
		private static String ITEM_DISPLAY_NBT_KEY;
		private static TrackedData<ItemStack> ITEM;
		private static TrackedData<Byte> ITEM_DISPLAY;
		private StackReference stackReference;
		private ItemDisplayEntity.Data data;
		public ItemDisplayEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
		protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
		public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
		public final ItemStack getItemStack() { throw new UnsupportedOperationException(); }
		public final void setItemStack(ItemStack stack) { throw new UnsupportedOperationException(); }
		public final void setItemDisplayContext(ItemDisplayContext context) { throw new UnsupportedOperationException(); }
		public final ItemDisplayContext getItemDisplayContext() { throw new UnsupportedOperationException(); }
		protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
		protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
		public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
		public ItemDisplayEntity.Data getData() { throw new UnsupportedOperationException(); }
		protected void refreshData(boolean shouldLerp, float lerpProgress) { throw new UnsupportedOperationException(); }
		public record Data(ItemStack itemStack, ItemDisplayContext itemTransform) {
		}
		public ItemDisplayEntity() {}
	}
	public record RenderState(AbstractInterpolator<AffineTransformation> transformation, BillboardMode billboardConstraints, int brightnessOverride, FloatLerper shadowRadius, FloatLerper shadowStrength, int glowColorOverride) {
	}
	public static class TextDisplayEntity extends DisplayEntity {
		public static String TEXT_NBT_KEY;
		private static String LINE_WIDTH_NBT_KEY;
		private static String TEXT_OPACITY_NBT_KEY;
		private static String BACKGROUND_NBT_KEY;
		private static String SHADOW_NBT_KEY;
		private static String SEE_THROUGH_NBT_KEY;
		private static String DEFAULT_BACKGROUND_NBT_KEY;
		private static String ALIGNMENT_NBT_KEY;
		public static byte SHADOW_FLAG;
		public static byte SEE_THROUGH_FLAG;
		public static byte DEFAULT_BACKGROUND_FLAG;
		public static byte LEFT_ALIGNMENT_FLAG;
		public static byte RIGHT_ALIGNMENT_FLAG;
		private static byte INITIAL_TEXT_OPACITY;
		public static int INITIAL_BACKGROUND;
		private static int DEFAULT_LINE_WIDTH;
		private static TrackedData<Text> TEXT;
		private static TrackedData<Integer> LINE_WIDTH;
		private static TrackedData<Integer> BACKGROUND;
		private static TrackedData<Byte> TEXT_OPACITY;
		private static TrackedData<Byte> TEXT_DISPLAY_FLAGS;
		private static IntSet TEXT_RENDERING_DATA_IDS;
		private TextLines textLines;
		private Data data;
		public TextDisplayEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
		protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
		public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
		public final Text getText() { throw new UnsupportedOperationException(); }
		public final void setText(Text text) { throw new UnsupportedOperationException(); }
		public final int getLineWidth() { throw new UnsupportedOperationException(); }
		public final void setLineWidth(int lineWidth) { throw new UnsupportedOperationException(); }
		public final byte getTextOpacity() { throw new UnsupportedOperationException(); }
		public final void setTextOpacity(byte textOpacity) { throw new UnsupportedOperationException(); }
		public final int getBackground() { throw new UnsupportedOperationException(); }
		public final void setBackground(int background) { throw new UnsupportedOperationException(); }
		public final byte getDisplayFlags() { throw new UnsupportedOperationException(); }
		public final void setDisplayFlags(byte flags) { throw new UnsupportedOperationException(); }
		private static byte readFlag(byte flags, ReadView view, String nbtKey, byte flag) { throw new UnsupportedOperationException(); }
		protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
		private static void writeFlag(byte flags, WriteView view, String nbtKey, byte flag) { throw new UnsupportedOperationException(); }
		protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
		protected void refreshData(boolean shouldLerp, float lerpProgress) { throw new UnsupportedOperationException(); }
		public Data getData() { throw new UnsupportedOperationException(); }
		private Data copyData() { throw new UnsupportedOperationException(); }
		private Data getLerpedRenderState(Data prevData, float progress) { throw new UnsupportedOperationException(); }
		public TextLines splitLines(LineSplitter splitter) { throw new UnsupportedOperationException(); }
		public static TextAlignment getAlignment(byte flags) { throw new UnsupportedOperationException(); }
		public record Data(Text text, int lineWidth, IntLerper textOpacity, IntLerper backgroundColor, byte flags) {
		}
		public interface LineSplitter {
			TextLines split(Text text, int lineWidth);
		}
		public enum TextAlignment implements StringIdentifiable {
			CENTER, LEFT, RIGHT;
			TextAlignment() {}
			public static Codec<TextAlignment> CODEC;
			private String name;
			TextAlignment(String name) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
		}
		public record TextLine(OrderedText contents, int width) {
		}
		public record TextLines(List<TextLine> lines, int width) {
		}
		public TextDisplayEntity() {}
	}
	public DisplayEntity() {}
}
