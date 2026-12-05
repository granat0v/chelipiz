package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.mob.ZombieNautilusVariant;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class NautilusEntityRenderState extends LivingEntityRenderState {
	public ItemStack saddleStack;
	public ItemStack armorStack;
	public ZombieNautilusVariant variant;
}
