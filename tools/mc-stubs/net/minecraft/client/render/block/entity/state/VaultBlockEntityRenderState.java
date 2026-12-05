package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import org.jspecify.annotations.Nullable;

public class VaultBlockEntityRenderState extends BlockEntityRenderState {
	public ItemStackEntityRenderState displayItemStackState;
	public float displayRotationDegrees;
}
