package net.minecraft.client.toast;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class SystemToast implements Toast {
	private static Identifier TEXTURE;
	private static int MIN_WIDTH;
	private static int LINE_HEIGHT;
	private static int PADDING_Y;
	private static long DEFAULT_DISPLAY_DURATION_MS;
	private Type type;
	private Text title;
	private List<OrderedText> lines;
	private long startTime;
	private boolean justUpdated;
	private int width;
	private boolean hidden;
	private Toast.Visibility visibility;
	public SystemToast(Type type, Text title, Text description) { throw new UnsupportedOperationException(); }
	public static SystemToast create(MinecraftClient client, Type type, Text title, Text description) { throw new UnsupportedOperationException(); }
	public SystemToast(Type type, Text title, List<OrderedText> lines, int width) { throw new UnsupportedOperationException(); }
	private static ImmutableList<OrderedText> getTextAsList(Text text) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void hide() { throw new UnsupportedOperationException(); }
	public Toast.Visibility getVisibility() { throw new UnsupportedOperationException(); }
	public void update(ToastManager manager, long time) { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, TextRenderer textRenderer, long startTime) { throw new UnsupportedOperationException(); }
	public void setContent(Text title, Text description) { throw new UnsupportedOperationException(); }
	public Type getType() { throw new UnsupportedOperationException(); }
	public static void add(ToastManager manager, Type type, Text title, Text description) { throw new UnsupportedOperationException(); }
	public static void show(ToastManager manager, Type type, Text title, Text description) { throw new UnsupportedOperationException(); }
	public static void hide(ToastManager manager, Type type) { throw new UnsupportedOperationException(); }
	public static void addWorldAccessFailureToast(MinecraftClient client, String worldName) { throw new UnsupportedOperationException(); }
	public static void addWorldDeleteFailureToast(MinecraftClient client, String worldName) { throw new UnsupportedOperationException(); }
	public static void addPackCopyFailure(MinecraftClient client, String directory) { throw new UnsupportedOperationException(); }
	public static void addFileDropFailure(MinecraftClient client, int count) { throw new UnsupportedOperationException(); }
	public static void addLowDiskSpace(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public static void addChunkLoadFailure(MinecraftClient client, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public static void addChunkSaveFailure(MinecraftClient client, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public static class Type {
		public static Type NARRATOR_TOGGLE;
		public static Type WORLD_BACKUP;
		public static Type PACK_LOAD_FAILURE;
		public static Type WORLD_ACCESS_FAILURE;
		public static Type PACK_COPY_FAILURE;
		public static Type FILE_DROP_FAILURE;
		public static Type PERIODIC_NOTIFICATION;
		public static Type LOW_DISK_SPACE;
		public static Type CHUNK_LOAD_FAILURE;
		public static Type CHUNK_SAVE_FAILURE;
		public static Type UNSECURE_SERVER_WARNING;
		public long displayDuration;
		public Type(long displayDuration) { throw new UnsupportedOperationException(); }
		public Type() { throw new UnsupportedOperationException(); }
	}
	public SystemToast() {}
}
