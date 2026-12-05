package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;

public class BrushableBlockEntityRenderState extends BlockEntityRenderState {
	public ItemRenderState itemRenderState;
	public int dusted;
	public Direction face;
}
