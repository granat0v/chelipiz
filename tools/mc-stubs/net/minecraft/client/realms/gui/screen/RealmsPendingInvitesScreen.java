package net.minecraft.client.realms.gui.screen;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.RealmsPeriodicCheckers;
import net.minecraft.client.realms.dto.PendingInvite;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RealmsPendingInvitesScreen extends RealmsScreen {
	static Logger LOGGER;
	private static Text NO_PENDING_TEXT;
	private Screen parent;
	private CompletableFuture<List<PendingInvite>> pendingInvites;
	public ThreePartsLayoutWidget layout;
	public RealmsPendingInvitesScreen.PendingInvitationSelectionList pendingInvitationSelectionList;
	public RealmsPendingInvitesScreen(Screen parent, Text title) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	class PendingInvitationSelectionList extends ElementListWidget<RealmsPendingInvitesScreen.PendingInvitationSelectionListEntry> {
		public static int ENTRY_HEIGHT;
		public PendingInvitationSelectionList(MinecraftClient client) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public void remove(RealmsPendingInvitesScreen.PendingInvitationSelectionListEntry invitation) { throw new UnsupportedOperationException(); }
		public PendingInvitationSelectionList() {}
	}
	class PendingInvitationSelectionListEntry extends ElementListWidget.Entry<RealmsPendingInvitesScreen.PendingInvitationSelectionListEntry> {
		private static Text ACCEPT_TEXT;
		private static Text REJECT_TEXT;
		private static ButtonTextures ACCEPT_TEXTURE;
		private static ButtonTextures REJECT_TEXTURE;
		private static int BUTTON_SIZE;
		private static int BUTTON_OFFSET;
		private static int ENTRY_PADDING;
		private PendingInvite pendingInvite;
		private List<ClickableWidget> buttons;
		private TextIconButtonWidget acceptButton;
		private TextIconButtonWidget rejectButton;
		private TextWidget worldNameText;
		private TextWidget worldOwnerNameText;
		private TextWidget dateText;
		public PendingInvitationSelectionListEntry(PendingInvite pendingInvite) { throw new UnsupportedOperationException(); }
		private ButtonWidget.NarrationSupplier getNarration(PendingInvite invite) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		private void handle(boolean accepted) { throw new UnsupportedOperationException(); }
		public PendingInvitationSelectionListEntry() {}
	}
	public RealmsPendingInvitesScreen() {}
}
