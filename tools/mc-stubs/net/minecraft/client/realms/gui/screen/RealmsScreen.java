package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.IconWidget;
import net.minecraft.client.realms.RealmsLabel;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.stream.Collectors;

public abstract class RealmsScreen extends Screen {
	protected static int STATUS_ICON_SIZE;
	protected static int STATUS_ICON_OFFSET;
	protected static long MAX_FILE_SIZE;
	protected static int DARK_GRAY;
	protected static int GRAY;
	protected static int GREEN;
	protected static int BLUE;
	protected static int PURPLE;
	protected static int PLAYER_HEAD_SIZE;
	protected static int SMALL_ICON_SIZE;
	protected static Identifier REALMS_LOGO_TEXTURE;
	protected static int REALMS_LOGO_WIDGET_WIDTH;
	protected static int REALMS_LOGO_WIDGET_HEIGHT;
	protected static int REALMS_LOGO_TEXTURE_WIDTH;
	protected static int REALMS_LOGO_TEXTURE_HEIGHT;
	private List<RealmsLabel> labels;
	public RealmsScreen(Text text) { throw new UnsupportedOperationException(); }
	protected static int row(int index) { throw new UnsupportedOperationException(); }
	protected RealmsLabel addLabel(RealmsLabel label) { throw new UnsupportedOperationException(); }
	public Text narrateLabels() { throw new UnsupportedOperationException(); }
	protected static IconWidget createRealmsLogoIconWidget() { throw new UnsupportedOperationException(); }
	public RealmsScreen() {}
}
