package net.minecraft.data;

import com.google.gson.JsonElement;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.JsonOps;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryLoader;
import net.minecraft.registry.RegistryWrapper;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class DynamicRegistriesProvider implements DataProvider {
	private DataOutput output;
	private CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
	public DynamicRegistriesProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	private <T>Optional<CompletableFuture<?>> writeRegistryEntries(DataWriter writer, RegistryWrapper.WrapperLookup registries, DynamicOps<JsonElement> ops, RegistryLoader.Entry<T> registry) { throw new UnsupportedOperationException(); }
	private static <E>CompletableFuture<?> writeToPath(Path path, DataWriter writer, DynamicOps<JsonElement> ops, Encoder<E> encoder, E value) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public DynamicRegistriesProvider() {}
}
