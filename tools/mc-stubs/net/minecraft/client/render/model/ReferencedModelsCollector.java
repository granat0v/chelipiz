package net.minecraft.client.render.model;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectFunction;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Function;

public class ReferencedModelsCollector {
	private static Logger LOGGER;
	private Object2ObjectMap<Identifier, ReferencedModelsCollector.Holder> modelCache;
	private ReferencedModelsCollector.Holder missingModel;
	private Object2ObjectFunction<Identifier, ReferencedModelsCollector.Holder> holderFactory;
	private ResolvableModel.Resolver resolver;
	private Queue<ReferencedModelsCollector.Holder> queue;
	public ReferencedModelsCollector(Map<Identifier, UnbakedModel> unbakedModels, UnbakedModel missingModel) { throw new UnsupportedOperationException(); }
	private static boolean isRootModel(UnbakedModel model) { throw new UnsupportedOperationException(); }
	private ReferencedModelsCollector.Holder resolve(Identifier id) { throw new UnsupportedOperationException(); }
	private ReferencedModelsCollector.Holder schedule(Identifier id, UnbakedModel model) { throw new UnsupportedOperationException(); }
	public void resolve(ResolvableModel model) { throw new UnsupportedOperationException(); }
	public void addSpecialModel(Identifier id, UnbakedModel model) { throw new UnsupportedOperationException(); }
	public BakedSimpleModel getMissingModel() { throw new UnsupportedOperationException(); }
	public Map<Identifier, BakedSimpleModel> collectModels() { throw new UnsupportedOperationException(); }
	private void resolveAll(List<ReferencedModelsCollector.Holder> models) { throw new UnsupportedOperationException(); }
	private static void checkIfValid(List<ReferencedModelsCollector.Holder> models) { throw new UnsupportedOperationException(); }
	static class Holder implements BakedSimpleModel {
		private static ReferencedModelsCollector.Property<Boolean> AMBIENT_OCCLUSION_PROPERTY;
		private static ReferencedModelsCollector.Property<UnbakedModel.GuiLight> GUI_LIGHT_PROPERTY;
		private static ReferencedModelsCollector.Property<Geometry> GEOMETRY_PROPERTY;
		private static ReferencedModelsCollector.Property<ModelTransformation> TRANSFORMATIONS_PROPERTY;
		private static ReferencedModelsCollector.Property<ModelTextures> TEXTURE_PROPERTY;
		private static ReferencedModelsCollector.Property<Sprite> PARTICLE_TEXTURE_PROPERTY;
		private static ReferencedModelsCollector.Property<BakedGeometry> BAKED_GEOMETRY_PROPERTY;
		private static int PROPERTY_COUNT;
		private Identifier id;
		public boolean valid;
		public ReferencedModelsCollector.Holder parent;
		public UnbakedModel model;
		private AtomicReferenceArray< Object> properties;
		private Map<ModelBakeSettings, BakedGeometry> bakeCache;
		private static <T>ReferencedModelsCollector.Property<T> createProperty(int i) { throw new UnsupportedOperationException(); }
		public Holder(Identifier id, UnbakedModel model, boolean valid) { throw new UnsupportedOperationException(); }
		public UnbakedModel getModel() { throw new UnsupportedOperationException(); }
		public BakedSimpleModel getParent() { throw new UnsupportedOperationException(); }
		public String name() { throw new UnsupportedOperationException(); }
		private <T>T getProperty(ReferencedModelsCollector.Property<T> property) { throw new UnsupportedOperationException(); }
		private <T>T setProperty(ReferencedModelsCollector.Property<T> property, T value) { throw new UnsupportedOperationException(); }
		private <T>T getProperty(ReferencedModelsCollector.Property<T> property, Function<BakedSimpleModel, T> fallback) { throw new UnsupportedOperationException(); }
		public boolean getAmbientOcclusion() { throw new UnsupportedOperationException(); }
		public UnbakedModel.GuiLight getGuiLight() { throw new UnsupportedOperationException(); }
		public ModelTransformation getTransformations() { throw new UnsupportedOperationException(); }
		public Geometry getGeometry() { throw new UnsupportedOperationException(); }
		public ModelTextures getTextures() { throw new UnsupportedOperationException(); }
		public Sprite getParticleTexture(ModelTextures textures, Baker baker) { throw new UnsupportedOperationException(); }
		private BakedGeometry getBakedGeometry(ModelTextures textures, Baker baker, ModelBakeSettings settings) { throw new UnsupportedOperationException(); }
		public BakedGeometry bakeGeometry(ModelTextures textures, Baker baker, ModelBakeSettings settings) { throw new UnsupportedOperationException(); }
		public Holder() {}
	}
	record Property<T>(int index) {
	}
	public ReferencedModelsCollector() {}
}
