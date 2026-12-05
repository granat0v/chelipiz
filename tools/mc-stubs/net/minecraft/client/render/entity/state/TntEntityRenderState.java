package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import org.jspecify.annotations.Nullable;

public class TntEntityRenderState extends EntityRenderState {
	public float fuse;
	public BlockState blockState;
}
