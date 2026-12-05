package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ModelIds {
	public static Identifier getMinecraftNamespacedBlock(String name) { throw new UnsupportedOperationException(); }
	public static Identifier getMinecraftNamespacedItem(String name) { throw new UnsupportedOperationException(); }
	public static Identifier getBlockSubModelId(Block block, String suffix) { throw new UnsupportedOperationException(); }
	public static Identifier getBlockModelId(Block block) { throw new UnsupportedOperationException(); }
	public static Identifier getItemModelId(Item item) { throw new UnsupportedOperationException(); }
	public static Identifier getItemSubModelId(Item item, String suffix) { throw new UnsupportedOperationException(); }
}
