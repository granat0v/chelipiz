package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.Util;
import java.util.Optional;

public class EntityCustomNameToTextFix extends DataFix {
	public EntityCustomNameToTextFix(Schema schema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Typed<?> updateCustomName(Typed<?> typed, Type<?> outputType, OpticFinder<String> idFinder, OpticFinder<String> customNameFinder, Type<T> outputCustomNameType) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> createNameDynamic(DynamicOps<T> ops, String name, String entityId) { throw new UnsupportedOperationException(); }
	public EntityCustomNameToTextFix() {}
}
