package net.minecraft.client.render.model.json;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import java.util.Optional;
import java.util.function.Predicate;

public record MultipartModelComponent(Optional<MultipartModelCondition> selector, BlockStateModel.Unbaked model) {
	public static Codec<MultipartModelComponent> CODEC;
	public <O, S extends State<O, S>>Predicate<S> init(StateManager<O, S> value) { throw new UnsupportedOperationException(); }
}
