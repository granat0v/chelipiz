package net.minecraft.client.gui.screen.dialog;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.dialog.action.DialogAction;
import net.minecraft.dialog.input.*;
import net.minecraft.nbt.NbtByte;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtFloat;
import net.minecraft.nbt.NbtString;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class InputControlHandlers {
	private static Logger LOGGER;
	private static Map<MapCodec<? extends InputControl>, InputControlHandler<?>> INPUT_CONTROL_HANDLERS;
	private static <T extends InputControl>void register(MapCodec<T> inputControlCodec, InputControlHandler<? super T> inputControlHandler) { throw new UnsupportedOperationException(); }
	private static <T extends InputControl>InputControlHandler<T> getHandler(T inputControl) { throw new UnsupportedOperationException(); }
	public static <T extends InputControl>void addControl(T inputControl, Screen screen, InputControlHandler.Output output) { throw new UnsupportedOperationException(); }
	public static void bootstrap() { throw new UnsupportedOperationException(); }
	static class BooleanInputControlHandler implements InputControlHandler<BooleanInputControl> {
		public void addControl(BooleanInputControl control, Screen screen, InputControlHandler.Output output) { throw new UnsupportedOperationException(); }
	}
	static class NumberRangeInputControlHandler implements InputControlHandler<NumberRangeInputControl> {
		public void addControl(NumberRangeInputControl control, Screen screen, InputControlHandler.Output output) { throw new UnsupportedOperationException(); }
		static class RangeSliderWidget extends SliderWidget {
			private NumberRangeInputControl inputControl;
			public RangeSliderWidget(NumberRangeInputControl inputControl, double value) { throw new UnsupportedOperationException(); }
			protected void updateMessage() { throw new UnsupportedOperationException(); }
			protected void applyValue() { throw new UnsupportedOperationException(); }
			public String getLabel() { throw new UnsupportedOperationException(); }
			public float getActualValue() { throw new UnsupportedOperationException(); }
			private static float getActualValue(NumberRangeInputControl control, double sliderProgress) { throw new UnsupportedOperationException(); }
			private static String getLabel(NumberRangeInputControl control, double sliderProgress) { throw new UnsupportedOperationException(); }
			private static Text getFormattedLabel(NumberRangeInputControl control, double sliderProgress) { throw new UnsupportedOperationException(); }
			private static String valueToString(float value) { throw new UnsupportedOperationException(); }
			public RangeSliderWidget() {}
		}
	}
	static class SimpleOptionInputControlHandler implements InputControlHandler<SingleOptionInputControl> {
		public void addControl(SingleOptionInputControl control, Screen screen, InputControlHandler.Output output) { throw new UnsupportedOperationException(); }
	}
	static class TextInputControlHandler implements InputControlHandler<TextInputControl> {
		public void addControl(TextInputControl control, Screen screen, InputControlHandler.Output output) { throw new UnsupportedOperationException(); }
	}
}
