package net.minecraft.client.util;

import com.mojang.logging.LogUtils;
import com.mojang.text2speech.Narrator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.NarratorMode;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import org.lwjgl.util.tinyfd.TinyFileDialogs;
import org.slf4j.Logger;

public class NarratorManager {
	public static Text EMPTY;
	private static Logger LOGGER;
	private MinecraftClient client;
	private Narrator narrator;
	public NarratorManager(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void narrateChatMessage(Text message) { throw new UnsupportedOperationException(); }
	public void narrate(Text message) { throw new UnsupportedOperationException(); }
	public void narrateSystemMessage(Text message) { throw new UnsupportedOperationException(); }
	private void narrateText(Text message) { throw new UnsupportedOperationException(); }
	public void narrateSystemImmediately(Text text) { throw new UnsupportedOperationException(); }
	public void narrateSystemImmediately(String text) { throw new UnsupportedOperationException(); }
	private void say(String text, boolean interrupt) { throw new UnsupportedOperationException(); }
	private NarratorMode getNarratorMode() { throw new UnsupportedOperationException(); }
	private void debugPrintMessage(String message) { throw new UnsupportedOperationException(); }
	public void onModeChange(NarratorMode mode) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public void checkNarratorLibrary(boolean narratorEnabled) { throw new UnsupportedOperationException(); }
	public static class InactiveNarratorLibraryException extends GlException {
		public InactiveNarratorLibraryException(String message) { throw new UnsupportedOperationException(); }
		public InactiveNarratorLibraryException() {}
	}
	public NarratorManager() {}
}
