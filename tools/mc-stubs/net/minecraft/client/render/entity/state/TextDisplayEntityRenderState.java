package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.decoration.DisplayEntity;
import org.jspecify.annotations.Nullable;

public class TextDisplayEntityRenderState extends DisplayEntityRenderState {
	public DisplayEntity.TextDisplayEntity.Data data;
	public DisplayEntity.TextDisplayEntity.TextLines textLines;
	public boolean canRender() { throw new UnsupportedOperationException(); }
}
