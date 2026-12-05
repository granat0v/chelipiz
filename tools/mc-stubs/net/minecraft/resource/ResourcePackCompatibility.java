package net.minecraft.resource;

import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.dynamic.Range;

public enum ResourcePackCompatibility {
	TOO_OLD, TOO_NEW, UNKNOWN, COMPATIBLE;
	ResourcePackCompatibility() {}
	public static int ALWAYS_COMPATIBLE_VERSION;
	private Text notification;
	private Text confirmMessage;
	ResourcePackCompatibility(String translationSuffix) { throw new UnsupportedOperationException(); }
	public boolean isCompatible() { throw new UnsupportedOperationException(); }
	public static ResourcePackCompatibility from(Range<PackVersion> range, PackVersion packVersion) { throw new UnsupportedOperationException(); }
	public Text getNotification() { throw new UnsupportedOperationException(); }
	public Text getConfirmMessage() { throw new UnsupportedOperationException(); }
}
