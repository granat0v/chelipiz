package net.minecraft.client.realms.gui.screen.tab;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.tab.GridScreenTab;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.Subscription;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.gui.screen.RealmsConfigureWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Urls;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;

public class RealmsSubscriptionInfoTab extends GridScreenTab implements RealmsUpdatableTab {
	private static Logger LOGGER;
	private static int CONTENT_WIDTH;
	private static int COLUMN_SPACING;
	private static int ROW_SPACING;
	public static Text SUBSCRIPTION_TITLE;
	private static Text SUBSCRIPTION_START_LABEL_TEXT;
	private static Text TIME_LEFT_LABEL_TEXT;
	private static Text DAYS_LEFT_LABEL_TEXT;
	private static Text EXPIRED_TEXT;
	private static Text EXPIRES_IN_LESS_THAN_A_DAY_TEXT;
	private static Text UNKNOWN_TEXT;
	private static Text RECURRING_INFO_TEXT;
	private RealmsConfigureWorldScreen screen;
	private MinecraftClient client;
	private ButtonWidget deleteWorldButton;
	private NarratedMultilineTextWidget subscriptionInfoTextWidget;
	private TextWidget startDateTextWidget;
	private TextWidget timeLeftLabelTextWidget;
	private TextWidget daysLeftTextWidget;
	private RealmsServer serverData;
	private Text daysLeft;
	private Text startDate;
	private Subscription.SubscriptionType type;
	public RealmsSubscriptionInfoTab(RealmsConfigureWorldScreen screen, MinecraftClient client, RealmsServer server) { throw new UnsupportedOperationException(); }
	private void onDeletionConfirmed() { throw new UnsupportedOperationException(); }
	private void getSubscription(long worldId) { throw new UnsupportedOperationException(); }
	private static Text localPresentation(Instant time) { throw new UnsupportedOperationException(); }
	private Text daysLeftPresentation(int daysLeft) { throw new UnsupportedOperationException(); }
	public void update(RealmsServer server) { throw new UnsupportedOperationException(); }
	public Text getNarratedHint() { throw new UnsupportedOperationException(); }
	public RealmsSubscriptionInfoTab() {}
}
