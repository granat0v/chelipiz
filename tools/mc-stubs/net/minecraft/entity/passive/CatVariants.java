package net.minecraft.entity.passive;

import net.minecraft.entity.VariantSelectorProvider;
import net.minecraft.entity.spawn.MoonBrightnessSpawnCondition;
import net.minecraft.entity.spawn.SpawnConditionSelectors;
import net.minecraft.entity.spawn.StructureSpawnCondition;
import net.minecraft.predicate.NumberRange;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.Structure;
import java.util.List;

public interface CatVariants {
	public static final RegistryKey<CatVariant> TABBY = null;
	public static final RegistryKey<CatVariant> BLACK = null;
	public static final RegistryKey<CatVariant> RED = null;
	public static final RegistryKey<CatVariant> SIAMESE = null;
	public static final RegistryKey<CatVariant> BRITISH_SHORTHAIR = null;
	public static final RegistryKey<CatVariant> CALICO = null;
	public static final RegistryKey<CatVariant> PERSIAN = null;
	public static final RegistryKey<CatVariant> RAGDOLL = null;
	public static final RegistryKey<CatVariant> WHITE = null;
	public static final RegistryKey<CatVariant> JELLIE = null;
	public static final RegistryKey<CatVariant> ALL_BLACK = null;
	static void bootstrap(Registerable<CatVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<CatVariant> registry, RegistryKey<CatVariant> key, String assetId) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<CatVariant> registry, RegistryKey<CatVariant> key, String assetId, SpawnConditionSelectors spawnConditions) { throw new UnsupportedOperationException(); }
	private static RegistryKey<CatVariant> of(String id) { throw new UnsupportedOperationException(); }
}
