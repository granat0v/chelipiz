package net.minecraft.scoreboard.number;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class BlankNumberFormat implements NumberFormat {
	public static BlankNumberFormat INSTANCE;
	public static NumberFormatType<BlankNumberFormat> TYPE;
	public BlankNumberFormat() { throw new UnsupportedOperationException(); }
	public MutableText format(int number) { throw new UnsupportedOperationException(); }
	public NumberFormatType<BlankNumberFormat> getType() { throw new UnsupportedOperationException(); }
}
