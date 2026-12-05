package net.minecraft.loot.provider.nbt;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootEntityValueSource;
import net.minecraft.nbt.NbtElement;
import net.minecraft.predicate.NbtPredicate;
import net.minecraft.util.context.ContextParameter;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public class ContextLootNbtProvider implements LootNbtProvider {
	private static Codec<LootEntityValueSource<NbtElement>> TARGET_CODEC;
	public static MapCodec<ContextLootNbtProvider> CODEC;
	public static Codec<ContextLootNbtProvider> INLINE_CODEC;
	private LootEntityValueSource<NbtElement> target;
	public ContextLootNbtProvider(LootEntityValueSource<NbtElement> target) { throw new UnsupportedOperationException(); }
	public LootNbtProviderType getType() { throw new UnsupportedOperationException(); }
	public NbtElement getNbt(LootContext context) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getRequiredParameters() { throw new UnsupportedOperationException(); }
	public static LootNbtProvider fromTarget(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
	record BlockEntityTarget(ContextParameter<? extends BlockEntity> contextParam) implements LootEntityValueSource.ContextComponentBased<BlockEntity, NbtElement> {
		public NbtElement get(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	}
	record EntityTarget(ContextParameter<? extends Entity> contextParam) implements LootEntityValueSource.ContextComponentBased<Entity, NbtElement> {
		public NbtElement get(Entity entity) { throw new UnsupportedOperationException(); }
	}
	public ContextLootNbtProvider() {}
}
