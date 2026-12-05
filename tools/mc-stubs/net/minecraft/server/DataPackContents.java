package net.minecraft.server;

import com.mojang.logging.LogUtils;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.*;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.resource.SimpleResourceReload;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.function.FunctionLoader;
import net.minecraft.util.Unit;
import org.slf4j.Logger;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class DataPackContents {
	private static Logger LOGGER;
	private static CompletableFuture<Unit> COMPLETED_UNIT;
	private ReloadableRegistries.Lookup reloadableRegistries;
	private CommandManager commandManager;
	private ServerRecipeManager recipeManager;
	private ServerAdvancementLoader serverAdvancementLoader;
	private FunctionLoader functionLoader;
	private List<Registry.PendingTagLoad<?>> pendingTagLoads;
	public DataPackContents(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures, CommandManager.RegistrationEnvironment environment, List<Registry.PendingTagLoad<?>> pendingTagLoads, PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	public FunctionLoader getFunctionLoader() { throw new UnsupportedOperationException(); }
	public ReloadableRegistries.Lookup getReloadableRegistries() { throw new UnsupportedOperationException(); }
	public ServerRecipeManager getRecipeManager() { throw new UnsupportedOperationException(); }
	public CommandManager getCommandManager() { throw new UnsupportedOperationException(); }
	public ServerAdvancementLoader getServerAdvancementLoader() { throw new UnsupportedOperationException(); }
	public List<ResourceReloader> getContents() { throw new UnsupportedOperationException(); }
	public static CompletableFuture<DataPackContents> reload(ResourceManager resourceManager, CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, List<Registry.PendingTagLoad<?>> pendingTagLoads, FeatureSet enabledFeatures, CommandManager.RegistrationEnvironment environment, PermissionPredicate permissions, Executor prepareExecutor, Executor applyExecutor) { throw new UnsupportedOperationException(); }
	public void applyPendingTagLoads() { throw new UnsupportedOperationException(); }
	public DataPackContents() {}
}
