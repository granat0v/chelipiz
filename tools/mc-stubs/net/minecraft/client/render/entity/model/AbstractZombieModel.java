package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;

public abstract class AbstractZombieModel<S> extends BipedEntityModel<S> {
	public AbstractZombieModel(ModelPart modelPart) { throw new UnsupportedOperationException(); }
	public void setAngles(S zombieEntityRenderState) { throw new UnsupportedOperationException(); }
	public AbstractZombieModel() {}
}
