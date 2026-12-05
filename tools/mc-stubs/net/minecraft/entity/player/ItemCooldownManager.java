package net.minecraft.entity.player;

import com.google.common.collect.Maps;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UseCooldownComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import java.util.Iterator;
import java.util.Map;

public class ItemCooldownManager {
	private Map<Identifier, Entry> entries;
	private int tick;
	public boolean isCoolingDown(ItemStack stack) { throw new UnsupportedOperationException(); }
	public float getCooldownProgress(ItemStack stack, float tickProgress) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	public Identifier getGroup(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void set(ItemStack stack, int duration) { throw new UnsupportedOperationException(); }
	public void set(Identifier groupId, int duration) { throw new UnsupportedOperationException(); }
	public void remove(Identifier groupId) { throw new UnsupportedOperationException(); }
	protected void onCooldownUpdate(Identifier groupId, int duration) { throw new UnsupportedOperationException(); }
	protected void onCooldownUpdate(Identifier groupId) { throw new UnsupportedOperationException(); }
	record Entry(int startTick, int endTick) {
	}
}
