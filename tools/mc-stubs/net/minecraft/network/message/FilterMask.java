package net.minecraft.network.message;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;
import java.util.function.Supplier;

public class FilterMask {
	public static Codec<FilterMask> CODEC;
	public static FilterMask FULLY_FILTERED;
	public static FilterMask PASS_THROUGH;
	public static Style FILTERED_STYLE;
	static MapCodec<FilterMask> PASS_THROUGH_CODEC;
	static MapCodec<FilterMask> FULLY_FILTERED_CODEC;
	static MapCodec<FilterMask> PARTIALLY_FILTERED_CODEC;
	private static char FILTERED_CHAR;
	private BitSet mask;
	private FilterStatus status;
	public FilterMask(BitSet mask, FilterStatus status) { throw new UnsupportedOperationException(); }
	public FilterMask(BitSet mask) { throw new UnsupportedOperationException(); }
	public FilterMask(int length) { throw new UnsupportedOperationException(); }
	private FilterStatus getStatus() { throw new UnsupportedOperationException(); }
	private BitSet getMask() { throw new UnsupportedOperationException(); }
	public static FilterMask readMask(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static void writeMask(PacketByteBuf buf, FilterMask mask) { throw new UnsupportedOperationException(); }
	public void markFiltered(int index) { throw new UnsupportedOperationException(); }
	public String filter(String raw) { throw new UnsupportedOperationException(); }
	public Text getFilteredText(String message) { throw new UnsupportedOperationException(); }
	public boolean isPassThrough() { throw new UnsupportedOperationException(); }
	public boolean isFullyFiltered() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	enum FilterStatus implements StringIdentifiable {
		PASS_THROUGH, FULLY_FILTERED, PARTIALLY_FILTERED;
		FilterStatus() {}
		private String id;
		private Supplier<MapCodec<FilterMask>> codecSupplier;
		FilterStatus(String id, Supplier<MapCodec<FilterMask>> codecSupplier) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		private MapCodec<FilterMask> getCodec() { throw new UnsupportedOperationException(); }
	}
	public FilterMask() {}
}
