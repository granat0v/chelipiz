package net.minecraft.entity.data;

import io.netty.buffer.ByteBuf;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Oxidizable;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.entity.mob.ZombieNautilusVariant;
import net.minecraft.entity.passive.*;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.encoding.VarInts;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Arm;
import net.minecraft.util.collection.Int2ObjectBiMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.EulerAngle;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.village.VillagerData;
import org.joml.Quaternionfc;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class TrackedDataHandlerRegistry {
	private static Int2ObjectBiMap<TrackedDataHandler<?>> DATA_HANDLERS;
	public static TrackedDataHandler<Byte> BYTE;
	public static TrackedDataHandler<Integer> INTEGER;
	public static TrackedDataHandler<Long> LONG;
	public static TrackedDataHandler<Float> FLOAT;
	public static TrackedDataHandler<String> STRING;
	public static TrackedDataHandler<Text> TEXT_COMPONENT;
	public static TrackedDataHandler<Optional<Text>> OPTIONAL_TEXT_COMPONENT;
	public static TrackedDataHandler<ItemStack> ITEM_STACK;
	public static TrackedDataHandler<BlockState> BLOCK_STATE;
	private static PacketCodec<ByteBuf, Optional<BlockState>> OPTIONAL_BLOCK_STATE_CODEC;
	public static TrackedDataHandler<Optional<BlockState>> OPTIONAL_BLOCK_STATE;
	public static TrackedDataHandler<Boolean> BOOLEAN;
	public static TrackedDataHandler<ParticleEffect> PARTICLE;
	public static TrackedDataHandler<List<ParticleEffect>> PARTICLE_LIST;
	public static TrackedDataHandler<EulerAngle> ROTATION;
	public static TrackedDataHandler<BlockPos> BLOCK_POS;
	public static TrackedDataHandler<Optional<BlockPos>> OPTIONAL_BLOCK_POS;
	public static TrackedDataHandler<Direction> FACING;
	public static TrackedDataHandler<Optional<LazyEntityReference<LivingEntity>>> LAZY_ENTITY_REFERENCE;
	public static TrackedDataHandler<Optional<GlobalPos>> OPTIONAL_GLOBAL_POS;
	public static TrackedDataHandler<VillagerData> VILLAGER_DATA;
	private static PacketCodec<ByteBuf, OptionalInt> OPTIONAL_INT_CODEC;
	public static TrackedDataHandler<OptionalInt> OPTIONAL_INT;
	public static TrackedDataHandler<EntityPose> ENTITY_POSE;
	public static TrackedDataHandler<RegistryEntry<CatVariant>> CAT_VARIANT;
	public static TrackedDataHandler<RegistryEntry<ChickenVariant>> CHICKEN_VARIANT;
	public static TrackedDataHandler<RegistryEntry<CowVariant>> COW_VARIANT;
	public static TrackedDataHandler<RegistryEntry<WolfVariant>> WOLF_VARIANT;
	public static TrackedDataHandler<RegistryEntry<WolfSoundVariant>> WOLF_SOUND_VARIANT;
	public static TrackedDataHandler<RegistryEntry<FrogVariant>> FROG_VARIANT;
	public static TrackedDataHandler<RegistryEntry<PigVariant>> PIG_VARIANT;
	public static TrackedDataHandler<RegistryEntry<ZombieNautilusVariant>> ZOMBIE_NAUTILUS_VARIANT;
	public static TrackedDataHandler<RegistryEntry<PaintingVariant>> PAINTING_VARIANT;
	public static TrackedDataHandler<ArmadilloEntity.State> ARMADILLO_STATE;
	public static TrackedDataHandler<SnifferEntity.State> SNIFFER_STATE;
	public static TrackedDataHandler<Oxidizable.OxidationLevel> OXIDATION_LEVEL;
	public static TrackedDataHandler<CopperGolemState> COPPER_GOLEM_STATE;
	public static TrackedDataHandler<Vector3fc> VECTOR_3F;
	public static TrackedDataHandler<Quaternionfc> QUATERNION_F;
	public static TrackedDataHandler<ProfileComponent> PROFILE;
	public static TrackedDataHandler<Arm> ARM;
	public static void register(TrackedDataHandler<?> handler) { throw new UnsupportedOperationException(); }
	public static TrackedDataHandler<?> get(int id) { throw new UnsupportedOperationException(); }
	public static int getId(TrackedDataHandler<?> handler) { throw new UnsupportedOperationException(); }
	public TrackedDataHandlerRegistry() { throw new UnsupportedOperationException(); }
}
