package net.minecraft.server;

import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.resource.*;
import net.minecraft.server.command.CommandManager;
import org.slf4j.Logger;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

public class SaveLoading {
	private static Logger LOGGER;
	public static <D, R>CompletableFuture<R> load(SaveLoading.ServerConfig serverConfig, SaveLoading.LoadContextSupplier<D> loadContextSupplier, SaveLoading.SaveApplierFactory<D, R> saveApplierFactory, Executor prepareExecutor, Executor applyExecutor) { throw new UnsupportedOperationException(); }
	public record DataPacks(ResourcePackManager manager, DataConfiguration initialDataConfig, boolean safeMode, boolean initMode) {
		public Pair<DataConfiguration, LifecycledResourceManager> load() { throw new UnsupportedOperationException(); }
	}
	public record LoadContext<D>(D extraData, DynamicRegistryManager.Immutable dimensionsRegistryManager) {
	}
	public interface LoadContextSupplier<D> {
		SaveLoading.LoadContext<D> get(SaveLoading.LoadContextSupplierContext context);
	}
	public record LoadContextSupplierContext(ResourceManager resourceManager, DataConfiguration dataConfiguration, RegistryWrapper.WrapperLookup worldGenRegistryManager, DynamicRegistryManager.Immutable dimensionsRegistryManager) {
	}
	public interface SaveApplierFactory<D, R> {
		R create(LifecycledResourceManager resourceManager, DataPackContents dataPackContents, CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, D loadContext);
	}
	public record ServerConfig(SaveLoading.DataPacks dataPacks, CommandManager.RegistrationEnvironment commandEnvironment, PermissionPredicate functionCompilationPermissions) {
	}
}
