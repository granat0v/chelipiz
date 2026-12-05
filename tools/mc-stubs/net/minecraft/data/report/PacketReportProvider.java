package net.minecraft.data.report;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.network.state.*;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PacketReportProvider implements DataProvider {
	private DataOutput output;
	public PacketReportProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	private JsonElement toJson() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public PacketReportProvider() {}
}
