package net.minecraft.component.type;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.predicate.BlockPredicate;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Formatting;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class BlockPredicatesComponent {
	private static Logger LOGGER;
	public static Codec<BlockPredicatesComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, BlockPredicatesComponent> PACKET_CODEC;
	public static Text CAN_BREAK_TEXT;
	public static Text CAN_PLACE_TEXT;
	private static Text CAN_USE_UNKNOWN_TEXT;
	private List<BlockPredicate> predicates;
	private List<Text> tooltipText;
	private CachedBlockPosition cachedPos;
	private boolean lastResult;
	private boolean nbtAware;
	public BlockPredicatesComponent(List<BlockPredicate> predicates) { throw new UnsupportedOperationException(); }
	private static boolean canUseCache(CachedBlockPosition pos, CachedBlockPosition cachedPos, boolean nbtAware) { throw new UnsupportedOperationException(); }
	private static NbtCompound getNbt(BlockEntity blockEntity, DynamicRegistryManager registries, ErrorReporter errorReporter) { throw new UnsupportedOperationException(); }
	public boolean check(CachedBlockPosition pos) { throw new UnsupportedOperationException(); }
	private List<Text> getOrCreateTooltipText() { throw new UnsupportedOperationException(); }
	public void addTooltips(Consumer<Text> adder) { throw new UnsupportedOperationException(); }
	private static List<Text> createTooltipText(List<BlockPredicate> blockPredicates) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public BlockPredicatesComponent() {}
}
