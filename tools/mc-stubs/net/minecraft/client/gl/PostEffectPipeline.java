package net.minecraft.client.gl;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;

public record PostEffectPipeline(Map<Identifier, PostEffectPipeline.Targets> internalTargets, List<PostEffectPipeline.Pass> passes) {
	public static Codec<PostEffectPipeline> CODEC;
	public interface Input {
		public static final Codec<PostEffectPipeline.Input> CODEC = null;
		String samplerName();
		Set<Identifier> getTargetId();
	}
	public record Pass(Identifier vertexShaderId, Identifier fragmentShaderId, List<PostEffectPipeline.Input> inputs, Identifier outputTarget, Map<String, List<UniformValue>> uniforms) {
		private static Codec<List<PostEffectPipeline.Input>> INPUTS_CODEC;
		private static Codec<Map<String, List<UniformValue>>> UNIFORMS_CODEC;
		public static Codec<PostEffectPipeline.Pass> CODEC;
		public Stream<Identifier> streamTargets() { throw new UnsupportedOperationException(); }
	}
	public record TargetSampler(String samplerName, Identifier targetId, boolean useDepthBuffer, boolean bilinear) implements PostEffectPipeline.Input {
		public static Codec<PostEffectPipeline.TargetSampler> CODEC;
		public Set<Identifier> getTargetId() { throw new UnsupportedOperationException(); }
	}
	public record Targets(Optional<Integer> width, Optional<Integer> height, boolean persistent, int clearColor) {
		public static Codec<PostEffectPipeline.Targets> CODEC;
	}
	public record TextureSampler(String samplerName, Identifier location, int width, int height, boolean bilinear) implements PostEffectPipeline.Input {
		public static Codec<PostEffectPipeline.TextureSampler> CODEC;
		public Set<Identifier> getTargetId() { throw new UnsupportedOperationException(); }
	}
}
