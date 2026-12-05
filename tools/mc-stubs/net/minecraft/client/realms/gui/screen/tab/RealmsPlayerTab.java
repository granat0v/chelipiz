package net.minecraft.client.realms.gui.screen.tab;

import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.tab.GridScreenTab;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.dto.Ops;
import net.minecraft.client.realms.dto.PlayerInfo;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.gui.screen.RealmsConfigureWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsConfirmScreen;
import net.minecraft.client.realms.gui.screen.RealmsInviteScreen;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.util.List;
import java.util.UUID;

public class RealmsPlayerTab extends GridScreenTab implements RealmsUpdatableTab {
	static Logger LOGGER;
	public static Text TITLE;
	static Text QUESTION_TEXT;
	private static int SPACING;
	public RealmsConfigureWorldScreen screen;
	public MinecraftClient client;
	public TextRenderer textRenderer;
	public RealmsServer serverData;
	public RealmsPlayerTab.InvitedObjectSelectionList playerList;
	public RealmsPlayerTab(RealmsConfigureWorldScreen screen, MinecraftClient client, RealmsServer serverData) { throw new UnsupportedOperationException(); }
	public int getPlayerListHeight() { throw new UnsupportedOperationException(); }
	public void refreshGrid(ScreenRect tabArea) { throw new UnsupportedOperationException(); }
	public void update(RealmsServer server) { throw new UnsupportedOperationException(); }
	class HeaderEntry extends RealmsPlayerTab.PlayerTabEntry {
		private String invitedPlayerCount;
		private NarratedMultilineTextWidget textWidget;
		public HeaderEntry() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		int calculateHeight(int i) { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
	}
	class InvitedObjectSelectionList extends ElementListWidget<RealmsPlayerTab.PlayerTabEntry> {
		private static int HEADER_HEIGHT;
		public InvitedObjectSelectionList(int width, int height) { throw new UnsupportedOperationException(); }
		void refreshEntries(RealmsServer serverData) { throw new UnsupportedOperationException(); }
		private void addEntries(RealmsServer serverData) { throw new UnsupportedOperationException(); }
		protected void drawMenuListBackground(DrawContext context) { throw new UnsupportedOperationException(); }
		protected void drawHeaderAndFooterSeparators(DrawContext context) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public InvitedObjectSelectionList() {}
	}
	class InvitedObjectSelectionListEntry extends RealmsPlayerTab.PlayerTabEntry {
		protected static int ICON_WIDTH;
		private static Text NORMAL_TOOLTIP_TEXT;
		private static Text OPS_TOOLTIP_TEXT;
		private static Text REMOVE_TOOLTIP_TEXT;
		private static Identifier MAKE_OPERATOR_TEXTURE;
		private static Identifier REMOVE_OPERATOR_TEXTURE;
		private static Identifier REMOVE_PLAYER_TEXTURE;
		private static int ICON_PADDING;
		private static int TEXT_PADDING;
		private PlayerInfo playerInfo;
		private ButtonWidget uninviteButton;
		private ButtonWidget opButton;
		private ButtonWidget deopButton;
		public InvitedObjectSelectionListEntry(PlayerInfo playerInfo) { throw new UnsupportedOperationException(); }
		private void op(int index) { throw new UnsupportedOperationException(); }
		private void deop(int index) { throw new UnsupportedOperationException(); }
		private void uninvite(int index) { throw new UnsupportedOperationException(); }
		private void setOps(Ops ops) { throw new UnsupportedOperationException(); }
		private void refreshOpButtonsVisibility() { throw new UnsupportedOperationException(); }
		private ButtonWidget getOpButton() { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public InvitedObjectSelectionListEntry() {}
	}
	abstract static class PlayerTabEntry extends ElementListWidget.Entry<RealmsPlayerTab.PlayerTabEntry> {
	}
	public RealmsPlayerTab() {}
}
