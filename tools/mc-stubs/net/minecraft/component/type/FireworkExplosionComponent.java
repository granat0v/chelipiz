package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public record FireworkExplosionComponent(FireworkExplosionComponent.Type shape, IntList colors, IntList fadeColors, boolean hasTrail, boolean hasTwinkle) implements TooltipAppender {
	public static FireworkExplosionComponent DEFAULT;
	public static Codec<IntList> COLORS_CODEC;
	public static Codec<FireworkExplosionComponent> CODEC;
	private static PacketCodec<ByteBuf, IntList> COLORS_PACKET_CODEC;
	public static PacketCodec<ByteBuf, FireworkExplosionComponent> PACKET_CODEC;
	private static Text CUSTOM_COLOR_TEXT;
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public void appendOptionalTooltip(Consumer<Text> textConsumer) { throw new UnsupportedOperationException(); }
	private static Text appendColorsTooltipText(MutableText text, IntList colors) { throw new UnsupportedOperationException(); }
	private static Text getColorText(int color) { throw new UnsupportedOperationException(); }
	public FireworkExplosionComponent withFadeColors(IntList newFadeColors) { throw new UnsupportedOperationException(); }
	public enum Type implements StringIdentifiable {
		SMALL_BALL, LARGE_BALL, STAR, CREEPER, BURST;
		Type() {}
		private static IntFunction<FireworkExplosionComponent.Type> BY_ID;
		public static PacketCodec<ByteBuf, FireworkExplosionComponent.Type> PACKET_CODEC;
		public static Codec<FireworkExplosionComponent.Type> CODEC;
		private int id;
		private String name;
		Type(int id, String name) { throw new UnsupportedOperationException(); }
		public MutableText getName() { throw new UnsupportedOperationException(); }
		public int getId() { throw new UnsupportedOperationException(); }
		public static Type byId(int id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
