package net.minecraft.item;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.OptionalInt;

public interface ProjectileItem {
	ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction);
	default ProjectileItem.Settings getProjectileSettings() { throw new UnsupportedOperationException(); }
	default void initializeProjectile(ProjectileEntity entity, double x, double y, double z, float power, float uncertainty) { throw new UnsupportedOperationException(); }
	public interface PositionFunction {
		Position getDispensePosition(BlockPointer pointer, Direction facing);
	}
	public record Settings(ProjectileItem.PositionFunction positionFunction, float uncertainty, float power, OptionalInt overrideDispenseEvent) {
		public static ProjectileItem.Settings DEFAULT;
		public static ProjectileItem.Settings.Builder builder() { throw new UnsupportedOperationException(); }
		public static class Builder {
			private ProjectileItem.PositionFunction positionFunction;
			private float uncertainty;
			private float power;
			private OptionalInt overrideDispenserEvent;
			public ProjectileItem.Settings.Builder positionFunction(ProjectileItem.PositionFunction positionFunction) { throw new UnsupportedOperationException(); }
			public ProjectileItem.Settings.Builder uncertainty(float uncertainty) { throw new UnsupportedOperationException(); }
			public ProjectileItem.Settings.Builder power(float power) { throw new UnsupportedOperationException(); }
			public ProjectileItem.Settings.Builder overrideDispenseEvent(int overrideDispenseEvent) { throw new UnsupportedOperationException(); }
			public ProjectileItem.Settings build() { throw new UnsupportedOperationException(); }
		}
	}
}
