package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.Direction;

public class BedBlockEntityRenderState extends BlockEntityRenderState {
	public DyeColor dyeColor;
	public Direction facing;
	public boolean headPart;
}
