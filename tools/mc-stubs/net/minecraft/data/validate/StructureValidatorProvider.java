package net.minecraft.data.validate;

import com.mojang.logging.LogUtils;
import net.minecraft.data.SnbtProvider;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.datafixer.Schemas;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceType;
import net.minecraft.structure.StructureTemplate;
import org.slf4j.Logger;

public class StructureValidatorProvider implements SnbtProvider.Tweaker {
	private static Logger LOGGER;
	private static String PATH_PREFIX;
	private static int CURRENT_DATA_VERSION;
	private static int LEGACY_DATA_VERSION;
	public NbtCompound write(String name, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static NbtCompound update(String name, NbtCompound nbt) { throw new UnsupportedOperationException(); }
}
