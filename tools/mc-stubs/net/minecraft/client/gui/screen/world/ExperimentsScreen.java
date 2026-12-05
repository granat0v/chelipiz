package net.minecraft.client.gui.screen.world;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ExperimentsScreen extends Screen {
	private static Text TITLE;
	private static Text INFO_TEXT;
	private static int EXPERIMENTS_LIST_WIDTH;
	private static int EXPERIMENTS_LIST_HEIGHT;
	private static int OPTION_GRID_WIDTH;
	private static int TOOLTIP_BOX_PADDING;
	private static int ROW_SPACING;
	private ThreePartsLayoutWidget experimentToggleList;
	private Screen parent;
	private ResourcePackManager resourcePackManager;
	private Consumer<ResourcePackManager> applier;
	private Object2BooleanMap<ResourcePackProfile> experiments;
	private ScrollableLayoutWidget experimentsList;
	public ExperimentsScreen(Screen parent, ResourcePackManager resourcePackManager, Consumer<ResourcePackManager> applier) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private static Text getDataPackName(ResourcePackProfile packProfile) { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void applyAndClose() { throw new UnsupportedOperationException(); }
	public ExperimentsScreen() {}
}
