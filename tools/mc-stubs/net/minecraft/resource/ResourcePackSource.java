package net.minecraft.resource;

import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.function.UnaryOperator;

public interface ResourcePackSource {
	public static final UnaryOperator<Text> NONE_SOURCE_TEXT_SUPPLIER = null;
	public static final ResourcePackSource NONE = null;
	public static final ResourcePackSource BUILTIN = null;
	public static final ResourcePackSource FEATURE = null;
	public static final ResourcePackSource WORLD = null;
	public static final ResourcePackSource SERVER = null;
	Text decorate(Text packDisplayName);
	boolean canBeEnabledLater();
	static ResourcePackSource create(UnaryOperator<Text> sourceTextSupplier, boolean canBeEnabledLater) { throw new UnsupportedOperationException(); }
	private static UnaryOperator<Text> getSourceTextSupplier(String translationKey) { throw new UnsupportedOperationException(); }
}
