package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.village.VillagerData;
import org.jspecify.annotations.Nullable;

public class ZombieVillagerRenderState extends ZombieEntityRenderState implements VillagerDataRenderState {
	public VillagerData villagerData;
	public VillagerData getVillagerData() { throw new UnsupportedOperationException(); }
}
