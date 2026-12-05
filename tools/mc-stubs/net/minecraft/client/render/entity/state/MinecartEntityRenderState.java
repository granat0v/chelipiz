package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class MinecartEntityRenderState extends EntityRenderState {
	public float lerpedPitch;
	public float lerpedYaw;
	public long hash;
	public int damageWobbleSide;
	public float damageWobbleTicks;
	public float damageWobbleStrength;
	public int blockOffset;
	public BlockState containedBlock;
	public boolean usesExperimentalController;
	public Vec3d lerpedPos;
	public Vec3d presentPos;
	public Vec3d futurePos;
	public Vec3d pastPos;
}
