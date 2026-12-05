package net.minecraft.predicate.entity;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class EntitySubPredicateTypes {
	public static MapCodec<LightningBoltPredicate> LIGHTNING;
	public static MapCodec<FishingHookPredicate> FISHING_HOOK;
	public static MapCodec<PlayerPredicate> PLAYER;
	public static MapCodec<SlimePredicate> SLIME;
	public static MapCodec<RaiderPredicate> RAIDER;
	public static MapCodec<SheepPredicate> SHEEP;
	private static <T extends EntitySubPredicate>MapCodec<T> register(String id, MapCodec<T> codec) { throw new UnsupportedOperationException(); }
	public static MapCodec<? extends EntitySubPredicate> getDefault(Registry<MapCodec<? extends EntitySubPredicate>> registry) { throw new UnsupportedOperationException(); }
}
