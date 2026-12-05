package net.minecraft.world.dimension;

import net.minecraft.block.Portal;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.TeleportTarget;
import org.jspecify.annotations.Nullable;

public class PortalManager {
	private static int DECAY_PER_TICK;
	private Portal portal;
	private BlockPos pos;
	private int ticksInPortal;
	private boolean inPortal;
	public PortalManager(Portal portal, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean tick(ServerWorld world, Entity entity, boolean canUsePortals) { throw new UnsupportedOperationException(); }
	public TeleportTarget createTeleportTarget(ServerWorld world, Entity entity) { throw new UnsupportedOperationException(); }
	public Portal.Effect getEffect() { throw new UnsupportedOperationException(); }
	public boolean hasExpired() { throw new UnsupportedOperationException(); }
	public BlockPos getPortalPos() { throw new UnsupportedOperationException(); }
	public void setPortalPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getTicksInPortal() { throw new UnsupportedOperationException(); }
	public boolean isInPortal() { throw new UnsupportedOperationException(); }
	public void setInPortal(boolean inPortal) { throw new UnsupportedOperationException(); }
	public boolean portalMatches(Portal portal) { throw new UnsupportedOperationException(); }
	private void decayTicksInPortal() { throw new UnsupportedOperationException(); }
	public PortalManager() {}
}
