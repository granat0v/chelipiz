package net.minecraft.scoreboard.number;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public record FixedNumberFormat(Text text) implements NumberFormat {
	public static NumberFormatType<FixedNumberFormat> TYPE;
	public MutableText format(int number) { throw new UnsupportedOperationException(); }
	public NumberFormatType<FixedNumberFormat> getType() { throw new UnsupportedOperationException(); }
}
