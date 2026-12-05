package net.minecraft.client.render.item;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.Lancing;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.item.*;
import net.minecraft.item.consume.UseAction;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class HeldItemRenderer {
	private static RenderLayer MAP_BACKGROUND;
	private static RenderLayer MAP_BACKGROUND_CHECKERBOARD;
	private static float SWING_TRANSLATE_X;
	private static float SWING_TRANSLATE_Y;
	private static float SWING_TRANSLATE_Z;
	private static float SWING_EQUIP_Y_OFFSET;
	private static float EQUIP_OFFSET_TRANSLATE_X;
	private static float EQUIP_OFFSET_TRANSLATE_Y;
	private static float EQUIP_OFFSET_TRANSLATE_Z;
	private static float SWING_OFFSET_Y_ANGLE;
	private static float SWING_OFFSET_X_ANGLE;
	private static float SWING_OFFSET_Y_ANGLE_2;
	private static float SWING_OFFSET_Z_ANGLE;
	private static float EAT_OR_DRINK_X_ANGLE_MULTIPLIER;
	private static float EAT_OR_DRINK_Y_ANGLE_MULTIPLIER;
	private static float EAT_OR_DRINK_Z_ANGLE_MULTIPLIER;
	private static float EAT_TRANSLATE_X;
	private static float EAT_TRANSLATE_Y;
	private static double EAT_POWER_EXPONENT;
	private static float EAT_PROGRESS_THRESHOLD;
	private static float EAT_WOBBLE_AMPLITUDE;
	private static float EAT_WOBBLE_TRANSLATE_X;
	private static float EAT_WOBBLE_TRANSLATE_Y;
	private static float EAT_WOBBLE_TRANSLATE_Z;
	private static float ARM_HOLDING_ITEM_SECOND_Y_ANGLE_MULTIPLIER;
	private static float ARM_HOLDING_ITEM_FIRST_Z_ANGLE_MULTIPLIER;
	private static float ARM_HOLD_TRANSLATE_X;
	private static float ARM_HOLD_TRANSLATE_Y;
	private static float ARM_HOLD_TRANSLATE_Z;
	private static float ARM_HOLD_SWING_X;
	private static float ARM_HOLD_SWING_Y;
	private static float ARM_HOLD_TRANSLATE_UP;
	private static float ARM_HOLD_TRANSLATE_FORWARD;
	private static float ARM_HOLDING_ITEM_TRANSLATE_X;
	private static int ARM_HOLDING_ITEM_X_ANGLE_MULTIPLIER;
	private static int ARM_HOLDING_ITEM_THIRD_Y_ANGLE_MULTIPLIER;
	private static int ARM_HOLDING_ITEM_SECOND_Z_ANGLE_MULTIPLIER;
	private static float MAP_ONE_HAND_SWING_X;
	private static float MAP_ONE_HAND_SWING_Y;
	private static float MAP_ONE_HAND_WOBBLE_Y;
	private static float MAP_ONE_HAND_TRANSLATE_Z;
	private static float MAP_ONE_HAND_EQUIP_Y;
	private static float MAP_ONE_HAND_TRANSLATE_X;
	private static float MAP_ONE_HAND_X_ANGLE;
	private static float MAP_ONE_HAND_Y_ANGLE;
	private static float ARM_X_ANGLE_MULTIPLIER;
	private static float ARM_Y_ANGLE_MULTIPLIER;
	private static float ARM_Z_ANGLE_MULTIPLIER;
	private static float ARM_TRANSLATE_X;
	private static float ARM_TRANSLATE_Y;
	private static float ARM_TRANSLATE_Z;
	private static float MAP_BOTH_HANDS_SWING_ANGLE;
	private static float FIRST_PERSON_MAP_FIRST_SCALE;
	private static float FIRST_PERSON_MAP_TRANSLATE_XY;
	private static float FIRST_PERSON_MAP_SECOND_SCALE;
	private static int MAP_BORDER_PIXELS;
	private static int MAP_TEXTURE_WIDTH;
	private static int MAP_TEXTURE_HEIGHT;
	private static float MAP_VERTEX_Z_OFFSET;
	private static float MAP_VERTEX_WOBBLE;
	private static float MAP_SCALE_FACTOR;
	private MinecraftClient client;
	private MapRenderState mapRenderState;
	private ItemStack mainHand;
	private ItemStack offHand;
	private float equipProgressMainHand;
	private float lastEquipProgressMainHand;
	private float equipProgressOffHand;
	private float lastEquipProgressOffHand;
	private EntityRenderManager entityRenderDispatcher;
	private ItemModelManager itemModelManager;
	public HeldItemRenderer(MinecraftClient client, EntityRenderManager entityRenderDispatcher, ItemModelManager itemModelManager) { throw new UnsupportedOperationException(); }
	public void renderItem(LivingEntity entity, ItemStack stack, ItemDisplayContext renderMode, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light) { throw new UnsupportedOperationException(); }
	private float getMapAngle(float tickProgress) { throw new UnsupportedOperationException(); }
	private void renderArm(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, Arm arm) { throw new UnsupportedOperationException(); }
	private void renderMapInOneHand(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, float equipProgress, Arm arm, float swingProgress, ItemStack stack) { throw new UnsupportedOperationException(); }
	private void renderMapInBothHands(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, float pitch, float equipProgress, float swingProgress) { throw new UnsupportedOperationException(); }
	private void renderFirstPersonMap(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, ItemStack stack) { throw new UnsupportedOperationException(); }
	private void renderArmHoldingItem(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, float equipProgress, float swingProgress, Arm arm) { throw new UnsupportedOperationException(); }
	private void applyEatOrDrinkTransformation(MatrixStack matrices, float tickProgress, Arm arm, ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void applyBrushTransformation(MatrixStack matrices, float tickProgress, Arm arm, PlayerEntity playerEntity) { throw new UnsupportedOperationException(); }
	private void applySwingOffset(MatrixStack matrices, Arm arm, float swingProgress) { throw new UnsupportedOperationException(); }
	private void applyEquipOffset(MatrixStack matrices, Arm arm, float equipProgress) { throw new UnsupportedOperationException(); }
	public void renderItem(float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, ClientPlayerEntity player, int light) { throw new UnsupportedOperationException(); }
	static HandRenderType getHandRenderType(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	private static HandRenderType getUsingItemHandRenderType(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	private static boolean isChargedCrossbow(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void renderFirstPersonItem(AbstractClientPlayerEntity player, float tickProgress, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light) { throw new UnsupportedOperationException(); }
	private void swingArm(float swingProgress, MatrixStack matrices, int side, Arm arm) { throw new UnsupportedOperationException(); }
	private boolean shouldSkipHandAnimationOnSwap(ItemStack from, ItemStack to) { throw new UnsupportedOperationException(); }
	public void updateHeldItems() { throw new UnsupportedOperationException(); }
	public void resetEquipProgress(Hand hand) { throw new UnsupportedOperationException(); }
	static enum HandRenderType {
		RENDER_BOTH_HANDS, RENDER_MAIN_HAND_ONLY, RENDER_OFF_HAND_ONLY;
		HandRenderType() {}
		public boolean renderMainHand;
		public boolean renderOffHand;
		HandRenderType(boolean renderMainHand, boolean renderOffHand) { throw new UnsupportedOperationException(); }
		public static HandRenderType shouldOnlyRender(Hand hand) { throw new UnsupportedOperationException(); }
	}
	public HeldItemRenderer() {}
}
