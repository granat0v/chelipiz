package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class BlockEntityBannerColorFix extends ChoiceFix {
	private static int MAX_COLOR_INDEX;
	public BlockEntityBannerColorFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixBannerColor(Dynamic<?> banner) { throw new UnsupportedOperationException(); }
	public BlockEntityBannerColorFix() {}
}
