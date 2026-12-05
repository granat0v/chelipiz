package net.minecraft.loot.function;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.context.ContextParameter;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;

public class SetNameLootFunction extends ConditionalLootFunction {
	private static Logger LOGGER;
	public static MapCodec<SetNameLootFunction> CODEC;
	private Optional<Text> name;
	private Optional<LootContext.EntityReference> entity;
	private SetNameLootFunction.Target target;
	public SetNameLootFunction(List<LootCondition> conditions, Optional<Text> name, Optional<LootContext.EntityReference> entity, SetNameLootFunction.Target target) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetNameLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public static UnaryOperator<Text> applySourceEntity(LootContext context, LootContext.EntityReference sourceEntity) { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(Text name, SetNameLootFunction.Target target) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(Text name, SetNameLootFunction.Target target, LootContext.EntityReference entity) { throw new UnsupportedOperationException(); }
	public enum Target implements StringIdentifiable {
		CUSTOM_NAME, ITEM_NAME;
		Target() {}
		public static Codec<SetNameLootFunction.Target> CODEC;
		private String id;
		Target(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public ComponentType<Text> getComponentType() { throw new UnsupportedOperationException(); }
	}
	public SetNameLootFunction() {}
}
