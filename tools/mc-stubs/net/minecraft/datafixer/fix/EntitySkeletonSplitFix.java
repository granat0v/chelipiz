package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import java.util.Objects;

public class EntitySkeletonSplitFix extends EntitySimpleTransformFix {
	private static int WITHER_SKELETON_TYPE;
	private static int STRAY_TYPE;
	public EntitySkeletonSplitFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Pair<String, Dynamic<?>> transform(String choice, Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public EntitySkeletonSplitFix() {}
}
