package net.minecraft.client.option;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class HotbarStorageEntry {
	private static Logger LOGGER;
	private static int HOTBAR_SIZE;
	public static Codec<HotbarStorageEntry> CODEC;
	private static DynamicOps<NbtElement> NBT_OPS;
	private static Dynamic<?> EMPTY_STACK;
	private List<Dynamic<?>> stacks;
	public HotbarStorageEntry(List<Dynamic<?>> stacks) { throw new UnsupportedOperationException(); }
	public HotbarStorageEntry() { throw new UnsupportedOperationException(); }
	public List<ItemStack> deserialize(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void serialize(PlayerInventory playerInventory, DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	private static boolean isEmpty(Dynamic<?> stack) { throw new UnsupportedOperationException(); }
}
