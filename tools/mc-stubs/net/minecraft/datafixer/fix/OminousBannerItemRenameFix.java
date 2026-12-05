package net.minecraft.datafixer.fix;

import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.util.Util;
import java.util.Optional;

public class OminousBannerItemRenameFix extends ItemNbtFix {
	public OminousBannerItemRenameFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixBannerNbt(Dynamic<T> nbt) { throw new UnsupportedOperationException(); }
	protected Typed<?> fix(Typed<?> typed) { throw new UnsupportedOperationException(); }
	public OminousBannerItemRenameFix() {}
}
