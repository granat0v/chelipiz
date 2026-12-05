package net.minecraft.advancement;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

public record Advancement(Optional<Identifier> parent, Optional<AdvancementDisplay> display, AdvancementRewards rewards, Map<String, AdvancementCriterion<?>> criteria, AdvancementRequirements requirements, boolean sendsTelemetryEvent, Optional<Text> name) {
	private static Codec<Map<String, AdvancementCriterion<?>>> CRITERIA_CODEC;
	public static Codec<Advancement> CODEC;
	public static PacketCodec<RegistryByteBuf, Advancement> PACKET_CODEC;
	private static DataResult<Advancement> validate(Advancement advancement) { throw new UnsupportedOperationException(); }
	private static Text createNameFromDisplay(AdvancementDisplay display) { throw new UnsupportedOperationException(); }
	public static Text getNameFromIdentity(AdvancementEntry identifiedAdvancement) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private static Advancement read(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public boolean isRoot() { throw new UnsupportedOperationException(); }
	public void validate(ErrorReporter errorReporter, RegistryEntryLookup.RegistryLookup lookup) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<Identifier> parentObj;
		private Optional<AdvancementDisplay> display;
		private AdvancementRewards rewards;
		private ImmutableMap.Builder<String, AdvancementCriterion<?>> criteria;
		private Optional<AdvancementRequirements> requirements;
		private AdvancementRequirements.CriterionMerger merger;
		private boolean sendsTelemetryEvent;
		public static Builder create() { throw new UnsupportedOperationException(); }
		public static Builder createUntelemetered() { throw new UnsupportedOperationException(); }
		public Builder parent(AdvancementEntry parent) { throw new UnsupportedOperationException(); }
		public Builder parent(Identifier parentId) { throw new UnsupportedOperationException(); }
		public Builder display(ItemStack icon, Text title, Text description, Identifier background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) { throw new UnsupportedOperationException(); }
		public Builder display(ItemConvertible icon, Text title, Text description, Identifier background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) { throw new UnsupportedOperationException(); }
		public Builder display(AdvancementDisplay display) { throw new UnsupportedOperationException(); }
		public Builder rewards(AdvancementRewards.Builder builder) { throw new UnsupportedOperationException(); }
		public Builder rewards(AdvancementRewards rewards) { throw new UnsupportedOperationException(); }
		public Builder criterion(String name, AdvancementCriterion<?> criterion) { throw new UnsupportedOperationException(); }
		public Builder criteriaMerger(AdvancementRequirements.CriterionMerger merger) { throw new UnsupportedOperationException(); }
		public Builder requirements(AdvancementRequirements requirements) { throw new UnsupportedOperationException(); }
		public Builder sendsTelemetryEvent() { throw new UnsupportedOperationException(); }
		public AdvancementEntry build(Identifier id) { throw new UnsupportedOperationException(); }
		public AdvancementEntry build(Consumer<AdvancementEntry> exporter, String id) { throw new UnsupportedOperationException(); }
	}
}
