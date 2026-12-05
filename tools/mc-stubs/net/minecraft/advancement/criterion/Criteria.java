package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class Criteria {
	public static Codec<Criterion<?>> CODEC;
	public static ImpossibleCriterion IMPOSSIBLE;
	public static OnKilledCriterion PLAYER_KILLED_ENTITY;
	public static OnKilledCriterion ENTITY_KILLED_PLAYER;
	public static EnterBlockCriterion ENTER_BLOCK;
	public static InventoryChangedCriterion INVENTORY_CHANGED;
	public static RecipeUnlockedCriterion RECIPE_UNLOCKED;
	public static PlayerHurtEntityCriterion PLAYER_HURT_ENTITY;
	public static EntityHurtPlayerCriterion ENTITY_HURT_PLAYER;
	public static EnchantedItemCriterion ENCHANTED_ITEM;
	public static FilledBucketCriterion FILLED_BUCKET;
	public static BrewedPotionCriterion BREWED_POTION;
	public static ConstructBeaconCriterion CONSTRUCT_BEACON;
	public static UsedEnderEyeCriterion USED_ENDER_EYE;
	public static SummonedEntityCriterion SUMMONED_ENTITY;
	public static BredAnimalsCriterion BRED_ANIMALS;
	public static TickCriterion LOCATION;
	public static TickCriterion SLEPT_IN_BED;
	public static CuredZombieVillagerCriterion CURED_ZOMBIE_VILLAGER;
	public static VillagerTradeCriterion VILLAGER_TRADE;
	public static ItemDurabilityChangedCriterion ITEM_DURABILITY_CHANGED;
	public static LevitationCriterion LEVITATION;
	public static ChangedDimensionCriterion CHANGED_DIMENSION;
	public static TickCriterion TICK;
	public static TameAnimalCriterion TAME_ANIMAL;
	public static ItemCriterion PLACED_BLOCK;
	public static ConsumeItemCriterion CONSUME_ITEM;
	public static EffectsChangedCriterion EFFECTS_CHANGED;
	public static UsedTotemCriterion USED_TOTEM;
	public static TravelCriterion NETHER_TRAVEL;
	public static FishingRodHookedCriterion FISHING_ROD_HOOKED;
	public static ChanneledLightningCriterion CHANNELED_LIGHTNING;
	public static ShotCrossbowCriterion SHOT_CROSSBOW;
	public static SpearMobsCriterion SPEAR_MOBS;
	public static KilledByArrowCriterion KILLED_BY_ARROW;
	public static TickCriterion HERO_OF_THE_VILLAGE;
	public static TickCriterion VOLUNTARY_EXILE;
	public static SlideDownBlockCriterion SLIDE_DOWN_BLOCK;
	public static BeeNestDestroyedCriterion BEE_NEST_DESTROYED;
	public static TargetHitCriterion TARGET_HIT;
	public static ItemCriterion ITEM_USED_ON_BLOCK;
	public static DefaultBlockUseCriterion DEFAULT_BLOCK_USE;
	public static AnyBlockUseCriterion ANY_BLOCK_USE;
	public static PlayerGeneratesContainerLootCriterion PLAYER_GENERATES_CONTAINER_LOOT;
	public static ThrownItemPickedUpByEntityCriterion THROWN_ITEM_PICKED_UP_BY_ENTITY;
	public static ThrownItemPickedUpByEntityCriterion THROWN_ITEM_PICKED_UP_BY_PLAYER;
	public static PlayerInteractedWithEntityCriterion PLAYER_INTERACTED_WITH_ENTITY;
	public static PlayerInteractedWithEntityCriterion PLAYER_SHEARED_EQUIPMENT;
	public static StartedRidingCriterion STARTED_RIDING;
	public static LightningStrikeCriterion LIGHTNING_STRIKE;
	public static UsingItemCriterion USING_ITEM;
	public static TravelCriterion FALL_FROM_HEIGHT;
	public static TravelCriterion RIDE_ENTITY_IN_LAVA;
	public static OnKilledCriterion KILL_MOB_NEAR_SCULK_CATALYST;
	public static ItemCriterion ALLAY_DROP_ITEM_ON_BLOCK;
	public static TickCriterion AVOID_VIBRATION;
	public static RecipeCraftedCriterion RECIPE_CRAFTED;
	public static RecipeCraftedCriterion CRAFTER_RECIPE_CRAFTED;
	public static FallAfterExplosionCriterion FALL_AFTER_EXPLOSION;
	public static <T extends Criterion<?>>T register(String id, T criterion) { throw new UnsupportedOperationException(); }
	public static Criterion<?> getDefault(Registry<Criterion<?>> registry) { throw new UnsupportedOperationException(); }
}
