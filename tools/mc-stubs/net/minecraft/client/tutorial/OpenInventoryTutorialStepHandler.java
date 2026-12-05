package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public class OpenInventoryTutorialStepHandler implements TutorialStepHandler {
	private static int DELAY;
	private static Text TITLE;
	private static Text DESCRIPTION;
	private TutorialManager manager;
	private TutorialToast toast;
	private int ticks;
	public OpenInventoryTutorialStepHandler(TutorialManager manager) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public void onInventoryOpened() { throw new UnsupportedOperationException(); }
	public OpenInventoryTutorialStepHandler() {}
}
