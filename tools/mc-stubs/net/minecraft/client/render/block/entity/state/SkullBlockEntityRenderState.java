package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.SkullBlock;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Direction;

public class SkullBlockEntityRenderState extends BlockEntityRenderState {
	public float poweredTicks;
	public Direction facing;
	public float yaw;
	public SkullBlock.SkullType skullType;
	public RenderLayer renderLayer;
}
