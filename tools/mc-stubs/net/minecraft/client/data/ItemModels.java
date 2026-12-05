package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.model.*;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.item.property.bool.BooleanProperty;
import net.minecraft.client.render.item.property.bool.HasComponentProperty;
import net.minecraft.client.render.item.property.bool.UsingItemProperty;
import net.minecraft.client.render.item.property.numeric.NumericProperty;
import net.minecraft.client.render.item.property.select.ContextDimensionProperty;
import net.minecraft.client.render.item.property.select.ItemBlockStateProperty;
import net.minecraft.client.render.item.property.select.LocalTimeProperty;
import net.minecraft.client.render.item.property.select.SelectProperty;
import net.minecraft.client.render.item.tint.ConstantTintSource;
import net.minecraft.client.render.item.tint.TintSource;
import net.minecraft.component.ComponentType;
import net.minecraft.state.property.Property;
import net.minecraft.util.Holidays;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

public class ItemModels {
	public static ItemModel.Unbaked basic(Identifier model) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked tinted(Identifier model, TintSource... tints) { throw new UnsupportedOperationException(); }
	public static TintSource constantTintSource(int value) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked composite(ItemModel.Unbaked... models) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked special(Identifier base, SpecialModelRenderer.Unbaked specialModel) { throw new UnsupportedOperationException(); }
	public static RangeDispatchItemModel.Entry rangeDispatchEntry(ItemModel.Unbaked model, float threshold) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked rangeDispatch(NumericProperty property, ItemModel.Unbaked fallback, RangeDispatchItemModel.Entry... entries) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked rangeDispatch(NumericProperty property, float scale, ItemModel.Unbaked fallback, RangeDispatchItemModel.Entry... entries) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked rangeDispatch(NumericProperty property, ItemModel.Unbaked fallback, List<RangeDispatchItemModel.Entry> entries) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked rangeDispatch(NumericProperty property, List<RangeDispatchItemModel.Entry> entries) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked rangeDispatch(NumericProperty property, float scale, List<RangeDispatchItemModel.Entry> entries) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked condition(BooleanProperty property, ItemModel.Unbaked onTrue, ItemModel.Unbaked onFalse) { throw new UnsupportedOperationException(); }
	public static <T>SelectItemModel.SwitchCase<T> switchCase(T value, ItemModel.Unbaked model) { throw new UnsupportedOperationException(); }
	public static <T>SelectItemModel.SwitchCase<T> switchCase(List<T> values, ItemModel.Unbaked model) { throw new UnsupportedOperationException(); }
	public static <T>ItemModel.Unbaked select(SelectProperty<T> property, ItemModel.Unbaked fallback, SelectItemModel.SwitchCase<T>... cases) { throw new UnsupportedOperationException(); }
	public static <T>ItemModel.Unbaked select(SelectProperty<T> property, ItemModel.Unbaked fallback, List<SelectItemModel.SwitchCase<T>> cases) { throw new UnsupportedOperationException(); }
	public static <T>ItemModel.Unbaked select(SelectProperty<T> property, SelectItemModel.SwitchCase<T>... cases) { throw new UnsupportedOperationException(); }
	public static <T>ItemModel.Unbaked select(SelectProperty<T> property, List<SelectItemModel.SwitchCase<T>> cases) { throw new UnsupportedOperationException(); }
	public static BooleanProperty usingItemProperty() { throw new UnsupportedOperationException(); }
	public static BooleanProperty hasComponentProperty(ComponentType<?> component) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked overworldSelect(ItemModel.Unbaked overworldModel, ItemModel.Unbaked fallback) { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>ItemModel.Unbaked select(Property<T> property, ItemModel.Unbaked fallback, Map<T, ItemModel.Unbaked> valuesToModels) { throw new UnsupportedOperationException(); }
	public static ItemModel.Unbaked christmasSelect(ItemModel.Unbaked regularModel, ItemModel.Unbaked christmasModel) { throw new UnsupportedOperationException(); }
}
