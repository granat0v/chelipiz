package net.minecraft.component.type;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.StringHelper;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public record WrittenBookContentComponent(RawFilteredPair<String> title, String author, int generation, List<RawFilteredPair<Text>> pages, boolean resolved) implements BookContent<Text, WrittenBookContentComponent>, TooltipAppender {
	public static WrittenBookContentComponent DEFAULT;
	public static int MAX_SERIALIZED_PAGE_LENGTH;
	public static int MAX_PAGES;
	public static int MAX_TITLE_LENGTH;
	public static int MAX_GENERATION;
	public static int UNCOPIABLE_GENERATION;
	public static Codec<Text> PAGE_CODEC;
	public static Codec<List<RawFilteredPair<Text>>> PAGES_CODEC;
	public static Codec<WrittenBookContentComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, WrittenBookContentComponent> PACKET_CODEC;
	private static Codec<RawFilteredPair<Text>> createPageCodec(Codec<Text> textCodec) { throw new UnsupportedOperationException(); }
	public static Codec<List<RawFilteredPair<Text>>> createPagesCodec(Codec<Text> textCodec) { throw new UnsupportedOperationException(); }
	public WrittenBookContentComponent copy() { throw new UnsupportedOperationException(); }
	public static boolean resolveInStack(ItemStack stack, ServerCommandSource commandSource, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public WrittenBookContentComponent resolve(ServerCommandSource source, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public WrittenBookContentComponent asResolved() { throw new UnsupportedOperationException(); }
	private static Optional<RawFilteredPair<Text>> resolvePage(ServerCommandSource source, PlayerEntity player, RawFilteredPair<Text> page) { throw new UnsupportedOperationException(); }
	private static boolean exceedsSerializedLengthLimit(Text text, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public List<Text> getPages(boolean shouldFilter) { throw new UnsupportedOperationException(); }
	public WrittenBookContentComponent withPages(List<RawFilteredPair<Text>> newPages) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
