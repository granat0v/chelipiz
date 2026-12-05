package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.VillagerData;

public class MerchantScreen extends HandledScreen<MerchantScreenHandler> {
	private static Identifier OUT_OF_STOCK_TEXTURE;
	private static Identifier EXPERIENCE_BAR_BACKGROUND_TEXTURE;
	private static Identifier EXPERIENCE_BAR_CURRENT_TEXTURE;
	private static Identifier EXPERIENCE_BAR_RESULT_TEXTURE;
	private static Identifier SCROLLER_TEXTURE;
	private static Identifier SCROLLER_DISABLED_TEXTURE;
	private static Identifier TRADE_ARROW_OUT_OF_STOCK_TEXTURE;
	private static Identifier TRADE_ARROW_TEXTURE;
	private static Identifier DISCOUNT_STRIKETHROUGH_TEXTURE;
	private static Identifier TEXTURE;
	private static int TEXTURE_WIDTH;
	private static int TEXTURE_HEIGHT;
	private static int MAX_TRADE_USES;
	private static int EXPERIENCE_BAR_X_OFFSET;
	private static int EXPERIENCE_BAR_WIDTH;
	private static int EXPERIENCE_BAR_HEIGHT;
	private static int TRADE_LIST_AREA_Y_OFFSET;
	private static int FIRST_BUY_ITEM_X_OFFSET;
	private static int SECOND_BUY_ITEM_X_OFFSET;
	private static int SOLD_ITEM_X_OFFSET;
	private static int MAX_VISIBLE_TRADES;
	private static int TRADE_OFFER_BUTTON_HEIGHT;
	private static int TRADE_OFFER_BUTTON_WIDTH;
	private static int SCROLLBAR_HEIGHT;
	private static int SCROLLBAR_WIDTH;
	private static int SCROLLBAR_AREA_HEIGHT;
	private static int SCROLLBAR_OFFSET_Y;
	private static int SCROLLBAR_OFFSET_X;
	private static int SCROLLBAR_MAX_POSITION;
	private static float SCROLLBAR_DRAG_HALF_HANDLE;
	private static float SCROLLBAR_DRAG_FULL_HANDLE;
	private static int TEXT_COLOR_TITLE;
	private static int BACKGROUND_WIDTH;
	private static int PLAYER_INVENTORY_TITLE_X;
	private static int OUT_OF_STOCK_WIDTH;
	private static int OUT_OF_STOCK_HEIGHT;
	private static int ARROW_WIDTH;
	private static int ARROW_HEIGHT;
	private static int ARROW_Y_OFFSET;
	private static int DISCOUNT_STRIKETHROUGH_WIDTH;
	private static int DISCOUNT_STRIKETHROUGH_HEIGHT;
	private static int DISCOUNT_STRIKETHROUGH_X_OFFSET;
	private static int DISCOUNT_STRIKETHROUGH_Y_OFFSET;
	private static int DISCOUNT_ITEM_X_OFFSET;
	private static Text TRADES_TEXT;
	private static Text DEPRECATED_TEXT;
	private int selectedIndex;
	private MerchantScreen.WidgetButtonPage[] offers;
	public int indexStartOffset;
	private boolean scrolling;
	public MerchantScreen(MerchantScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	private void syncRecipeIndex() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void drawForeground(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawLevelInfo(DrawContext context, int x, int y, TradeOffer tradeOffer) { throw new UnsupportedOperationException(); }
	private void renderScrollbar(DrawContext context, int x, int y, int mouseX, int mouseY, TradeOfferList tradeOffers) { throw new UnsupportedOperationException(); }
	public void renderMain(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void renderArrow(DrawContext context, TradeOffer tradeOffer, int x, int y) { throw new UnsupportedOperationException(); }
	private void renderFirstBuyItem(DrawContext context, ItemStack adjustedFirstBuyItem, ItemStack originalFirstBuyItem, int x, int y) { throw new UnsupportedOperationException(); }
	private boolean canScroll(int listSize) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	class WidgetButtonPage extends ButtonWidget.Text {
		public int index;
		public WidgetButtonPage(int x, int y, int index, ButtonWidget.PressAction onPress) { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public void renderTooltip(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
		public WidgetButtonPage() {}
	}
	public MerchantScreen() {}
}
