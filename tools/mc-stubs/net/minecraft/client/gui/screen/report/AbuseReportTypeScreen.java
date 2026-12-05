package net.minecraft.client.gui.screen.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.SocialInteractionsPlayerListEntry;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class AbuseReportTypeScreen extends Screen {
	private static Text TITLE_TEXT;
	private static Text MESSAGE_TEXT;
	private static Text CHAT_TYPE_TEXT;
	private static Text SKIN_TYPE_TEXT;
	private static Text NAME_TYPE_TEXT;
	private Screen parent;
	private AbuseReportContext context;
	private SocialInteractionsPlayerListEntry selectedPlayer;
	private DirectionalLayoutWidget layout;
	public AbuseReportTypeScreen(Screen parent, AbuseReportContext context, SocialInteractionsPlayerListEntry selectedPlayer) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public AbuseReportTypeScreen() {}
}
