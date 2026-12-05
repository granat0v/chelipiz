package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.block.entity.SkullBlockEntityModel;

public class WitherSkullEntityRenderState extends EntityRenderState {
	public boolean charged;
	public SkullBlockEntityModel.SkullModelState skullState;
}
