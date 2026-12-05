package net.minecraft.block.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.*;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class SignText {
	public static int LINE_COUNT;
	private static Codec<Text[]> MESSAGES_CODEC;
	public static Codec<SignText> CODEC;
	private Text[] messages;
	private Text[] filteredMessages;
	private DyeColor color;
	private boolean glowing;
	private OrderedText [] orderedMessages;
	private boolean filtered;
	public SignText() { throw new UnsupportedOperationException(); }
	public SignText(Text[] messages, Text[] filteredMessages, DyeColor color, boolean glowing) { throw new UnsupportedOperationException(); }
	private static Text[] getDefaultText() { throw new UnsupportedOperationException(); }
	private static SignText create(Text[] messages, Optional<Text[]> filteredMessages, DyeColor color, boolean glowing) { throw new UnsupportedOperationException(); }
	public boolean isGlowing() { throw new UnsupportedOperationException(); }
	public SignText withGlowing(boolean newGlowing) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public SignText withColor(DyeColor newColor) { throw new UnsupportedOperationException(); }
	public Text getMessage(int line, boolean useFiltered) { throw new UnsupportedOperationException(); }
	public SignText withMessage(int line, Text message) { throw new UnsupportedOperationException(); }
	public SignText withMessage(int line, Text message, Text filteredMessage) { throw new UnsupportedOperationException(); }
	public boolean hasText(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Text[] getMessages(boolean useFiltered) { throw new UnsupportedOperationException(); }
	public OrderedText[] getOrderedMessages(boolean useFiltered, Function<Text, OrderedText> messageOrderer) { throw new UnsupportedOperationException(); }
	private Optional<Text[]> getFilteredMessages() { throw new UnsupportedOperationException(); }
	public boolean hasRunCommandClickEvent(PlayerEntity player) { throw new UnsupportedOperationException(); }
}
