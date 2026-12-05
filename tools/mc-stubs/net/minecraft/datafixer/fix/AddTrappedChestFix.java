package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.datafixer.TypeReferences;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class AddTrappedChestFix extends DataFix {
	private static Logger LOGGER;
	private static int CHUNK_SECTION_SIZE;
	private static int SECTION_Y_BIT_SHIFT;
	public AddTrappedChestFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static final class ListFixer extends LeavesFix.ListFixer {
		private IntSet targets;
		public ListFixer(Typed<?> typed, Schema schema) { throw new UnsupportedOperationException(); }
		protected boolean computeIsFixed() { throw new UnsupportedOperationException(); }
		public boolean isTarget(int index) { throw new UnsupportedOperationException(); }
		public ListFixer() {}
	}
	public AddTrappedChestFix() {}
}
