package net.minecraft.client.render.model.json;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.Predicate;

public record SimpleMultipartModelSelector(Map<String, SimpleMultipartModelSelector.Terms> tests) implements MultipartModelCondition {
	static Logger LOGGER;
	public static Codec<SimpleMultipartModelSelector> CODEC;
	public <O, S extends State<O, S>>Predicate<S> instantiate(StateManager<O, S> stateManager) { throw new UnsupportedOperationException(); }
	private static <O, S extends State<O, S>>Predicate<S> init(StateManager<O, S> stateManager, String property, SimpleMultipartModelSelector.Terms terms) { throw new UnsupportedOperationException(); }
	public record Term(String value, boolean negated) {
		private static String NEGATED_PREFIX;
		public static SimpleMultipartModelSelector.Term parse(String value) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public record Terms(List<SimpleMultipartModelSelector.Term> entries) {
		private static char DELIMITER;
		private static Joiner JOINER;
		private static Splitter SPLITTER;
		private static Codec<String> CODEC;
		public static Codec<SimpleMultipartModelSelector.Terms> VALUE_CODEC;
		public static DataResult<SimpleMultipartModelSelector.Terms> tryParse(String terms) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public <O, S extends State<O, S>, T extends Comparable<T>>Predicate<S> instantiate(O object, Property<T> property) { throw new UnsupportedOperationException(); }
		private <T extends Comparable<T>>T parseValue(Object object, Property<T> property, String value) { throw new UnsupportedOperationException(); }
		private <T extends Comparable<T>>Predicate<T> instantiate(Object object, Property<T> property, SimpleMultipartModelSelector.Term term) { throw new UnsupportedOperationException(); }
	}
}
