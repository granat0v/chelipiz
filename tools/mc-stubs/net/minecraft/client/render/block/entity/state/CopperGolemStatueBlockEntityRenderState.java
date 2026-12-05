package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.CopperGolemStatueBlock;
import net.minecraft.util.math.Direction;

public class CopperGolemStatueBlockEntityRenderState extends BlockEntityRenderState {
	public CopperGolemStatueBlock.Pose pose;
	public Direction facing;
}
