package net.minecraft.entity.damage;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DamageTracker {
	public static int DAMAGE_COOLDOWN;
	public static int ATTACK_DAMAGE_COOLDOWN;
	private static Style INTENTIONAL_GAME_DESIGN_LINK_STYLE;
	private List<DamageRecord> recentDamage;
	private LivingEntity entity;
	private int ageOnLastDamage;
	private int ageOnLastAttacked;
	private int ageOnLastUpdate;
	private boolean recentlyAttacked;
	private boolean hasDamage;
	public DamageTracker(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void onDamage(DamageSource damageSource, float damage) { throw new UnsupportedOperationException(); }
	public Text getDeathMessage() { throw new UnsupportedOperationException(); }
	public int getTimeSinceLastAttack() { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	private Text getFallDeathMessage(DamageRecord damageRecord, Entity attacker) { throw new UnsupportedOperationException(); }
	private Text getAttackedFallDeathMessage(Entity attacker, Text attackerDisplayName, String itemDeathKey, String deathKey) { throw new UnsupportedOperationException(); }
	private DamageRecord getBiggestFall() { throw new UnsupportedOperationException(); }
	private static boolean isAttackerLiving(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private static Text getDisplayName(Entity entity) { throw new UnsupportedOperationException(); }
	public DamageTracker() {}
}
