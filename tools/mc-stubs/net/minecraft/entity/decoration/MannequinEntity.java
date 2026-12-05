package net.minecraft.entity.decoration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Arm;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Optional;
import java.util.Set;

public class MannequinEntity extends PlayerLikeEntity {
	protected static TrackedData<ProfileComponent> PROFILE;
	private static TrackedData<Boolean> IMMOVABLE;
	private static TrackedData<Optional<Text>> DESCRIPTION;
	private static byte ALL_MODEL_PARTS;
	private static Set<EntityPose> ALLOWED_POSES;
	public static Codec<EntityPose> POSE_CODEC;
	private static Codec<Byte> MODEL_PARTS_CODEC;
	public static ProfileComponent DEFAULT_INFO;
	private static Text DEFAULT_DESCRIPTION;
	protected static EntityType.EntityFactory<MannequinEntity> factory;
	private Text description;
	private boolean hideDescription;
	public MannequinEntity(EntityType<MannequinEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public MannequinEntity(World world) { throw new UnsupportedOperationException(); }
	public static MannequinEntity create(EntityType<MannequinEntity> type, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected ProfileComponent getMannequinProfile() { throw new UnsupportedOperationException(); }
	private void setMannequinProfile(ProfileComponent profile) { throw new UnsupportedOperationException(); }
	private boolean isImmovable() { throw new UnsupportedOperationException(); }
	private void setImmovable(boolean immovable) { throw new UnsupportedOperationException(); }
	protected Text getDescription() { throw new UnsupportedOperationException(); }
	private void setDescription(Text description) { throw new UnsupportedOperationException(); }
	private void setHideDescription(boolean hideDescription) { throw new UnsupportedOperationException(); }
	private void updateTrackedDescription() { throw new UnsupportedOperationException(); }
	protected boolean isImmobile() { throw new UnsupportedOperationException(); }
	public boolean canActVoluntarily() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public MannequinEntity() {}
}
