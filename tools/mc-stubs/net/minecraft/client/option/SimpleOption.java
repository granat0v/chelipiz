package net.minecraft.client.option;

import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Updatable;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.OptionSliderWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.IntStream;

public final class SimpleOption<T> {
	private static Logger LOGGER;
	public static SimpleOption.PotentialValuesBasedCallbacks<Boolean> BOOLEAN;
	public static SimpleOption.ValueTextGetter<Boolean> BOOLEAN_TEXT_GETTER;
	private SimpleOption.TooltipFactory<T> tooltipFactory;
	public Function<T, Text> textGetter;
	private SimpleOption.Callbacks<T> callbacks;
	private Codec<T> codec;
	private T defaultValue;
	private Consumer<T> changeCallback;
	public Text text;
	private T value;
	public static SimpleOption<Boolean> ofBoolean(String key, boolean defaultValue, Consumer<Boolean> changeCallback) { throw new UnsupportedOperationException(); }
	public static SimpleOption<Boolean> ofBoolean(String key, boolean defaultValue) { throw new UnsupportedOperationException(); }
	public static SimpleOption<Boolean> ofBoolean(String key, SimpleOption.TooltipFactory<Boolean> tooltipFactory, boolean defaultValue) { throw new UnsupportedOperationException(); }
	public static SimpleOption<Boolean> ofBoolean(String key, SimpleOption.TooltipFactory<Boolean> tooltipFactory, boolean defaultValue, Consumer<Boolean> changeCallback) { throw new UnsupportedOperationException(); }
	public static SimpleOption<Boolean> ofBoolean(String key, SimpleOption.TooltipFactory<Boolean> tooltipFactory, SimpleOption.ValueTextGetter<Boolean> valueTextGetter, boolean defaultValue, Consumer<Boolean> changeCallback) { throw new UnsupportedOperationException(); }
	public SimpleOption(String key, SimpleOption.TooltipFactory<T> tooltipFactory, SimpleOption.ValueTextGetter<T> valueTextGetter, SimpleOption.Callbacks<T> callbacks, T defaultValue, Consumer<T> changeCallback) { throw new UnsupportedOperationException(); }
	public SimpleOption(String key, SimpleOption.TooltipFactory<T> tooltipFactory, SimpleOption.ValueTextGetter<T> valueTextGetter, SimpleOption.Callbacks<T> callbacks, Codec<T> codec, T defaultValue, Consumer<T> changeCallback) { throw new UnsupportedOperationException(); }
	public static <T>SimpleOption.TooltipFactory<T> emptyTooltip() { throw new UnsupportedOperationException(); }
	public static <T>SimpleOption.TooltipFactory<T> constantTooltip(Text text) { throw new UnsupportedOperationException(); }
	public ClickableWidget createWidget(GameOptions options) { throw new UnsupportedOperationException(); }
	public ClickableWidget createWidget(GameOptions options, int x, int y, int width) { throw new UnsupportedOperationException(); }
	public ClickableWidget createWidget(GameOptions options, int x, int y, int width, Consumer<T> changeCallback) { throw new UnsupportedOperationException(); }
	public T getValue() { throw new UnsupportedOperationException(); }
	public Codec<T> getCodec() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void setValue(T newValue) { throw new UnsupportedOperationException(); }
	public SimpleOption.Callbacks<T> getCallbacks() { throw new UnsupportedOperationException(); }
	public record AlternateValuesSupportingCyclingCallbacks<T>(List<T> values, List<T> altValues, BooleanSupplier altCondition, SimpleOption.CyclingCallbacks.ValueSetter<T> valueSetter, Codec<T> codec) implements SimpleOption.CyclingCallbacks<T> {
		public CyclingButtonWidget.Values<T> getValues() { throw new UnsupportedOperationException(); }
		public Optional<T> validate(T value) { throw new UnsupportedOperationException(); }
	}
	interface Callbacks<T> {
		Function<SimpleOption<T>, ClickableWidget> getWidgetCreator(SimpleOption.TooltipFactory<T> tooltipFactory, GameOptions gameOptions, int x, int y, int width, Consumer<T> changeCallback);
		Optional<T> validate(T value);
		Codec<T> codec();
	}
	public record CategoricalSliderCallbacks<T>(List<T> values, Codec<T> codec) implements SimpleOption.SliderCallbacks<T> {
		public double toSliderProgress(T value) { throw new UnsupportedOperationException(); }
		public Optional<T> getNext(T value) { throw new UnsupportedOperationException(); }
		public Optional<T> getPrevious(T value) { throw new UnsupportedOperationException(); }
		public T toValue(double sliderProgress) { throw new UnsupportedOperationException(); }
		public Optional<T> validate(T value) { throw new UnsupportedOperationException(); }
	}
	interface CyclingCallbacks<T> extends SimpleOption.Callbacks<T> {
		CyclingButtonWidget.Values<T> getValues();
		default SimpleOption.CyclingCallbacks.ValueSetter<T> valueSetter() { throw new UnsupportedOperationException(); }
		default Function<SimpleOption<T>, ClickableWidget> getWidgetCreator(SimpleOption.TooltipFactory<T> tooltipFactory, GameOptions gameOptions, int x, int y, int width, Consumer<T> changeCallback) { throw new UnsupportedOperationException(); }
		interface ValueSetter<T> {
			void set(SimpleOption<T> option, T value);
		}
	}
	public enum DoubleSliderCallbacks implements SimpleOption.SliderCallbacks<Double> {
		INSTANCE;
		public Optional<Double> validate(Double value) { throw new UnsupportedOperationException(); }
		public double toSliderProgress(Double value) { throw new UnsupportedOperationException(); }
		public Double toValue(double sliderProgress) { throw new UnsupportedOperationException(); }
		public <R>SimpleOption.SliderCallbacks<R> withModifier(DoubleFunction<? extends R> sliderProgressValueToValue, ToDoubleFunction<? super R> valueToSliderProgressValue) { throw new UnsupportedOperationException(); }
		public Codec<Double> codec() { throw new UnsupportedOperationException(); }
	}
	interface IntSliderCallbacks extends SimpleOption.SliderCallbacks<Integer> {
		int minInclusive();
		int maxInclusive();
		default Optional<Integer> getNext(Integer integer) { throw new UnsupportedOperationException(); }
		default Optional<Integer> getPrevious(Integer integer) { throw new UnsupportedOperationException(); }
		default double toSliderProgress(Integer integer) { throw new UnsupportedOperationException(); }
		default Integer toValue(double sliderProgress) { throw new UnsupportedOperationException(); }
		default <R>SimpleOption.SliderCallbacks<R> withModifier(IntFunction<? extends R> sliderProgressValueToValue, ToIntFunction<? super R> valueToSliderProgressValue, boolean supportsCycling) { throw new UnsupportedOperationException(); }
	}
	public record LazyCyclingCallbacks<T>(Supplier<List<T>> values, Function<T, Optional<T>> validateValue, Codec<T> codec) implements SimpleOption.CyclingCallbacks<T> {
		public Optional<T> validate(T value) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Values<T> getValues() { throw new UnsupportedOperationException(); }
	}
	public record MaxSuppliableIntCallbacks(int minInclusive, IntSupplier maxSupplier, int encodableMaxInclusive) implements SimpleOption.IntSliderCallbacks, SimpleOption.TypeChangeableCallbacks<Integer> {
		public Optional<Integer> validate(Integer integer) { throw new UnsupportedOperationException(); }
		public int maxInclusive() { throw new UnsupportedOperationException(); }
		public Codec<Integer> codec() { throw new UnsupportedOperationException(); }
		public boolean isCycling() { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Values<Integer> getValues() { throw new UnsupportedOperationException(); }
	}
	public static final class OptionSliderWidgetImpl<N> extends OptionSliderWidget implements Updatable {
		private static long APPLY_DELAY_MS;
		private SimpleOption<N> option;
		private SimpleOption.SliderCallbacks<N> callbacks;
		private SimpleOption.TooltipFactory<N> tooltipFactory;
		private Consumer<N> changeCallback;
		private Long timeToApply;
		private boolean shouldApplyImmediately;
		public OptionSliderWidgetImpl(GameOptions options, int x, int y, int width, int height, SimpleOption<N> option, SimpleOption.SliderCallbacks<N> callbacks, SimpleOption.TooltipFactory<N> tooltipFactory, Consumer<N> changeCallback, boolean shouldApplyImmediately) { throw new UnsupportedOperationException(); }
		protected void updateMessage() { throw new UnsupportedOperationException(); }
		protected void applyValue() { throw new UnsupportedOperationException(); }
		public void applyPendingValue() { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
		public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public void onRelease(Click click) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public OptionSliderWidgetImpl() {}
	}
	public record PotentialValuesBasedCallbacks<T>(List<T> values, Codec<T> codec) implements SimpleOption.CyclingCallbacks<T> {
		public Optional<T> validate(T value) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Values<T> getValues() { throw new UnsupportedOperationException(); }
	}
	interface SliderCallbacks<T> extends SimpleOption.Callbacks<T> {
		double toSliderProgress(T value);
		default Optional<T> getNext(T value) { throw new UnsupportedOperationException(); }
		default Optional<T> getPrevious(T value) { throw new UnsupportedOperationException(); }
		T toValue(double sliderProgress);
		default boolean applyValueImmediately() { throw new UnsupportedOperationException(); }
		default Function<SimpleOption<T>, ClickableWidget> getWidgetCreator(SimpleOption.TooltipFactory<T> tooltipFactory, GameOptions gameOptions, int x, int y, int width, Consumer<T> changeCallback) { throw new UnsupportedOperationException(); }
	}
	public interface TooltipFactory<T> {
		Tooltip apply(T value);
	}
	interface TypeChangeableCallbacks<T> extends SimpleOption.CyclingCallbacks<T>, SimpleOption.SliderCallbacks<T> {
		boolean isCycling();
		default Function<SimpleOption<T>, ClickableWidget> getWidgetCreator(SimpleOption.TooltipFactory<T> tooltipFactory, GameOptions gameOptions, int x, int y, int width, Consumer<T> changeCallback) { throw new UnsupportedOperationException(); }
	}
	public record ValidatingIntSliderCallbacks(int minInclusive, int maxInclusive, boolean applyValueImmediately) implements SimpleOption.IntSliderCallbacks {
		public Optional<Integer> validate(Integer integer) { throw new UnsupportedOperationException(); }
		public Codec<Integer> codec() { throw new UnsupportedOperationException(); }
	}
	public interface ValueTextGetter<T> {
		Text toString(Text optionText, T value);
	}
	public SimpleOption() {}
}
