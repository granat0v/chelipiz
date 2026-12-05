package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public class InvalidLockComponentPredicateFix extends ComponentFix {
	private static Optional<String> DOUBLE_QUOTES;
	public InvalidLockComponentPredicateFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> fixComponent(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public static <T>Dynamic<T> validateLock(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private static <T>boolean isLockInvalid(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private static <T>boolean hasMatchingKey(Dynamic<T> dynamic, String key, Predicate<Dynamic<T>> predicate) { throw new UnsupportedOperationException(); }
	public InvalidLockComponentPredicateFix() {}
}
