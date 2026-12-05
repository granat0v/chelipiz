package net.minecraft.datafixer.fix;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ParticleUnflatteningFix extends DataFix {
	private static Logger LOGGER;
	public ParticleUnflatteningFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixParticle(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixItemParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> tryParse(DynamicOps<T> dynamicOps, String string) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixBlockParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	private static <T>Map<Dynamic<T>, Dynamic<T>> parseBlockProperties(Dynamic<T> dynamic, String propertiesStr) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> parseColor(Dynamic<T> dynamic, StringReader paramsReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixDustParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixDustColorTransitionParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixSculkChargeParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixVibrationParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixShriekParticle(Dynamic<T> dynamic, String params) { throw new UnsupportedOperationException(); }
	public ParticleUnflatteningFix() {}
}
