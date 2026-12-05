package net.minecraft.client.util;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.StringVisitable;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class TextCollector {
	private List<StringVisitable> texts;
	public void add(StringVisitable text) { throw new UnsupportedOperationException(); }
	public StringVisitable getRawCombined() { throw new UnsupportedOperationException(); }
	public StringVisitable getCombined() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
}
