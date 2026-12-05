package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.decoration.DisplayEntity;
import org.jspecify.annotations.Nullable;

public class BlockDisplayEntityRenderState extends DisplayEntityRenderState {
	public DisplayEntity.BlockDisplayEntity.Data data;
	public boolean canRender() { throw new UnsupportedOperationException(); }
}
