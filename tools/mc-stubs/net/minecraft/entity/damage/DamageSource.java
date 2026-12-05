package net.minecraft.entity.damage;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class DamageSource {
	private RegistryEntry<DamageType> type;
	private Entity attacker;
	private Entity source;
	private Vec3d position;
	public DamageSource(RegistryEntry<DamageType> type, Entity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource(RegistryEntry<DamageType> type, Vec3d position) { throw new UnsupportedOperationException(); }
	public DamageSource(RegistryEntry<DamageType> type, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource(RegistryEntry<DamageType> type) { throw new UnsupportedOperationException(); }
	public DamageSource(RegistryEntry<DamageType> type, Entity source, Entity attacker, Vec3d position) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public float getExhaustion() { throw new UnsupportedOperationException(); }
	public boolean isDirect() { throw new UnsupportedOperationException(); }
	public Entity getSource() { throw new UnsupportedOperationException(); }
	public Entity getAttacker() { throw new UnsupportedOperationException(); }
	public ItemStack getWeaponStack() { throw new UnsupportedOperationException(); }
	public Text getDeathMessage(LivingEntity killed) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public boolean isScaledWithDifficulty() { throw new UnsupportedOperationException(); }
	public boolean isSourceCreativePlayer() { throw new UnsupportedOperationException(); }
	public Vec3d getPosition() { throw new UnsupportedOperationException(); }
	public Vec3d getStoredPosition() { throw new UnsupportedOperationException(); }
	public boolean isIn(TagKey<DamageType> tag) { throw new UnsupportedOperationException(); }
	public boolean isOf(RegistryKey<DamageType> typeKey) { throw new UnsupportedOperationException(); }
	public DamageType getType() { throw new UnsupportedOperationException(); }
	public RegistryEntry<DamageType> getTypeRegistryEntry() { throw new UnsupportedOperationException(); }
	public DamageSource() {}
}
