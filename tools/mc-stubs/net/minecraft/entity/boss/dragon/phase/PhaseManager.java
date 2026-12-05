package net.minecraft.entity.boss.dragon.phase;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Objects;

public class PhaseManager {
	private static Logger LOGGER;
	private EnderDragonEntity dragon;
	private Phase[] phases;
	private Phase current;
	public PhaseManager(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void setPhase(PhaseType<?> type) { throw new UnsupportedOperationException(); }
	public Phase getCurrent() { throw new UnsupportedOperationException(); }
	public <T extends Phase>T create(PhaseType<T> type) { throw new UnsupportedOperationException(); }
	public PhaseManager() {}
}
