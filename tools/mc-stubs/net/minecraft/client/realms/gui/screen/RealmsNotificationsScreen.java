package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.realms.RealmsAvailability;
import net.minecraft.client.realms.RealmsPeriodicCheckers;
import net.minecraft.client.realms.dto.RealmsNotification;
import net.minecraft.client.realms.util.PeriodicRunnerFactory;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class RealmsNotificationsScreen extends RealmsScreen {
	private static Identifier UNSEEN_NOTIFICATION_ICON_TEXTURE;
	private static Identifier NEWS_ICON_TEXTURE;
	private static Identifier INVITE_ICON_TEXTURE;
	private static Identifier TRIAL_AVAILABLE_ICON_TEXTURE;
	private CompletableFuture<Boolean> validClient;
	private PeriodicRunnerFactory.RunnersManager periodicRunnersManager;
	private RealmsNotificationsScreen.NotificationRunnersFactory currentRunnersFactory;
	private int pendingInvitesCount;
	private static boolean trialAvailable;
	private static boolean hasUnreadNews;
	private static boolean hasUnseenNotification;
	private RealmsNotificationsScreen.NotificationRunnersFactory newsAndNotifications;
	private RealmsNotificationsScreen.NotificationRunnersFactory notificationsOnly;
	public RealmsNotificationsScreen() { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void onDisplayed() { throw new UnsupportedOperationException(); }
	private RealmsNotificationsScreen.NotificationRunnersFactory getRunnersFactory() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean shouldShowRealmsNews() { throw new UnsupportedOperationException(); }
	private boolean isTitleScreen() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void drawIcons(DrawContext context) { throw new UnsupportedOperationException(); }
	void addRunners(RealmsPeriodicCheckers checkers, PeriodicRunnerFactory.RunnersManager manager) { throw new UnsupportedOperationException(); }
	void addNotificationRunner(RealmsPeriodicCheckers checkers, PeriodicRunnerFactory.RunnersManager manager) { throw new UnsupportedOperationException(); }
	interface NotificationRunnersFactory {
		PeriodicRunnerFactory.RunnersManager createPeriodicRunnersManager(RealmsPeriodicCheckers checkers);
		boolean isNews();
	}
}
