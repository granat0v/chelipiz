package net.minecraft.entity.vehicle;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class MinecartEntity extends AbstractMinecartEntity {
	private static double LERP_FACTOR;
	private static double MIN_MOVE_DISTANCE;
	private static float WOBBLE_STRENGTH_ON_ACTIVATOR;
	private float currentYawAngle;
	private float prevYawAngle;
	public MinecartEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected Item asItem() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public void onActivatorRail(ServerWorld serverWorld, int x, int y, int z, boolean powered) { throw new UnsupportedOperationException(); }
	public boolean isRideable() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) { throw new UnsupportedOperationException(); }
	public MinecartEntity() {}
}
