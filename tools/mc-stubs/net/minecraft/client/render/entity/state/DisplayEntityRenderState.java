package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.decoration.DisplayEntity;
import org.jspecify.annotations.Nullable;

public abstract class DisplayEntityRenderState extends EntityRenderState {
	public DisplayEntity.RenderState displayRenderState;
	public float lerpProgress;
	public float yaw;
	public float pitch;
	public float cameraYaw;
	public float cameraPitch;
	public abstract boolean canRender();
}
