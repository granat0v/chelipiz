package net.minecraft.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface ContainerComponentModifiers {
	public static final ContainerComponentModifier<ContainerComponent> CONTAINER = null;
	public static final ContainerComponentModifier<BundleContentsComponent> BUNDLE_CONTENTS = null;
	public static final ContainerComponentModifier<ChargedProjectilesComponent> CHARGED_PROJECTILES = null;
	public static final Map<ComponentType<?>, ContainerComponentModifier<?>> TYPE_TO_MODIFIER = null;
	public static final Codec<ContainerComponentModifier<?>> MODIFIER_CODEC = null;
}
