package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceSortedSets;
import net.minecraft.component.ComponentType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.List;
import java.util.SequencedSet;

public record TooltipDisplayComponent(boolean hideTooltip, SequencedSet<ComponentType<?>> hiddenComponents) {
	private static Codec<SequencedSet<ComponentType<?>>> HIDDEN_COMPONENTS_CODEC;
	public static Codec<TooltipDisplayComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, TooltipDisplayComponent> PACKET_CODEC;
	public static TooltipDisplayComponent DEFAULT;
	public TooltipDisplayComponent with(ComponentType<?> component, boolean hidden) { throw new UnsupportedOperationException(); }
	public boolean shouldDisplay(ComponentType<?> component) { throw new UnsupportedOperationException(); }
}
