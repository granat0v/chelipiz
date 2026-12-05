package net.minecraft.client.gui.screen.multiplayer;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.report.AbuseReportTypeScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ElementListWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Supplier;

public class SocialInteractionsPlayerListEntry extends ElementListWidget.Entry<SocialInteractionsPlayerListEntry> {
	private static Identifier DRAFT_REPORT_ICON_TEXTURE;
	private static Duration TOOLTIP_DELAY;
	private static ButtonTextures REPORT_BUTTON_TEXTURES;
	private static ButtonTextures MUTE_BUTTON_TEXTURES;
	private static ButtonTextures UNMUTE_BUTTON_TEXTURES;
	private static Text HIDDEN_TEXT;
	private static Text BLOCKED_TEXT;
	private static Text OFFLINE_TEXT;
	private static Text HIDDEN_OFFLINE_TEXT;
	private static Text BLOCKED_OFFLINE_TEXT;
	private static Text REPORT_DISABLED_TEXT;
	private static Text HIDE_TEXT;
	private static Text SHOW_TEXT;
	private static Text REPORT_TEXT;
	private static int ENTRY_HEIGHT;
	private static int ICON_PADDING;
	private static int BUTTON_SIZE;
	private static int DOUBLE_LINE_HEIGHT;
	public static int BLACK_COLOR;
	public static int GRAY_COLOR;
	public static int DARK_GRAY_COLOR;
	public static int WHITE_COLOR;
	public static int LIGHT_GRAY_COLOR;
	private MinecraftClient client;
	private List<ClickableWidget> buttons;
	private UUID uuid;
	private String name;
	private Supplier<SkinTextures> skinSupplier;
	private boolean offline;
	private boolean sentMessage;
	private boolean canSendReports;
	private boolean hasDraftReport;
	private boolean reportable;
	private ButtonWidget hideButton;
	private ButtonWidget showButton;
	private ButtonWidget reportButton;
	private float timeCounter;
	public SocialInteractionsPlayerListEntry(MinecraftClient client, SocialInteractionsScreen parent, UUID uuid, String name, Supplier<SkinTextures> skinTexture, boolean reportable) { throw new UnsupportedOperationException(); }
	public void updateHasDraftReport(AbuseReportContext context) { throw new UnsupportedOperationException(); }
	private Tooltip getReportButtonTooltip() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
	public List<? extends Element> children() { throw new UnsupportedOperationException(); }
	public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	public Supplier<SkinTextures> getSkinSupplier() { throw new UnsupportedOperationException(); }
	public void setOffline(boolean offline) { throw new UnsupportedOperationException(); }
	public boolean isOffline() { throw new UnsupportedOperationException(); }
	public void setSentMessage(boolean sentMessage) { throw new UnsupportedOperationException(); }
	public boolean hasSentMessage() { throw new UnsupportedOperationException(); }
	public boolean isReportable() { throw new UnsupportedOperationException(); }
	private void onButtonClick(boolean showButtonVisible, Text chatMessage) { throw new UnsupportedOperationException(); }
	private void setShowButtonVisible(boolean showButtonVisible) { throw new UnsupportedOperationException(); }
	MutableText getNarrationMessage(MutableText text) { throw new UnsupportedOperationException(); }
	private Text getStatusText() { throw new UnsupportedOperationException(); }
	public SocialInteractionsPlayerListEntry() {}
}
