package net.minecraft.scoreboard.number;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public record StyledNumberFormat(Style style) implements NumberFormat {
	public static NumberFormatType<StyledNumberFormat> TYPE;
	public static StyledNumberFormat EMPTY;
	public static StyledNumberFormat RED;
	public static StyledNumberFormat YELLOW;
	public MutableText format(int number) { throw new UnsupportedOperationException(); }
	public NumberFormatType<StyledNumberFormat> getType() { throw new UnsupportedOperationException(); }
}
