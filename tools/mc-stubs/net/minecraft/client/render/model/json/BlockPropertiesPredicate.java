package net.minecraft.client.render.model.json;

import com.google.common.base.Splitter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.function.Predicate;

public class BlockPropertiesPredicate {
	private static Splitter COMMA_SPLITTER;
	private static Splitter EQUAL_SIGN_SPLITTER;
	public static <O, S extends State<O, S>>Predicate<State<O, S>> parse(StateManager<O, S> stateManager, String string) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>T parse(Property<T> property, String value) { throw new UnsupportedOperationException(); }
}
