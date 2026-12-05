package net.minecraft.datafixer.fix;

import com.google.common.collect.Streams;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class UpdateSignTextFormatFix extends ChoiceWriteReadFix {
	public static List<String> SIGN_SIDES;
	public static String FILTERED_CORRECT;
	private static String DEFAULT_COLOR;
	public UpdateSignTextFormatFix(Schema outputSchema, String name, String blockEntityId) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> transform(Dynamic<T> data) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateFront(Dynamic<T> signData) { throw new UnsupportedOperationException(); }
	private static <T>Stream<Optional<Dynamic<T>>> streamKeys(Dynamic<T> signData, String prefix) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateBack(Dynamic<T> signData) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> emptySignData(Dynamic<T> signData) { throw new UnsupportedOperationException(); }
	public UpdateSignTextFormatFix() {}
}
