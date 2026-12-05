package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapDecorationType;
import net.minecraft.item.map.MapDecorationTypes;
import net.minecraft.item.map.MapState;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.gen.structure.Structure;
import java.util.List;
import java.util.Set;

public class ExplorationMapLootFunction extends ConditionalLootFunction {
	public static TagKey<Structure> DEFAULT_DESTINATION;
	public static RegistryEntry<MapDecorationType> DEFAULT_DECORATION;
	public static byte DEFAULT_ZOOM;
	public static int DEFAULT_SEARCH_RADIUS;
	public static boolean DEFAULT_SKIP_EXISTING_CHUNKS;
	public static MapCodec<ExplorationMapLootFunction> CODEC;
	private TagKey<Structure> destination;
	private RegistryEntry<MapDecorationType> decoration;
	private byte zoom;
	private int searchRadius;
	private boolean skipExistingChunks;
	public ExplorationMapLootFunction(List<LootCondition> conditions, TagKey<Structure> destination, RegistryEntry<MapDecorationType> decoration, byte zoom, int searchRadius, boolean skipExistingChunks) { throw new UnsupportedOperationException(); }
	public LootFunctionType<ExplorationMapLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private TagKey<Structure> destination;
		private RegistryEntry<MapDecorationType> decoration;
		private byte zoom;
		private int searchRadius;
		private boolean skipExistingChunks;
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder withDestination(TagKey<Structure> destination) { throw new UnsupportedOperationException(); }
		public Builder withDecoration(RegistryEntry<MapDecorationType> decoration) { throw new UnsupportedOperationException(); }
		public Builder withZoom(byte zoom) { throw new UnsupportedOperationException(); }
		public Builder searchRadius(int searchRadius) { throw new UnsupportedOperationException(); }
		public Builder withSkipExistingChunks(boolean skipExistingChunks) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
	}
	public ExplorationMapLootFunction() {}
}
