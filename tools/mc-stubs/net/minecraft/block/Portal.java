package net.minecraft.block;

import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.TeleportTarget;
import org.jspecify.annotations.Nullable;

public interface Portal {
	default int getPortalDelay(ServerWorld world, Entity entity) { throw new UnsupportedOperationException(); }
	TeleportTarget createTeleportTarget(ServerWorld world, Entity entity, BlockPos pos);
	default Portal.Effect getPortalEffect() { throw new UnsupportedOperationException(); }
	enum Effect {
		CONFUSION, NONE;
	}
}
