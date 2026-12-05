package net.minecraft.screen;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import java.util.Arrays;
import java.util.Collection;

public class ScreenTexts {
	public static Text EMPTY;
	public static Text ON;
	public static Text OFF;
	public static Text DONE;
	public static Text CANCEL;
	public static Text YES;
	public static Text NO;
	public static Text OK;
	public static Text PROCEED;
	public static Text CONTINUE;
	public static Text BACK;
	public static Text TO_TITLE;
	public static Text ACKNOWLEDGE;
	public static Text OPEN_LINK;
	public static Text COPY;
	public static Text COPY_LINK_TO_CLIPBOARD;
	public static Text DISCONNECT;
	public static Text RETURN_TO_MENU;
	public static Text CONNECT_FAILED_TRANSFER;
	public static Text CONNECT_FAILED;
	public static Text LINE_BREAK;
	public static Text SENTENCE_SEPARATOR;
	public static Text ELLIPSIS;
	public static Text SPACE;
	public static MutableText space() { throw new UnsupportedOperationException(); }
	public static MutableText days(long days) { throw new UnsupportedOperationException(); }
	public static MutableText hours(long hours) { throw new UnsupportedOperationException(); }
	public static MutableText minutes(long minutes) { throw new UnsupportedOperationException(); }
	public static Text onOrOff(boolean on) { throw new UnsupportedOperationException(); }
	public static Text returnToMenuOrDisconnect(boolean singleplayer) { throw new UnsupportedOperationException(); }
	public static MutableText composeToggleText(Text text, boolean value) { throw new UnsupportedOperationException(); }
	public static MutableText composeGenericOptionText(Text text, Text value) { throw new UnsupportedOperationException(); }
	public static MutableText joinSentences(Text... sentences) { throw new UnsupportedOperationException(); }
	public static Text joinLines(Text... texts) { throw new UnsupportedOperationException(); }
	public static Text joinLines(Collection<? extends Text> texts) { throw new UnsupportedOperationException(); }
}
