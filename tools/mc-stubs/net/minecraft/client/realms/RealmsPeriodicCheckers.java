package net.minecraft.client.realms;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.dto.*;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.realms.util.PeriodicRunnerFactory;
import net.minecraft.client.realms.util.RealmsPersistence;
import net.minecraft.client.util.Backoff;
import net.minecraft.util.Util;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class RealmsPeriodicCheckers {
	public PeriodicRunnerFactory runnerFactory;
	private List<PeriodicRunnerFactory.PeriodicRunner<?>> checkers;
	public PeriodicRunnerFactory.PeriodicRunner<List<RealmsNotification>> notifications;
	public PeriodicRunnerFactory.PeriodicRunner<RealmsPeriodicCheckers.AvailableServers> serverList;
	public PeriodicRunnerFactory.PeriodicRunner<Integer> pendingInvitesCount;
	public PeriodicRunnerFactory.PeriodicRunner<Boolean> trialAvailability;
	public PeriodicRunnerFactory.PeriodicRunner<RealmsNews> news;
	public PeriodicRunnerFactory.PeriodicRunner<RealmsServerPlayerList> onlinePlayers;
	public RealmsNewsUpdater newsUpdater;
	public RealmsPeriodicCheckers(RealmsClient client) { throw new UnsupportedOperationException(); }
	public List<PeriodicRunnerFactory.PeriodicRunner<?>> getCheckers() { throw new UnsupportedOperationException(); }
	public record AvailableServers(List<RealmsServer> serverList, List<RealmsServer> availableSnapshotServers) {
	}
	public RealmsPeriodicCheckers() {}
}
