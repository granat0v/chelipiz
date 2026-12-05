package net.minecraft.datafixer.fix;

import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class LockComponentPredicateFix extends ComponentFix {
	public static Escaper ESCAPER;
	public LockComponentPredicateFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> fixComponent(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public static <T>Dynamic<T> fixLock(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public LockComponentPredicateFix() {}
}
