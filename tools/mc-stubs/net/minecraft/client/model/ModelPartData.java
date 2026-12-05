package net.minecraft.client.model;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class ModelPartData {
	private List<ModelCuboidData> cuboidData;
	private ModelTransform transform;
	private Map<String, ModelPartData> children;
	public ModelPartData(List<ModelCuboidData> cuboidData, ModelTransform transform) { throw new UnsupportedOperationException(); }
	public ModelPartData addChild(String name, ModelPartBuilder builder, ModelTransform transform) { throw new UnsupportedOperationException(); }
	public ModelPartData addChild(String name, ModelPartData data) { throw new UnsupportedOperationException(); }
	public ModelPartData resetChildrenParts() { throw new UnsupportedOperationException(); }
	public ModelPartData resetChildrenParts(String name) { throw new UnsupportedOperationException(); }
	public void resetChildrenExcept(Set<String> names) { throw new UnsupportedOperationException(); }
	public void resetChildrenExceptExact(Set<String> names) { throw new UnsupportedOperationException(); }
	public ModelPart createPart(int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
	public ModelPartData getChild(String name) { throw new UnsupportedOperationException(); }
	public Set<Entry<String, ModelPartData>> getChildren() { throw new UnsupportedOperationException(); }
	public ModelPartData applyTransformer(UnaryOperator<ModelTransform> transformer) { throw new UnsupportedOperationException(); }
	public ModelPartData() {}
}
