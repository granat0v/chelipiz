package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.EntityRenderState;
import org.jspecify.annotations.Nullable;

public class MobSpawnerBlockEntityRenderState extends BlockEntityRenderState {
	public EntityRenderState displayEntityRenderState;
	public float displayEntityRotation;
	public float displayEntityScale;
}
