package net.minecraft.client.gui.screen.world;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.path.PathUtil;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.storage.LevelSummary;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.function.Consumer;

public class SelectWorldScreen extends Screen {
	private static Logger LOGGER;
	public static GeneratorOptions DEBUG_GENERATOR_OPTIONS;
	protected Screen parent;
	private ThreePartsLayoutWidget layout;
	private ButtonWidget deleteButton;
	private ButtonWidget selectButton;
	private ButtonWidget editButton;
	private ButtonWidget recreateButton;
	protected TextFieldWidget searchBox;
	private WorldListWidget levelList;
	public SelectWorldScreen(Screen parent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private void addButtons(Consumer<WorldListWidget.WorldEntry> playAction, WorldListWidget levelList) { throw new UnsupportedOperationException(); }
	private ButtonWidget createDebugRecreateButton() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void worldSelected(LevelSummary levelSummary) { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public SelectWorldScreen() {}
}
