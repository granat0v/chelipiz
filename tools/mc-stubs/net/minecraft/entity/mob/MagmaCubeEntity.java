package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.fluid.Fluid;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;

public class MagmaCubeEntity extends SlimeEntity {
	public MagmaCubeEntity(EntityType<? extends MagmaCubeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createMagmaCubeAttributes() { throw new UnsupportedOperationException(); }
	public static boolean canMagmaCubeSpawn(EntityType<MagmaCubeEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static float STRETCH_DECAY;
	private static float JUMP_VELOCITY_SIZE_FACTOR;
	private static float LAVA_SWIM_BASE_VELOCITY;
	private static float LAVA_SWIM_SIZE_FACTOR;
	private static int ARMOR_PER_SIZE;
	public void setSize(int size, boolean heal) { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	protected ParticleEffect getParticles() { throw new UnsupportedOperationException(); }
	public boolean isOnFire() { throw new UnsupportedOperationException(); }
	protected int getTicksUntilNextJump() { throw new UnsupportedOperationException(); }
	protected void updateStretch() { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
	protected void swimUpward(TagKey<Fluid> fluid) { throw new UnsupportedOperationException(); }
	protected boolean canAttack() { throw new UnsupportedOperationException(); }
	protected float getDamageAmount() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSquishSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getJumpSound() { throw new UnsupportedOperationException(); }
	public MagmaCubeEntity() {}
}
