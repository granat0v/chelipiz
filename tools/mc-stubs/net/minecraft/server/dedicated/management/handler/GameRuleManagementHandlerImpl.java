package net.minecraft.server.dedicated.management.handler;

import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.dispatch.GameRuleRpcDispatcher;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRules;
import java.util.stream.Stream;

public class GameRuleManagementHandlerImpl implements GameRuleManagementHandler {
	private MinecraftDedicatedServer server;
	private GameRules gameRules;
	private ManagementLogger logger;
	public GameRuleManagementHandlerImpl(MinecraftDedicatedServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public <T>GameRuleRpcDispatcher.RuleEntry<T> updateRule(GameRuleRpcDispatcher.RuleEntry<T> entry, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public <T>GameRuleRpcDispatcher.RuleEntry<T> toEntry(GameRule<T> rule, T value) { throw new UnsupportedOperationException(); }
	public Stream<GameRule<?>> getRules() { throw new UnsupportedOperationException(); }
	public <T>T getValue(GameRule<T> rule) { throw new UnsupportedOperationException(); }
	public GameRuleManagementHandlerImpl() {}
}
