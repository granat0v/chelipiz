package net.minecraft.stat;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.entity.player.PlayerEntity;

public class StatHandler {
	protected Object2IntMap<Stat<?>> statMap;
	public StatHandler() { throw new UnsupportedOperationException(); }
	public void increaseStat(PlayerEntity player, Stat<?> stat, int delta) { throw new UnsupportedOperationException(); }
	public void setStat(PlayerEntity player, Stat<?> stat, int value) { throw new UnsupportedOperationException(); }
	public <T>int getStat(StatType<T> type, T key) { throw new UnsupportedOperationException(); }
	public int getStat(Stat<?> stat) { throw new UnsupportedOperationException(); }
}
