package net.minecraft.server.command;

import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;

public interface LookTarget {
	void look(ServerCommandSource source, Entity entity);
	public record LookAtEntity(Entity entity, EntityAnchorArgumentType.EntityAnchor anchor) implements LookTarget {
		public void look(ServerCommandSource source, Entity entity) { throw new UnsupportedOperationException(); }
	}
	public record LookAtPosition(Vec3d position) implements LookTarget {
		public void look(ServerCommandSource source, Entity entity) { throw new UnsupportedOperationException(); }
	}
}
