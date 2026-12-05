package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.c2s.play.QueryBlockNbtC2SPacket;
import net.minecraft.network.packet.c2s.play.QueryEntityNbtC2SPacket;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class DataQueryHandler {
	private static int NO_PENDING_TRANSACTION;
	private ClientPlayNetworkHandler networkHandler;
	private int expectedTransactionId;
	private Consumer<NbtCompound> callback;
	public DataQueryHandler(ClientPlayNetworkHandler networkHandler) { throw new UnsupportedOperationException(); }
	public boolean handleQueryResponse(int transactionId, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void queryEntityNbt(int entityNetworkId, Consumer<NbtCompound> callback) { throw new UnsupportedOperationException(); }
	public void queryBlockNbt(BlockPos pos, Consumer<NbtCompound> callback) { throw new UnsupportedOperationException(); }
	private int nextQuery(Consumer<NbtCompound> callback) { throw new UnsupportedOperationException(); }
	public DataQueryHandler() {}
}
