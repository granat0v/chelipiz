package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.item.tooltip.TooltipData;
import java.util.List;

public class ProfilesTooltipComponent implements TooltipComponent {
	private static int PROFILE_ICON_SIZE;
	private static int PROFILE_ROW_HEIGHT;
	private static int ICON_LEFT_PADDING;
	private static int ROWS_TOP_PADDING;
	private static int TEXT_LEFT_PADDING;
	private static int TEXT_TOP_PADDING;
	private static int WIDTH_EXTRA_PADDING;
	private static int TEXT_COLOR;
	private List<PlayerSkinCache.Entry> profiles;
	public ProfilesTooltipComponent(ProfilesData data) { throw new UnsupportedOperationException(); }
	public int getHeight(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public int getWidth(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void drawItems(TextRenderer textRenderer, int x, int y, int width, int height, DrawContext context) { throw new UnsupportedOperationException(); }
	public record ProfilesData(List<PlayerSkinCache.Entry> profiles) implements TooltipData {
	}
	public ProfilesTooltipComponent() {}
}
