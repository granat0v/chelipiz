package net.minecraft.world.timer;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.server.function.CommandFunctionManager;
import net.minecraft.util.Identifier;

public record FunctionTagTimerCallback(Identifier name) implements TimerCallback<MinecraftServer> {
	public static MapCodec<FunctionTagTimerCallback> CODEC;
	public void call(MinecraftServer server, Timer<MinecraftServer> timer, long time) { throw new UnsupportedOperationException(); }
	public MapCodec<FunctionTagTimerCallback> getCodec() { throw new UnsupportedOperationException(); }
}
