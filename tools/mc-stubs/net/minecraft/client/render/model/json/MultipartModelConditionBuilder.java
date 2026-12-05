package net.minecraft.client.render.model.json;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.state.property.Property;
import java.util.List;
import java.util.stream.Stream;

public class MultipartModelConditionBuilder {
	private Builder<String, SimpleMultipartModelSelector.Terms> values;
	private <T extends Comparable<T>>void putTerms(Property<T> property, SimpleMultipartModelSelector.Terms terms) { throw new UnsupportedOperationException(); }
	public final <T extends Comparable<T>>MultipartModelConditionBuilder put(Property<T> property, T value) { throw new UnsupportedOperationException(); }
	public final <T extends Comparable<T>>MultipartModelConditionBuilder put(Property<T> property, T value, T... values) { throw new UnsupportedOperationException(); }
	public final <T extends Comparable<T>>MultipartModelConditionBuilder replace(Property<T> property, T value) { throw new UnsupportedOperationException(); }
	public MultipartModelCondition build() { throw new UnsupportedOperationException(); }
}
