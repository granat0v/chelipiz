package net.minecraft.client.gui.widget;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Updatable;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.input.AbstractInput;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Supplier;

public class CyclingButtonWidget<T> extends PressableWidget implements Updatable {
	public static BooleanSupplier HAS_ALT_DOWN;
	private static List<Boolean> BOOLEAN_VALUES;
	private Supplier<T> valueSupplier;
	private Text optionText;
	private int index;
	private T value;
	private CyclingButtonWidget.Values<T> values;
	private Function<T, Text> valueToText;
	private Function<CyclingButtonWidget<T>, MutableText> narrationMessageFactory;
	private CyclingButtonWidget.UpdateCallback<T> callback;
	private CyclingButtonWidget.LabelType labelType;
	private SimpleOption.TooltipFactory<T> tooltipFactory;
	private CyclingButtonWidget.IconGetter<T> icon;
	public CyclingButtonWidget(int x, int y, int width, int height, Text message, Text optionText, int index, T value, Supplier<T> valueSupplier, CyclingButtonWidget.Values<T> values, Function<T, Text> valueToText, Function<CyclingButtonWidget<T>, MutableText> narrationMessageFactory, CyclingButtonWidget.UpdateCallback<T> callback, SimpleOption.TooltipFactory<T> tooltipFactory, CyclingButtonWidget.LabelType labelType, CyclingButtonWidget.IconGetter<T> icon) { throw new UnsupportedOperationException(); }
	protected void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void refreshTooltip() { throw new UnsupportedOperationException(); }
	public void onPress(AbstractInput input) { throw new UnsupportedOperationException(); }
	private void cycle(int amount) { throw new UnsupportedOperationException(); }
	private T getValue(int offset) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public void setValue(T value) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	private void internalSetValue(T value) { throw new UnsupportedOperationException(); }
	private Text composeText(T value) { throw new UnsupportedOperationException(); }
	private MutableText composeGenericOptionText(T value) { throw new UnsupportedOperationException(); }
	public T getValue() { throw new UnsupportedOperationException(); }
	protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public MutableText getGenericNarrationMessage() { throw new UnsupportedOperationException(); }
	public static <T>CyclingButtonWidget.Builder<T> builder(Function<T, Text> valueToText, Supplier<T> valueSupplier) { throw new UnsupportedOperationException(); }
	public static <T>CyclingButtonWidget.Builder<T> builder(Function<T, Text> valueToText, T value) { throw new UnsupportedOperationException(); }
	public static CyclingButtonWidget.Builder<Boolean> onOffBuilder(Text on, Text off, boolean defaultValue) { throw new UnsupportedOperationException(); }
	public static CyclingButtonWidget.Builder<Boolean> onOffBuilder(boolean defaultValue) { throw new UnsupportedOperationException(); }
	public static class Builder<T> {
		private Supplier<T> valueSupplier;
		private Function<T, Text> valueToText;
		private SimpleOption.TooltipFactory<T> tooltipFactory;
		private CyclingButtonWidget.IconGetter<T> icon;
		private Function<CyclingButtonWidget<T>, MutableText> narrationMessageFactory;
		private CyclingButtonWidget.Values<T> values;
		private CyclingButtonWidget.LabelType labelType;
		public Builder(Function<T, Text> valueToText, Supplier<T> valueSupplier) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> values(Collection<T> values) { throw new UnsupportedOperationException(); }
		public final CyclingButtonWidget.Builder<T> values(T... values) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> values(List<T> defaults, List<T> alternatives) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> values(BooleanSupplier alternativeToggle, List<T> defaults, List<T> alternatives) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> values(CyclingButtonWidget.Values<T> values) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> tooltip(SimpleOption.TooltipFactory<T> tooltipFactory) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> narration(Function<CyclingButtonWidget<T>, MutableText> narrationMessageFactory) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> icon(CyclingButtonWidget.IconGetter<T> icon) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> labelType(CyclingButtonWidget.LabelType labelType) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget.Builder<T> omitKeyText() { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget<T> build(Text optionText, CyclingButtonWidget.UpdateCallback<T> callback) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget<T> build(int x, int y, int width, int height, Text optionText) { throw new UnsupportedOperationException(); }
		public CyclingButtonWidget<T> build(int x, int y, int width, int height, Text optionText, CyclingButtonWidget.UpdateCallback<T> callback) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface IconGetter<T> {
		Identifier apply(CyclingButtonWidget<T> button, T value);
	}
	public enum LabelType {
		NAME_AND_VALUE, VALUE, HIDE;
	}
	public interface UpdateCallback<T> {
		void onValueChange(CyclingButtonWidget<T> button, T value);
	}
	public interface Values<T> {
		List<T> getCurrent();
		List<T> getDefaults();
		static <T>CyclingButtonWidget.Values<T> of(Collection<T> values) { throw new UnsupportedOperationException(); }
		static <T>CyclingButtonWidget.Values<T> of(BooleanSupplier alternativeToggle, List<T> defaults, List<T> alternatives) { throw new UnsupportedOperationException(); }
	}
	public CyclingButtonWidget() {}
}
