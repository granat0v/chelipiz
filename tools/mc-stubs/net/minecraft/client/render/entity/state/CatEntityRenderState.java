package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class CatEntityRenderState extends FelineEntityRenderState {
	private static Identifier DEFAULT_TEXTURE;
	public Identifier texture;
	public boolean nearSleepingPlayer;
	public DyeColor collarColor;
}
