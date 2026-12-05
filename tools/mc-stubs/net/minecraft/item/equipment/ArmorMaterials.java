package net.minecraft.item.equipment;

import com.google.common.collect.Maps;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import java.util.Map;

public interface ArmorMaterials {
	public static final ArmorMaterial LEATHER = null;
	public static final ArmorMaterial COPPER = null;
	public static final ArmorMaterial CHAIN = null;
	public static final ArmorMaterial IRON = null;
	public static final ArmorMaterial GOLD = null;
	public static final ArmorMaterial DIAMOND = null;
	public static final ArmorMaterial TURTLE_SCUTE = null;
	public static final ArmorMaterial NETHERITE = null;
	public static final ArmorMaterial ARMADILLO_SCUTE = null;
	static Map<EquipmentType, Integer> createDefenseMap(int bootsDefense, int leggingsDefense, int chestplateDefense, int helmetDefense, int bodyDefense) { throw new UnsupportedOperationException(); }
}
