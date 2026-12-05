package net.minecraft.entity;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.util.Arm;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Map;

public class PlayerLikeEntity extends LivingEntity {
	public static Arm MAIN_ARM;
	public static int MODEL_CUSTOMIZATION;
	public static float EYE_HEIGHT;
	public static Vec3d VEHICLE_ATTACHMENT;
	private static float CROUCH_BOX_HEIGHT;
	private static float SWIMMING_BOX_WIDTH;
	public static float SWIMMING_BOX_HEIGHT;
	protected static EntityDimensions STANDING_DIMENSIONS;
	protected static Map<EntityPose, EntityDimensions> POSE_DIMENSIONS;
	protected static TrackedData<Arm> MAIN_ARM_ID;
	protected static TrackedData<Byte> PLAYER_MODE_CUSTOMIZATION_ID;
	public PlayerLikeEntity(EntityType<? extends LivingEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public Arm getMainArm() { throw new UnsupportedOperationException(); }
	public void setMainArm(Arm arm) { throw new UnsupportedOperationException(); }
	public boolean isModelPartVisible(PlayerModelPart part) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public PlayerLikeEntity() {}
}
