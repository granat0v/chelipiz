package net.minecraft.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.SpectralArrowEntity;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SpectralArrowItem extends ArrowItem {
	public SpectralArrowItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public PersistentProjectileEntity createArrow(World world, ItemStack stack, LivingEntity shooter, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public SpectralArrowItem() {}
}
