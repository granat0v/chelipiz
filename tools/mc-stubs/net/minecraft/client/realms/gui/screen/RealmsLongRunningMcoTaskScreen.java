package net.minecraft.client.realms.gui.screen;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.realms.RepeatedNarrator;
import net.minecraft.client.realms.exception.RealmsDefaultUncaughtExceptionHandler;
import net.minecraft.client.realms.task.LongRunningTask;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Duration;
import java.util.List;

public class RealmsLongRunningMcoTaskScreen extends RealmsScreen {
	private static Logger LOGGER;
	private static RepeatedNarrator NARRATOR;
	private List<LongRunningTask> tasks;
	private Screen parent;
	protected DirectionalLayoutWidget layout;
	private Text title;
	private LoadingWidget loading;
	public RealmsLongRunningMcoTaskScreen(Screen parent, LongRunningTask... tasks) { throw new UnsupportedOperationException(); }
	public boolean canInterruptOtherScreen() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void onCancel() { throw new UnsupportedOperationException(); }
	public void setTitle(Text title) { throw new UnsupportedOperationException(); }
	public RealmsLongRunningMcoTaskScreen() {}
}
