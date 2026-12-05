package net.minecraft.world.rule;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.registry.Registries;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Objects;
import java.util.function.ToIntFunction;

public final class GameRule<T> implements ToggleableFeature {
	private GameRuleCategory category;
	private GameRuleType type;
	private ArgumentType<T> argumentType;
	private GameRules.Acceptor<T> acceptor;
	private Codec<T> codec;
	private ToIntFunction<T> commandResultSupplier;
	private T defaultValue;
	private FeatureSet requiredFeatures;
	public GameRule(GameRuleCategory category, GameRuleType type, ArgumentType<T> argumentType, GameRules.Acceptor<T> acceptor, Codec<T> codec, ToIntFunction<T> commandResultSupplier, T defaultValue, FeatureSet requiredFeatures) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String toShortString() { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public String getValueName(T value) { throw new UnsupportedOperationException(); }
	public DataResult<T> deserialize(String value) { throw new UnsupportedOperationException(); }
	public Class<T> getValueClass() { throw new UnsupportedOperationException(); }
	public void accept(GameRuleVisitor visitor) { throw new UnsupportedOperationException(); }
	public int getCommandResult(T value) { throw new UnsupportedOperationException(); }
	public GameRuleCategory getCategory() { throw new UnsupportedOperationException(); }
	public GameRuleType getType() { throw new UnsupportedOperationException(); }
	public ArgumentType<T> getArgumentType() { throw new UnsupportedOperationException(); }
	public Codec<T> getCodec() { throw new UnsupportedOperationException(); }
	public T getDefaultValue() { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	public GameRule() {}
}
