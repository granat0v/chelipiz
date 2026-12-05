package net.minecraft.entity.passive;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.EntityType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.world.World;
import org.slf4j.Logger;

public abstract class TameableShoulderEntity extends TameableEntity {
	private static Logger LOGGER;
	private static int READY_TO_SIT_COOLDOWN;
	private int ticks;
	public TameableShoulderEntity(EntityType<? extends TameableShoulderEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean mountOnto(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isReadyToSitOnPlayer() { throw new UnsupportedOperationException(); }
	public TameableShoulderEntity() {}
}
