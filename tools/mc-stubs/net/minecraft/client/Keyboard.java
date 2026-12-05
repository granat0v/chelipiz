package net.minecraft.client;

import com.google.common.base.MoreObjects;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.navigation.GuiNavigationType;
import net.minecraft.client.gui.screen.DebugOptionsScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.GameModeSwitcherScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.KeybindsScreen;
import net.minecraft.client.gui.screen.option.VideoOptionsScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.NarratorMode;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.util.*;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.argument.BlockArgumentParser;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.network.packet.c2s.play.ChangeGameModeC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.command.GameModeCommand;
import net.minecraft.server.command.VersionCommand;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.util.FeatureDebugLogger;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.file.Path;
import java.util.Locale;

public class Keyboard {
	private static Logger LOGGER;
	public static int DEBUG_CRASH_TIME;
	private static int GLFW_FORMAT_UNAVAILABLE;
	private static long CRASH_LOG_INTERVAL_MS;
	private static long KEYBIND_UPDATE_DELAY_MS;
	private MinecraftClient client;
	private Clipboard clipboard;
	private long debugCrashStartTime;
	private long debugCrashLastLogTime;
	private long debugCrashElapsedTime;
	private boolean switchF3State;
	public Keyboard(MinecraftClient client) { throw new UnsupportedOperationException(); }
	private boolean processDebugKeys(KeyInput input) { throw new UnsupportedOperationException(); }
	private void debugLog(String message, boolean value) { throw new UnsupportedOperationException(); }
	private void sendMessage(Text message) { throw new UnsupportedOperationException(); }
	private static Text getDebugMessage(Formatting formatting, Text message) { throw new UnsupportedOperationException(); }
	private void debugError(Text message) { throw new UnsupportedOperationException(); }
	private void debugLog(Text text) { throw new UnsupportedOperationException(); }
	private void debugLog(String key, Object... args) { throw new UnsupportedOperationException(); }
	private void debugLog(String message) { throw new UnsupportedOperationException(); }
	private boolean processF3(KeyInput key) { throw new UnsupportedOperationException(); }
	private void copyLookAt(boolean hasQueryPermission, boolean queryServer) { throw new UnsupportedOperationException(); }
	private void copyBlock(BlockState state, BlockPos pos, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private void copyEntity(Identifier id, Vec3d pos, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private void onKey(long window, int action, KeyInput input) { throw new UnsupportedOperationException(); }
	private void onChar(long window, CharInput input) { throw new UnsupportedOperationException(); }
	public void setup(Window window) { throw new UnsupportedOperationException(); }
	public String getClipboard() { throw new UnsupportedOperationException(); }
	public void setClipboard(String text) { throw new UnsupportedOperationException(); }
	public void pollDebugCrash() { throw new UnsupportedOperationException(); }
	public Keyboard() {}
}
