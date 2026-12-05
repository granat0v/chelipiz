package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public class WolfEntityRenderState extends LivingEntityRenderState {
	private static Identifier DEFAULT_TEXTURE;
	public boolean angerTime;
	public boolean inSittingPose;
	public float tailAngle;
	public float begAnimationProgress;
	public float shakeProgress;
	public float furWetBrightnessMultiplier;
	public Identifier texture;
	public DyeColor collarColor;
	public ItemStack bodyArmor;
	public float getRoll(float shakeOffset) { throw new UnsupportedOperationException(); }
}
