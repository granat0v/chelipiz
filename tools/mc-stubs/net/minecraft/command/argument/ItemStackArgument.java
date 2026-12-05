package net.minecraft.command.argument;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.serialization.DynamicOps;
import net.minecraft.component.Component;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.ComponentType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemStackArgument {
	private static Dynamic2CommandExceptionType OVERSTACKED_EXCEPTION;
	private RegistryEntry<Item> item;
	private ComponentChanges components;
	public ItemStackArgument(RegistryEntry<Item> item, ComponentChanges components) { throw new UnsupportedOperationException(); }
	public Item getItem() { throw new UnsupportedOperationException(); }
	public ItemStack createStack(int amount, boolean checkOverstack) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public String asString(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private String componentsAsString(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private String getIdString() { throw new UnsupportedOperationException(); }
	public ItemStackArgument() {}
}
