package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public class ThreePartsLayoutWidget implements LayoutWidget {
	public static int HEADER_HEIGHT;
	public static int DEFAULT_HEADER_FOOTER_HEIGHT;
	private static int FOOTER_MARGIN_TOP;
	private SimplePositioningWidget header;
	private SimplePositioningWidget footer;
	private SimplePositioningWidget body;
	private Screen screen;
	private int headerHeight;
	private int footerHeight;
	public ThreePartsLayoutWidget(Screen screen) { throw new UnsupportedOperationException(); }
	public ThreePartsLayoutWidget(Screen screen, int headerFooterHeight) { throw new UnsupportedOperationException(); }
	public ThreePartsLayoutWidget(Screen screen, int headerHeight, int footerHeight) { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getFooterHeight() { throw new UnsupportedOperationException(); }
	public void setFooterHeight(int footerHeight) { throw new UnsupportedOperationException(); }
	public void setHeaderHeight(int headerHeight) { throw new UnsupportedOperationException(); }
	public int getHeaderHeight() { throw new UnsupportedOperationException(); }
	public int getContentHeight() { throw new UnsupportedOperationException(); }
	public void forEachElement(Consumer<Widget> consumer) { throw new UnsupportedOperationException(); }
	public void refreshPositions() { throw new UnsupportedOperationException(); }
	public <T extends Widget>T addHeader(T widget) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T addHeader(T widget, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public void addHeader(Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T addFooter(T widget) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T addFooter(T widget, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T addBody(T widget) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T addBody(T widget, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public ThreePartsLayoutWidget() {}
}
