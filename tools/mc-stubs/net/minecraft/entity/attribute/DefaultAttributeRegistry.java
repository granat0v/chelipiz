package net.minecraft.entity.attribute;

import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import java.util.Map;

public class DefaultAttributeRegistry {
	private static Logger LOGGER;
	private static Map<EntityType<? extends LivingEntity>, DefaultAttributeContainer> DEFAULT_ATTRIBUTE_REGISTRY;
	public static DefaultAttributeContainer get(EntityType<? extends LivingEntity> type) { throw new UnsupportedOperationException(); }
	public static boolean hasDefinitionFor(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public static void checkMissing() { throw new UnsupportedOperationException(); }
}
