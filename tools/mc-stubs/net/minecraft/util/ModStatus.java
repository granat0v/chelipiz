package net.minecraft.util;

import org.apache.commons.lang3.ObjectUtils;
import java.util.function.Supplier;

public record ModStatus(Confidence confidence, String description) {
	public static ModStatus check(String vanillaBrand, Supplier<String> brandSupplier, String environment, Class<?> clazz) { throw new UnsupportedOperationException(); }
	public boolean isModded() { throw new UnsupportedOperationException(); }
	public ModStatus combine(ModStatus other) { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public enum Confidence {
		PROBABLY_NOT, VERY_LIKELY, DEFINITELY;
		Confidence() {}
		public String description;
		public boolean modded;
		Confidence(String description, boolean modded) { throw new UnsupportedOperationException(); }
	}
}
