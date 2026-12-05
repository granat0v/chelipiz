package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.Const.PrimitiveType;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.PrimitiveCodec;
import net.minecraft.util.Identifier;

public class IdentifierNormalizingSchema extends Schema {
	public static PrimitiveCodec<String> CODEC;
	private static Type<String> IDENTIFIER_TYPE;
	public IdentifierNormalizingSchema(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	public static String normalize(String id) { throw new UnsupportedOperationException(); }
	public static Type<String> getIdentifierType() { throw new UnsupportedOperationException(); }
	public Type<?> getChoiceType(TypeReference type, String choiceName) { throw new UnsupportedOperationException(); }
	public IdentifierNormalizingSchema() {}
}
