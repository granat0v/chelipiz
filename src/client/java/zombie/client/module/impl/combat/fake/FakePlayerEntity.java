package zombie.client.module.impl.combat.fake;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.UUID;

/**
 * The training dummy: a client-only player that the server never hears about. Its own physics (gravity, friction,
 * knockback, walking after the player) replace the network interpolation of {@link OtherClientPlayerEntity}, and its
 * health follows vanilla's {@code LivingEntity.damage}: hurt cooldown, armour, protection, absorption and a totem
 * that never runs out.
 */
public final class FakePlayerEntity extends OtherClientPlayerEntity {
    /** Far below anything a server hands out, so it never collides with a real entity id. */
    public static final int ENTITY_ID = -0x41514D;

    /** Armour, toughness, knockback resistance of the worn set. */
    public float armor, toughness, knockbackResistance;
    /** Enchantment protection: Protection points (all damage) and Blast Protection points (explosions only). */
    public float protectionEpf, blastEpf;
    /** Explosion knockback resistance from Blast Protection (0.15 per level). */
    public float explosionKnockbackResistance;
    public boolean copySkin = true;

    /** Walking target (null = stand) and the distance kept from it. */
    public Vec3d followTarget;
    public double keepDistance = 3.0;

    private float lastDamage;
    private int cooldown;
    private int absorptionTicks;
    private int regenTicks;
    private int pops;

    /** Holds a totem (pops instead of dying). */
    public boolean totem = true;
    /** Hits don't push it. */
    public boolean noKnockback;

    public FakePlayerEntity(ClientWorld world, String name) {
        super(world, new GameProfile(UUID.randomUUID(), name));
        setId(ENTITY_ID);
        noClip = false;
    }

    /** Wears the same skin layers (hat, jacket, sleeves) the local player has switched on. */
    public void copyModelParts(net.minecraft.entity.player.PlayerEntity from) {
        getDataTracker().set(PLAYER_MODE_CUSTOMIZATION_ID, from.getDataTracker().get(PLAYER_MODE_CUSTOMIZATION_ID));
    }

    @Override
    public SkinTextures getSkin() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (copySkin && mc.player != null) {
            return mc.player.getSkin();
        }
        return super.getSkin();
    }

    /** Never shoves the real player around: the server does not know this entity. */
    @Override
    public boolean isPushable() {
        return false;
    }

    public int pops() {
        return pops;
    }

    public void resetPops() {
        pops = 0;
    }

    @Override
    public void tickMovement() {
        noClip = false;
        Vec3d v = getVelocity();
        double vx = Math.abs(v.x) < 0.003 ? 0 : v.x;
        double vy = v.y;
        double vz = Math.abs(v.z) < 0.003 ? 0 : v.z;
        if (followTarget != null) {
            double dx = followTarget.x - getX();
            double dz = followTarget.z - getZ();
            double dist = Math.sqrt(dx * dx + dz * dz);
            if (dist > keepDistance + 0.25) {
                // sprint on the ground, air control in the air (LivingEntity.travel: speed * 0.216 / slipperiness^3)
                double accel = isOnGround() ? 0.13 : 0.026;
                vx += dx / dist * accel;
                vz += dz / dist * accel;
                if (horizontalCollision && isOnGround()) {
                    vy = 0.42;
                }
                setSprinting(true);
            } else {
                setSprinting(false);
            }
        }
        setVelocity(vx, vy, vz);
        move(MovementType.SELF, getVelocity());
        Vec3d after = getVelocity();
        double friction = isOnGround() ? 0.546 : 0.91;
        setVelocity(after.x * friction, (after.y - 0.08) * 0.98, after.z * friction);
        tickHandSwing();
        tickPlayerMovement();
    }

    @Override
    public void tick() {
        super.tick();
        if (cooldown > 0) {
            cooldown--;
        }
        if (absorptionTicks > 0 && --absorptionTicks == 0) {
            setAbsorptionAmount(0f);
        }
        if (regenTicks > 0) {
            regenTicks--;
            // Regeneration II heals one point every 25 ticks
            if (regenTicks % 25 == 0 && getHealth() < getMaxHealth()) {
                setHealth(Math.min(getMaxHealth(), getHealth() + 1f));
            }
        }
    }

    /** Turns the head and body towards a point (the player). */
    public void lookAt(Vec3d eye) {
        double dx = eye.x - getX();
        double dy = eye.y - getEyeY();
        double dz = eye.z - getZ();
        float yaw = (float) (MathHelper.atan2(dz, dx) * 180.0 / Math.PI) - 90f;
        float pitch = (float) -(MathHelper.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * 180.0 / Math.PI);
        setYaw(yaw);
        setPitch(MathHelper.clamp(pitch, -60f, 60f));
        setHeadYaw(yaw);
    }

    /** Health back to full, no absorption, effects gone. */
    public void heal() {
        setHealth(getMaxHealth());
        setAbsorptionAmount(0f);
        absorptionTicks = 0;
        regenTicks = 0;
    }

    /** What one hit did, for the action-bar readout. */
    public record Result(boolean landed, boolean full, float dealt, float healthDealt, boolean popped) {
        static final Result MISSED = new Result(false, false, 0f, 0f, false);
    }

    /**
     * {@code LivingEntity.damage} for an amount that already went through the attacker's side.
     *
     * @param explosion   Blast Protection counts
     * @param breach      Breach level of the weapon (melee only)
     * @param from        where the hit came from, for the 0.4 knockback of a fresh hit (null = none)
     */
    public Result hurt(DamageSource source, float amount, boolean explosion, int breach, Vec3d from) {
        if (amount <= 0f) {
            return Result.MISSED;
        }
        boolean full;
        float applied;
        if (cooldown > 10) {
            if (amount <= lastDamage) {
                return Result.MISSED;
            }
            applied = amount - lastDamage;
            lastDamage = amount;
            full = false;
        } else {
            lastDamage = amount;
            cooldown = 20;
            applied = amount;
            full = true;
        }
        float afterArmor = afterArmor(applied, armor, toughness, breach);
        float epf = protectionEpf + (explosion ? blastEpf : 0f);
        float dealt = afterProtection(afterArmor, epf);
        float absorbed = Math.min(getAbsorptionAmount(), dealt);
        setAbsorptionAmount(getAbsorptionAmount() - absorbed);
        float healthDealt = dealt - absorbed;
        float health = getHealth() - healthDealt;

        if (full) {
            onDamaged(source); // hurt tilt, red flash, limb wobble
            if (from != null) {
                knockback(0.4, from.x - getX(), from.z - getZ());
            }
        }
        boolean popped = false;
        if (health <= 0f && !totem) {
            setHealth(0f);
            sound(SoundEvents.ENTITY_PLAYER_DEATH, 1f, 1f);
            zombie.client.combat.TotemPops.onDeath(this);
        } else if (health <= 0f) {
            popTotem();
            popped = true;
        } else {
            setHealth(health);
            if (full) {
                sound(SoundEvents.ENTITY_PLAYER_HURT, 1f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1f);
            }
        }
        return new Result(true, full, dealt, healthDealt, popped);
    }

    /** {@code LivingEntity.tryUseDeathProtector}: 1 HP, Absorption II for 5 s, Regeneration II for 45 s. */
    private void popTotem() {
        pops++;
        setHealth(1f);
        setAbsorptionAmount(8f);
        absorptionTicks = 100;
        regenTicks = 900;
        MinecraftClient mc = MinecraftClient.getInstance();
        mc.particleManager.addEmitter(this, ParticleTypes.TOTEM_OF_UNDYING, 30);
        sound(SoundEvents.ITEM_TOTEM_USE, 1f, 1f);
        zombie.client.combat.TotemPops.onPop(this);
    }

    /** {@code LivingEntity.takeKnockback}, with the knockback resistance of the worn armour. */
    public void knockback(double strength, double x, double z) {
        if (noKnockback) {
            return;
        }
        strength *= 1.0 - knockbackResistance;
        if (strength <= 0) {
            return;
        }
        while (x * x + z * z < 1.0E-5) {
            x = (random.nextDouble() - random.nextDouble()) * 0.01;
            z = (random.nextDouble() - random.nextDouble()) * 0.01;
        }
        Vec3d v = getVelocity();
        Vec3d push = new Vec3d(x, 0.0, z).normalize().multiply(strength);
        setVelocity(v.x / 2.0 - push.x, isOnGround() ? Math.min(0.4, v.y / 2.0 + strength) : v.y, v.z / 2.0 - push.z);
    }

    /** Plays at the dummy's position; {@code Entity.playSound} is silent on the client. */
    public void sound(SoundEvent sound, float volume, float pitch) {
        getEntityWorld().playSoundClient(getX(), getY(), getZ(), sound, SoundCategory.PLAYERS, volume, pitch, false);
    }

    // ------------------------------------------------------------------ damage math
    // Vanilla 1.21.11 formulas, dependency-free so they read like the game code they mirror
    // (PlayerEntity.attack, MaceItem, DamageUtil, ExplosionBehavior). Kept with the dummy after the combat
    // DamageMath helper was removed, because the training dummy applies the same vanilla math client-side.

    /** Netherite: armour, toughness and knockback resistance of a full set. */
    public static final float[] NETHERITE = {20f, 12f, 0.4f};
    public static final float[] DIAMOND = {20f, 8f, 0f};
    public static final float[] IRON = {15f, 0f, 0f};
    public static final float[] NONE = {0f, 0f, 0f};

    /** {@code PlayerEntity.getAttackCooldownDamageModifier}: 0.2 at no charge, 1.0 when fully charged. */
    public static float cooldownModifier(float progress) {
        return 0.2f + progress * progress * 0.8f;
    }

    /** Sharpness: +0.5 per level +0.5 (scaled by the attack charge by the caller). */
    public static float sharpness(int level) {
        return level > 0 ? 0.5f * level + 0.5f : 0f;
    }

    /** {@code MaceItem.shouldDealAdditionalDamage}. */
    public static boolean maceSmash(double fallDistance, boolean gliding) {
        return fallDistance > 1.5 && !gliding;
    }

    /**
     * {@code MaceItem.getBonusAttackDamage}: 4 per block for the first 3 blocks, 2 per block up to 8, then 1 per block;
     * Density adds 0.5 per level per fallen block. Added before the critical multiplier.
     */
    public static float maceBonus(double fall, int density) {
        double bonus;
        if (fall <= 3.0) {
            bonus = 4.0 * fall;
        } else if (fall <= 8.0) {
            bonus = 12.0 + 2.0 * (fall - 3.0);
        } else {
            bonus = 22.0 + (fall - 8.0);
        }
        return (float) (bonus + 0.5 * density * fall);
    }

    /** {@code DamageUtil.getDamageLeft} with Breach ({@code armor_effectiveness} -0.15 per level). */
    public static float afterArmor(float damage, float armor, float toughness, int breach) {
        if (armor <= 0f) {
            return damage;
        }
        float toughnessBase = 2f + toughness / 4f;
        float effective = clamp(armor - damage / toughnessBase, armor * 0.2f, 20f);
        float factor = effective / 25f;
        factor = clamp(factor - 0.15f * breach, 0f, 1f);
        return damage * (1f - factor);
    }

    /** {@code DamageUtil.getInflictedDamage}: enchantment protection factor, capped at 20 (80%). */
    public static float afterProtection(float damage, float epf) {
        return damage * (1f - clamp(epf, 0f, 20f) / 25f);
    }

    /** {@code ExplosionBehavior.calculateDamage}; {@code distance} is already divided by the diameter. */
    public static float explosion(double distance, float power, float exposure) {
        float diameter = power * 2f;
        double e = (1.0 - distance) * exposure;
        return (float) ((e * e + e) / 2.0 * 7.0 * diameter + 1.0);
    }

    /** {@code PlayerEntity.damage} scaling for damage that scales with difficulty (explosions). 0..3 = peaceful..hard. */
    public static float difficulty(float damage, int difficulty) {
        return switch (difficulty) {
            case 0 -> 0f;
            case 1 -> Math.min(damage / 2f + 1f, damage);
            case 3 -> damage * 3f / 2f;
            default -> damage;
        };
    }

    public static float clamp(float v, float min, float max) {
        return v < min ? min : Math.min(v, max);
    }
}
