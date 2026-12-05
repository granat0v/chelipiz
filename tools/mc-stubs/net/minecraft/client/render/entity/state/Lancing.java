package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.KineticWeaponComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Easing;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class Lancing {
	static float clampedLerpProgress(float value, float start, float end) { throw new UnsupportedOperationException(); }
	public static <T extends BipedEntityRenderState>void positionArmForSpear(ModelPart arm, ModelPart head, boolean right, ItemStack itemStack, T state) { throw new UnsupportedOperationException(); }
	public static <S extends ArmedEntityRenderState>void applyFirstPersonLancingTransform(S armedState, MatrixStack matrices, float useTime, Arm arm, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public static <S extends ArmedEntityRenderState>void applySwingMatrixTransform(S armedState, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public static void applyHeldItemLancingTransform(float timeSinceAttack, MatrixStack matrices, float useTime, Arm arm, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public static void applyProjectileTransform(float useTime, MatrixStack matrices, int side, Arm arm) { throw new UnsupportedOperationException(); }
	private static float computeAttackBobOffset(float timeSinceAttack) { throw new UnsupportedOperationException(); }
	record AnimationState(float raiseProgress, float raiseProgressStart, float raiseProgressMiddle, float raiseProgressEnd, float swayProgress, float lowerProgress, float raiseBackProgress, float swayIntensity, float swayScaleSlow, float swayScaleFast) {
		public static Lancing.AnimationState create(KineticWeaponComponent weapon, float useTime) { throw new UnsupportedOperationException(); }
	}
}
