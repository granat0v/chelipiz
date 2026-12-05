package net.minecraft.world.explosion;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public interface Explosion {
	static DamageSource createDamageSource(World world, Entity source) { throw new UnsupportedOperationException(); }
	static LivingEntity getCausingEntity(Entity entity) { throw new UnsupportedOperationException(); }
	ServerWorld getWorld();
	DestructionType getDestructionType();
	LivingEntity getCausingEntity();
	Entity getEntity();
	float getPower();
	Vec3d getPosition();
	boolean canTriggerBlocks();
	boolean preservesDecorativeEntities();
	enum DestructionType {
		KEEP, DESTROY, DESTROY_WITH_DECAY, TRIGGER_BLOCK;
		DestructionType() {}
		private boolean destroysBlocks;
		DestructionType(boolean destroysBlocks) { throw new UnsupportedOperationException(); }
		public boolean destroysBlocks() { throw new UnsupportedOperationException(); }
	}
}
