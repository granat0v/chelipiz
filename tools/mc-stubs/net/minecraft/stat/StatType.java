package net.minecraft.stat;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;

public class StatType<T> implements Iterable<Stat<T>> {
	private Registry<T> registry;
	private Map<T, Stat<T>> stats;
	private Text name;
	private PacketCodec<RegistryByteBuf, Stat<T>> packetCodec;
	public StatType(Registry<T> registry, Text name) { throw new UnsupportedOperationException(); }
	public PacketCodec<RegistryByteBuf, Stat<T>> getPacketCodec() { throw new UnsupportedOperationException(); }
	public boolean hasStat(T key) { throw new UnsupportedOperationException(); }
	public Stat<T> getOrCreateStat(T key, StatFormatter formatter) { throw new UnsupportedOperationException(); }
	public Stat<T> getOrCreateStat(T key) { throw new UnsupportedOperationException(); }
	public Registry<T> getRegistry() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public Iterator<Stat<T>> iterator() { throw new UnsupportedOperationException(); }
	public StatType() {}
}
