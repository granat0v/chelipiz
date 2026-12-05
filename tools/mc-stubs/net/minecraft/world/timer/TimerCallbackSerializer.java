package net.minecraft.world.timer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.function.Function;

public class TimerCallbackSerializer<C> {
	public static TimerCallbackSerializer<MinecraftServer> INSTANCE;
	private Codecs.IdMapper<Identifier, MapCodec<? extends TimerCallback<C>>> idMapper;
	private Codec<TimerCallback<C>> codec;
	public TimerCallbackSerializer<C> registerSerializer(Identifier id, MapCodec<? extends TimerCallback<C>> codec) { throw new UnsupportedOperationException(); }
	public Codec<TimerCallback<C>> getCodec() { throw new UnsupportedOperationException(); }
}
