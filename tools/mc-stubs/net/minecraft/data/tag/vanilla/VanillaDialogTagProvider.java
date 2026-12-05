package net.minecraft.data.tag.vanilla;

import net.minecraft.data.DataOutput;
import net.minecraft.data.tag.SimpleTagProvider;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.DialogTags;
import java.util.concurrent.CompletableFuture;

public class VanillaDialogTagProvider extends SimpleTagProvider<Dialog> {
	public VanillaDialogTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	protected void configure(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public VanillaDialogTagProvider() {}
}
