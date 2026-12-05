package net.minecraft.server.dedicated.management.dispatch;

import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.DedicatedServerSubmitter;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.Submitter;
import net.minecraft.server.dedicated.management.handler.*;
import net.minecraft.server.dedicated.management.listener.CompositeManagementListener;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class ManagementHandlerDispatcher {
	private CompositeManagementListener listener;
	private AllowlistManagementHandler allowlistHandler;
	private BanManagementHandler banHandler;
	private PlayerListManagementHandler playerListHandler;
	private GameRuleManagementHandler gameRuleHandler;
	private OperatorManagementHandler operatorHandler;
	private PropertiesManagementHandler propertiesHandler;
	private ServerManagementHandler serverHandler;
	private Submitter submitter;
	public ManagementHandlerDispatcher(CompositeManagementListener listener, AllowlistManagementHandler allowlistHandler, BanManagementHandler banHandler, PlayerListManagementHandler playerListHandler, GameRuleManagementHandler gameRuleHandler, OperatorManagementHandler operatorHandler, PropertiesManagementHandler propertiesHandler, ServerManagementHandler serverHandler, Submitter submitter) { throw new UnsupportedOperationException(); }
	public <V>CompletableFuture<V> submit(Supplier<V> task) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> submit(Runnable task) { throw new UnsupportedOperationException(); }
	public AllowlistManagementHandler getAllowlistHandler() { throw new UnsupportedOperationException(); }
	public BanManagementHandler getBanHandler() { throw new UnsupportedOperationException(); }
	public PlayerListManagementHandler getPlayerListHandler() { throw new UnsupportedOperationException(); }
	public GameRuleManagementHandler getGameRuleHandler() { throw new UnsupportedOperationException(); }
	public OperatorManagementHandler getOperatorHandler() { throw new UnsupportedOperationException(); }
	public PropertiesManagementHandler getPropertiesHandler() { throw new UnsupportedOperationException(); }
	public ServerManagementHandler getServerHandler() { throw new UnsupportedOperationException(); }
	public CompositeManagementListener getListener() { throw new UnsupportedOperationException(); }
	public static ManagementHandlerDispatcher create(MinecraftDedicatedServer server) { throw new UnsupportedOperationException(); }
	public ManagementHandlerDispatcher() {}
}
