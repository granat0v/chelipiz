package net.minecraft.entity;

import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public interface ProjectileDeflection {
	public static final ProjectileDeflection NONE = null;
	public static final ProjectileDeflection SIMPLE = null;
	public static final ProjectileDeflection REDIRECTED = null;
	public static final ProjectileDeflection TRANSFER_VELOCITY_DIRECTION = null;
	void deflect(ProjectileEntity projectile, Entity hitEntity, Random random);
}
