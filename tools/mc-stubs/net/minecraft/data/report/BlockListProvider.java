package net.minecraft.data.report;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockTypes;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.util.Util;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class BlockListProvider implements DataProvider {
	private DataOutput output;
	private CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
	public BlockListProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public BlockListProvider() {}
}
