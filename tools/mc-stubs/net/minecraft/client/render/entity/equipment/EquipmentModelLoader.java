package net.minecraft.client.render.entity.equipment;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.resource.JsonDataLoader;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class EquipmentModelLoader extends JsonDataLoader<EquipmentModel> {
	public static EquipmentModel EMPTY;
	private static ResourceFinder FINDER;
	private Map<RegistryKey<EquipmentAsset>, EquipmentModel> models;
	public EquipmentModelLoader() { throw new UnsupportedOperationException(); }
	protected void apply(Map<Identifier, EquipmentModel> map, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public EquipmentModel get(RegistryKey<EquipmentAsset> assetKey) { throw new UnsupportedOperationException(); }
}
