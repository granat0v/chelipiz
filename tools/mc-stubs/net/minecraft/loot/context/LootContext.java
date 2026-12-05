package net.minecraft.loot.context;

import com.google.common.collect.Sets;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootDataType;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

public class LootContext {
	private LootWorldContext worldContext;
	private Random random;
	private RegistryEntryLookup.RegistryLookup lookup;
	private Set<LootContext.Entry<?>> activeEntries;
	public LootContext(LootWorldContext worldContext, Random random, RegistryEntryLookup.RegistryLookup lookup) { throw new UnsupportedOperationException(); }
	public boolean hasParameter(ContextParameter<?> parameter) { throw new UnsupportedOperationException(); }
	public <T>T getOrThrow(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
	public <T>T get(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
	public void drop(Identifier id, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public boolean isActive(LootContext.Entry<?> entry) { throw new UnsupportedOperationException(); }
	public boolean markActive(LootContext.Entry<?> entry) { throw new UnsupportedOperationException(); }
	public void markInactive(LootContext.Entry<?> entry) { throw new UnsupportedOperationException(); }
	public RegistryEntryLookup.RegistryLookup getLookup() { throw new UnsupportedOperationException(); }
	public Random getRandom() { throw new UnsupportedOperationException(); }
	public float getLuck() { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
	public static LootContext.Entry<LootTable> table(LootTable table) { throw new UnsupportedOperationException(); }
	public static LootContext.Entry<LootCondition> predicate(LootCondition predicate) { throw new UnsupportedOperationException(); }
	public static LootContext.Entry<LootFunction> itemModifier(LootFunction itemModifier) { throw new UnsupportedOperationException(); }
	public enum BlockEntityReference implements StringIdentifiable, LootEntityValueSource.ContextBased<BlockEntity> {
		BLOCK_ENTITY;
		BlockEntityReference() {}
		private String id;
		private ContextParameter<? extends BlockEntity> parameter;
		BlockEntityReference(String id, ContextParameter<? extends BlockEntity> parameter) { throw new UnsupportedOperationException(); }
		public ContextParameter<? extends BlockEntity> contextParam() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public static class Builder {
		private LootWorldContext worldContext;
		private Random random;
		public Builder(LootWorldContext worldContext) { throw new UnsupportedOperationException(); }
		public LootContext.Builder random(long seed) { throw new UnsupportedOperationException(); }
		public LootContext.Builder random(Random random) { throw new UnsupportedOperationException(); }
		public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
		public LootContext build(Optional<Identifier> randomId) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public enum EntityReference implements StringIdentifiable, LootEntityValueSource.ContextBased<Entity> {
		THIS, ATTACKER, DIRECT_ATTACKER, ATTACKING_PLAYER, TARGET_ENTITY, INTERACTING_ENTITY;
		EntityReference() {}
		public static StringIdentifiable.EnumCodec<LootContext.EntityReference> CODEC;
		private String type;
		private ContextParameter<? extends Entity> parameter;
		EntityReference(String type, ContextParameter<? extends Entity> parameter) { throw new UnsupportedOperationException(); }
		public ContextParameter<? extends Entity> contextParam() { throw new UnsupportedOperationException(); }
		public static LootContext.EntityReference fromString(String type) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public record Entry<T>(LootDataType<T> type, T value) {
	}
	public enum ItemStackReference implements StringIdentifiable, LootEntityValueSource.ContextBased<ItemStack> {
		TOOL;
		ItemStackReference() {}
		private String id;
		private ContextParameter<? extends ItemStack> parameter;
		ItemStackReference(String id, ContextParameter<? extends ItemStack> parameter) { throw new UnsupportedOperationException(); }
		public ContextParameter<? extends ItemStack> contextParam() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public LootContext() {}
}
