package net.minecraft.client.realms.gui.screen;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.world.WorldListWidget;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.task.WorldCreationTask;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.world.level.storage.LevelSummary;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class RealmsSelectFileToUploadScreen extends RealmsScreen {
	private static Logger LOGGER;
	public static Text TITLE;
	private static Text LOADING_ERROR_TEXT;
	private WorldCreationTask creationTask;
	private RealmsCreateWorldScreen parent;
	private long worldId;
	private int slotId;
	private ThreePartsLayoutWidget layout;
	protected TextFieldWidget searchField;
	private WorldListWidget worldSelectionList;
	private ButtonWidget uploadButton;
	public RealmsSelectFileToUploadScreen(WorldCreationTask creationTask, long worldId, int slotId, RealmsCreateWorldScreen parent) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	private void worldSelected(LevelSummary level) { throw new UnsupportedOperationException(); }
	private void upload(WorldListWidget.WorldEntry worldEntry) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public RealmsSelectFileToUploadScreen() {}
}
