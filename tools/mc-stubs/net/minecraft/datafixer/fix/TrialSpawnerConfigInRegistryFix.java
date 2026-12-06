package net.minecraft.datafixer.fix;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class TrialSpawnerConfigInRegistryFix extends ChoiceFix {
	private static Logger LOGGER;
	public TrialSpawnerConfigInRegistryFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public Dynamic<?> fix(Dynamic<NbtElement> nbt) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	static final class Replacements {
		public static Map<Pair<Dynamic<NbtElement>, Dynamic<NbtElement>>, Identifier> REPLACEMENTS;
		public Replacements() { throw new UnsupportedOperationException(); }
		private static void register(Identifier id, String normal, String ominous) { throw new UnsupportedOperationException(); }
		private static Dynamic<NbtElement> toDynamic(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private static NbtCompound parse(String nbt) { throw new UnsupportedOperationException(); }
		private static NbtCompound removeDefaults(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	}
	public TrialSpawnerConfigInRegistryFix() {}
}
