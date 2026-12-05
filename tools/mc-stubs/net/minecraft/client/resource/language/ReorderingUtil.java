package net.minecraft.client.resource.language;

import com.google.common.collect.Lists;
import com.ibm.icu.lang.UCharacter;
import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import com.ibm.icu.text.BidiRun;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.TextReorderingProcessor;
import java.util.List;

public class ReorderingUtil {
	public static OrderedText reorder(StringVisitable text, boolean rightToLeft) { throw new UnsupportedOperationException(); }
	private static String shapeArabic(String string) { throw new UnsupportedOperationException(); }
}
