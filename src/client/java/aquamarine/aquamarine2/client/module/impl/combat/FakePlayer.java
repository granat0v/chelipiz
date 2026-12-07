package aquamarine.aquamarine2.client.module.impl.combat;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.impl.combat.fake.DamageMath;
import aquamarine.aquamarine2.client.module.impl.combat.fake.FakePlayerEntity;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.StringSetting;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Unit;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.explosion.ExplosionImpl;

import java.util.Locale;
import java.util.Optional;

/**
 * A training dummy that exists only on this client: spawned where the player stands, it walks after them (or stays),
 * wears unbreakable netherite and always has a totem. Hits on it never reach the server; they are worked out here with
 * the vanilla formulas instead: attack charge, critical hits, Sharpness, sweeping, the mace smash with Density and
 * Breach, armour and toughness, Protection, the hurt cooldown, absorption. Explosions the server reports (crystals,
 * anchors, TNT) hurt it with the vanilla exposure and difficulty scaling.
 */
public final class FakePlayer extends Module {
    private static FakePlayer instance;

    private final ModeSetting movement = add(new ModeSetting("Movement", "Follow", "Follow", "Stand")
            .describe("Follow walks after you and keeps its distance, Stand stays where it was spawned"));
    private final NumberSetting distance = add(new NumberSetting("Distance", 3.0, 1.0, 8.0, 0.5)
            .suffix(" bl").visibleWhen(() -> movement.is("Follow")));
    private final ModeSetting armor = add(new ModeSetting("Armor", "Netherite", "Netherite", "Diamond", "Iron", "None")
            .describe("Unbreakable armour worn by the dummy").onChange(v -> refreshArmor()));
    private final NumberSetting protection = add(new NumberSetting("Protection", 4.0, 0.0, 4.0, 1.0)
            .describe("Protection level on every armour piece").visibleWhen(() -> !armor.is("None"))
            .onChange(v -> refreshArmor()));
    private final BoolSetting blastLeggings = add(new BoolSetting("Blast leggings", false)
            .describe("Leggings with Blast Protection instead of Protection").visibleWhen(() -> !armor.is("None"))
            .onChange(v -> refreshArmor()));
    private final StringSetting name = add(new StringSetting("Name", "FakePlayer")
            .editable(16, cp -> cp < 128 && (Character.isLetterOrDigit(cp) || cp == '_')).notEmpty()
            .describe("The dummy's name above its head and in messages")
            .onChange(v -> respawnLater = true));
    private final BoolSetting totem = add(new BoolSetting("Totem", true)
            .describe("The dummy holds a totem and pops it instead of dying. Off: it dies and comes back in a moment")
            .onChange(v -> refreshArmor()));
    private final BoolSetting noKnockback = add(new BoolSetting("No knockback", false)
            .describe("Hits no longer push the dummy back"));
    private final BoolSetting copySkin = add(new BoolSetting("Copy skin", true)
            .describe("Wear your skin instead of the default one"));
    private final BoolSetting hitInfo = add(new BoolSetting("Hit info", true)
            .describe("Damage, health and totems of every hit above the hotbar"));
    private final BoolSetting autoHeal = add(new BoolSetting("Auto heal", false)
            .describe("Back to full health three seconds after the last hit"));

    private FakePlayerEntity dummy;
    private ClientWorld spawnedIn;
    private int sinceHit;
    private boolean respawnLater;
    private int deadTicks;

    public FakePlayer() {
        super("FakePlayer", "A training dummy that takes hits the way a real player would", Category.COMBAT);
        instance = this;
    }

    @Override
    public String getSuffix() {
        return movement.get();
    }

    @Override
    protected void onEnable() {
        spawn();
    }

    @Override
    protected void onDisable() {
        despawn();
    }

    /** The dummy if it is in the current world. */
    public static FakePlayerEntity dummy() {
        FakePlayer self = instance;
        if (self == null || !self.isEnabled() || self.dummy == null || self.dummy.isRemoved()) {
            return null;
        }
        return self.dummy;
    }

    public static boolean isDummy(Entity entity) {
        return entity instanceof FakePlayerEntity && entity == dummy();
    }

    private void spawn() {
        despawn();
        if (mc.world == null || mc.player == null) {
            return;
        }
        FakePlayerEntity entity = new FakePlayerEntity(mc.world, name.get());
        entity.copyModelParts(mc.player);
        entity.refreshPositionAndAngles(mc.player.getX(), mc.player.getY(), mc.player.getZ(), mc.player.getYaw(), 0f);
        entity.setHeadYaw(mc.player.getYaw());
        entity.setBodyYaw(mc.player.getYaw());
        equip(entity);
        entity.heal();
        mc.world.addEntity(entity);
        dummy = entity;
        spawnedIn = mc.world;
        sinceHit = 0;
    }

    private void despawn() {
        if (dummy != null && spawnedIn != null && spawnedIn == mc.world) {
            mc.world.removeEntity(dummy.getId(), Entity.RemovalReason.DISCARDED);
        }
        dummy = null;
        spawnedIn = null;
    }

    private void equip(FakePlayerEntity entity) {
        Item[] set = switch (armor.get()) {
            case "Diamond" -> new Item[]{Items.DIAMOND_HELMET, Items.DIAMOND_CHESTPLATE, Items.DIAMOND_LEGGINGS,
                    Items.DIAMOND_BOOTS};
            case "Iron" -> new Item[]{Items.IRON_HELMET, Items.IRON_CHESTPLATE, Items.IRON_LEGGINGS, Items.IRON_BOOTS};
            case "None" -> null;
            default -> new Item[]{Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE, Items.NETHERITE_LEGGINGS,
                    Items.NETHERITE_BOOTS};
        };
        float[] stats = switch (armor.get()) {
            case "Diamond" -> DamageMath.DIAMOND;
            case "Iron" -> DamageMath.IRON;
            case "None" -> DamageMath.NONE;
            default -> DamageMath.NETHERITE;
        };
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int level = set == null ? 0 : (int) Math.round(protection.get());
        int protectionPieces = 0;
        int blastPieces = 0;
        for (int i = 0; i < slots.length; i++) {
            if (set == null) {
                entity.equipStack(slots[i], ItemStack.EMPTY);
                continue;
            }
            ItemStack stack = new ItemStack(set[i]);
            stack.set(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE);
            boolean blast = blastLeggings.isEnabled() && slots[i] == EquipmentSlot.LEGS;
            if (level > 0) {
                enchant(stack, blast ? Enchantments.BLAST_PROTECTION : Enchantments.PROTECTION, level);
                if (blast) {
                    blastPieces++;
                } else {
                    protectionPieces++;
                }
            }
            entity.equipStack(slots[i], stack);
        }
        entity.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
        entity.equipStack(EquipmentSlot.OFFHAND, totem.isEnabled() ? new ItemStack(Items.TOTEM_OF_UNDYING) : ItemStack.EMPTY);
        entity.totem = totem.isEnabled();
        entity.armor = stats[0];
        entity.toughness = stats[1];
        entity.knockbackResistance = stats[2];
        // Protection: 1 point per level for everything; Blast Protection: 2 points per level for explosions
        entity.protectionEpf = protectionPieces * level;
        entity.blastEpf = blastPieces * level * 2f;
        entity.explosionKnockbackResistance = Math.min(1f, blastPieces * level * 0.15f);
    }

    private void enchant(ItemStack stack, RegistryKey<Enchantment> key, int level) {
        if (mc.world == null) {
            return;
        }
        Optional<RegistryEntry.Reference<Enchantment>> entry =
                mc.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOptional(key);
        entry.ifPresent(e -> stack.addEnchantment(e, level));
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) {
            return;
        }
        if (respawnLater) {
            respawnLater = false;
            spawn(); // a new name needs a new profile
            return;
        }
        if (dummy != null && spawnedIn == mc.world && dummy.isDead()) {
            // died without a totem: lie there for the death animation, then come back
            if (++deadTicks > 50) {
                deadTicks = 0;
                spawn();
            }
            return;
        }
        deadTicks = 0;
        if (dummy == null || spawnedIn != mc.world || dummy.isRemoved()) {
            spawn(); // a new world or dimension: bring the dummy along
            return;
        }
        dummy.noKnockback = noKnockback.isEnabled();
        dummy.copySkin = copySkin.isEnabled();
        double far = dummy.squaredDistanceTo(mc.player);
        if (far > 64 * 64) {
            // teleported away: put it back next to the player instead of making it run there
            dummy.refreshPositionAndAngles(mc.player.getX(), mc.player.getY(), mc.player.getZ(), dummy.getYaw(), 0f);
            dummy.setVelocity(Vec3d.ZERO);
        }
        dummy.keepDistance = distance.get();
        dummy.followTarget = movement.is("Follow") ? new Vec3d(mc.player.getX(), mc.player.getY(), mc.player.getZ())
                : null;
        if (movement.is("Follow") || far < 16 * 16) {
            dummy.lookAt(mc.player.getEyePos());
        }
        sinceHit++;
        if (autoHeal.isEnabled() && sinceHit == 60) {
            dummy.heal();
        }
    }

    /** Re-dresses the dummy after the armour settings change. */
    private void refreshArmor() {
        if (dummy != null) {
            equip(dummy);
        }
    }

    // ------------------------------------------------------------------ melee

    /**
     * Called instead of {@code ClientPlayerInteractionManager.attackEntity} when the target is the dummy: nothing goes
     * to the server. Mirrors {@code PlayerEntity.attack}.
     */
    public static boolean attack(PlayerEntity player, Entity target) {
        FakePlayer self = instance;
        if (self == null || !isDummy(target) || player != mc.player) {
            return false;
        }
        self.melee(player, self.dummy);
        player.resetTicksSince();
        return true;
    }

    private void melee(PlayerEntity player, FakePlayerEntity target) {
        if (player.isSpectator()) {
            return;
        }
        ItemStack weapon = player.getMainHandStack();
        float charge = player.getAttackCooldownProgress(0.5f);
        float base = attackDamage(player, weapon);
        float enchant = charge * DamageMath.sharpness(level(weapon, Enchantments.SHARPNESS));
        float damage = base * DamageMath.cooldownModifier(charge);
        if (damage <= 0f && enchant <= 0f) {
            return;
        }
        boolean strong = charge > 0.9f;
        boolean sprintHit = player.isSprinting() && strong;
        if (sprintHit) {
            target.sound(SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK, 1f, 1f);
        }
        boolean smash = weapon.getItem() instanceof MaceItem
                && DamageMath.maceSmash(player.fallDistance, player.isGliding());
        if (smash) {
            damage += DamageMath.maceBonus(player.fallDistance, level(weapon, Enchantments.DENSITY));
        }
        boolean crit = strong && player.fallDistance > 0 && !player.isOnGround() && !player.isClimbing()
                && !player.isTouchingWater() && !player.hasStatusEffect(StatusEffects.BLINDNESS)
                && !player.hasVehicle() && !player.isSprinting();
        if (crit) {
            damage *= 1.5f;
        }
        float total = damage + enchant;
        boolean sweep = false;
        if (strong && !crit && !sprintHit && player.isOnGround() && weapon.isIn(ItemTags.SWORDS)) {
            double speed = player.getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * 2.5;
            sweep = player.getVelocity().horizontalLengthSquared() < speed * speed;
        }
        float healthBefore = target.getHealth();
        FakePlayerEntity.Result result = target.hurt(mc.world.getDamageSources().playerAttack(player), total, false,
                level(weapon, Enchantments.BREACH),
                new Vec3d(player.getX(), player.getY(), player.getZ()));
        if (!result.landed()) {
            target.sound(SoundEvents.ENTITY_PLAYER_ATTACK_NODAMAGE, 1f, 1f);
            report(result, total, crit, smash, sweep, false);
            return;
        }
        // PlayerEntity.knockbackTarget: the Knockback enchantment (half a block per level) and the sprint bonus
        float knock = level(weapon, Enchantments.KNOCKBACK) / 2f + (sprintHit ? 0.5f : 0f);
        if (knock > 0f) {
            float yaw = player.getYaw() * ((float) Math.PI / 180f);
            target.knockback(knock, MathHelper.sin(yaw), -MathHelper.cos(yaw));
            player.setVelocity(player.getVelocity().multiply(0.6, 1.0, 0.6));
            player.setSprinting(false);
        }
        if (sweep) {
            target.sound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 1f);
            float yaw = player.getYaw() * ((float) Math.PI / 180f);
            mc.world.addParticleClient(ParticleTypes.SWEEP_ATTACK, player.getX() - MathHelper.sin(yaw),
                    player.getBodyY(0.5), player.getZ() + MathHelper.cos(yaw), 0.0, 0.0, 0.0);
        }
        if (crit) {
            target.sound(SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, 1f, 1f);
            mc.particleManager.addEmitter(target, ParticleTypes.CRIT);
        }
        if (!crit && !sweep) {
            target.sound(strong ? SoundEvents.ENTITY_PLAYER_ATTACK_STRONG : SoundEvents.ENTITY_PLAYER_ATTACK_WEAK,
                    1f, 1f);
        }
        if (enchant > 0f) {
            mc.particleManager.addEmitter(target, ParticleTypes.ENCHANTED_HIT);
        }
        if (smash) {
            target.sound(target.isOnGround()
                    ? player.fallDistance > 5.0 ? SoundEvents.ITEM_MACE_SMASH_GROUND_HEAVY : SoundEvents.ITEM_MACE_SMASH_GROUND
                    : SoundEvents.ITEM_MACE_SMASH_AIR, 1f, 1f);
        }
        // PlayerEntity.handleAttackDamage: hearts for health lost beyond one heart
        float lost = healthBefore - (result.popped() ? 0f : target.getHealth());
        if (lost > 2f) {
            int count = (int) (lost * 0.5);
            for (int i = 0; i < count; i++) {
                mc.world.addParticleClient(ParticleTypes.DAMAGE_INDICATOR,
                        target.getX() + (target.getRandom().nextDouble() - 0.5) * 0.4, target.getBodyY(0.5),
                        target.getZ() + (target.getRandom().nextDouble() - 0.5) * 0.4, 0.0, 0.1, 0.0);
            }
        }
        sinceHit = 0;
        report(result, total, crit, smash, sweep, false);
    }

    /**
     * The attack damage attribute as the server computes it: the client does not sync it, so the held item's modifiers
     * and Strength / Weakness are applied here.
     */
    private static float attackDamage(PlayerEntity player, ItemStack weapon) {
        double base = player.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE);
        double[] add = {0.0}, multBase = {0.0}, multTotal = {1.0};
        weapon.applyAttributeModifiers(EquipmentSlot.MAINHAND, (attribute, modifier) -> {
            if (!attribute.equals(EntityAttributes.ATTACK_DAMAGE)) {
                return;
            }
            switch (modifier.operation()) {
                case ADD_VALUE -> add[0] += modifier.value();
                case ADD_MULTIPLIED_BASE -> multBase[0] += modifier.value();
                case ADD_MULTIPLIED_TOTAL -> multTotal[0] *= 1.0 + modifier.value();
            }
        });
        StatusEffectInstance strength = player.getStatusEffect(StatusEffects.STRENGTH);
        if (strength != null) {
            add[0] += 3.0 * (strength.getAmplifier() + 1);
        }
        StatusEffectInstance weakness = player.getStatusEffect(StatusEffects.WEAKNESS);
        if (weakness != null) {
            add[0] -= 4.0 * (weakness.getAmplifier() + 1);
        }
        double value = base + add[0];
        value += value * multBase[0];
        value *= multTotal[0];
        return (float) MathHelper.clamp(value, 0.0, 2048.0);
    }

    private static int level(ItemStack stack, RegistryKey<Enchantment> key) {
        for (var entry : stack.getEnchantments().getEnchantmentEntries()) {
            if (entry.getKey().matchesKey(key)) {
                return entry.getIntValue();
            }
        }
        return 0;
    }

    // ------------------------------------------------------------------ explosions

    /** Server explosion packet (end crystal, respawn anchor, TNT, bed): {@code ExplosionImpl.damageEntities}. */
    public static void onExplosion(Vec3d center, float power) {
        FakePlayer self = instance;
        FakePlayerEntity target = dummy();
        if (self == null || target == null || mc.world == null || power < 1.0E-5f) {
            return;
        }
        double diameter = power * 2.0;
        double dist = Math.sqrt(target.squaredDistanceTo(center)) / diameter;
        if (dist > 1.0) {
            return;
        }
        float exposure = ExplosionImpl.calculateReceivedDamage(center, target);
        float raw = DamageMath.explosion(dist, power, exposure);
        float scaled = DamageMath.difficulty(raw, mc.world.getDifficulty().getId());
        FakePlayerEntity.Result result = target.hurt(mc.world.getDamageSources().generic(), scaled, true, 0, center);
        double strength = (1.0 - dist) * exposure * (1.0 - target.explosionKnockbackResistance);
        Vec3d dir = target.getEyePos().subtract(center).normalize();
        target.addVelocity(dir.multiply(strength));
        if (result.landed()) {
            self.sinceHit = 0;
        }
        self.report(result, scaled, false, false, false, true);
    }

    // ------------------------------------------------------------------ readout

    private void report(FakePlayerEntity.Result result, float raw, boolean crit, boolean smash, boolean sweep,
                        boolean explosion) {
        if (!hitInfo.isEnabled() || mc.inGameHud == null || dummy == null) {
            return;
        }
        MutableText text = Text.empty();
        if (result.landed()) {
            text.append(Text.literal("-" + fmt(result.dealt())).formatted(Formatting.RED));
            text.append(Text.literal(" (" + fmt(raw) + ")").formatted(Formatting.DARK_GRAY));
        } else if (raw <= 0f) {
            // e.g. explosions on Peaceful scale to zero: nothing to block, say so instead of blaming the cooldown
            text.append(Text.literal(Lang.t("No damage")).formatted(Formatting.GRAY));
        } else {
            text.append(Text.literal(Lang.t("Blocked by hurt cooldown")).formatted(Formatting.GRAY));
        }
        StringBuilder tags = new StringBuilder();
        if (explosion) {
            tags.append(" · ").append(Lang.t("explosion"));
        }
        if (smash) {
            tags.append(" · ").append(Lang.t("smash"));
        }
        if (crit) {
            tags.append(" · ").append(Lang.t("crit"));
        }
        if (sweep) {
            tags.append(" · ").append(Lang.t("sweep"));
        }
        if (result.landed() && !result.full()) {
            tags.append(" · ").append(Lang.t("partial"));
        }
        text.append(Text.literal(tags.toString()).formatted(Formatting.GRAY));
        text.append(Text.literal("  " + fmt(dummy.getHealth()) + " ❤").formatted(Formatting.WHITE));
        if (dummy.getAbsorptionAmount() > 0f) {
            text.append(Text.literal(" +" + fmt(dummy.getAbsorptionAmount())).formatted(Formatting.GOLD));
        }
        if (dummy.pops() > 0) {
            text.append(Text.literal("  " + Lang.plural(dummy.pops(), "pop", "pops"))
                    .formatted(result.popped() ? Formatting.YELLOW : Formatting.GRAY));
        }
        mc.inGameHud.setOverlayMessage(text, false);
    }

    private static String fmt(float v) {
        return String.format(Locale.ROOT, "%.2f", v);
    }
}
