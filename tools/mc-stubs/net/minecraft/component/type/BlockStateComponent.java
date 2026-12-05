package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.block.BeehiveBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;

public record BlockStateComponent(Map<String, String> properties) implements TooltipAppender {
	public static BlockStateComponent DEFAULT;
	public static Codec<BlockStateComponent> CODEC;
	private static PacketCodec<ByteBuf, Map<String, String>> MAP_PACKET_CODEC;
	public static PacketCodec<ByteBuf, BlockStateComponent> PACKET_CODEC;
	public <T extends Comparable<T>>BlockStateComponent with(Property<T> property, T value) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>BlockStateComponent with(Property<T> property, BlockState fromState) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>T getValue(Property<T> property) { throw new UnsupportedOperationException(); }
	public BlockState applyToState(BlockState state) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>BlockState applyToState(BlockState state, Property<T> property, String value) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
