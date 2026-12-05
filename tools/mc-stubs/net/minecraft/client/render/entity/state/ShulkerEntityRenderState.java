package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class ShulkerEntityRenderState extends LivingEntityRenderState {
	public Vec3d renderPositionOffset;
	public DyeColor color;
	public float openProgress;
	public float headYaw;
	public float shellYaw;
	public Direction facing;
}
