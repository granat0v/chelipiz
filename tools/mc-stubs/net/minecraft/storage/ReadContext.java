package net.minecraft.storage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.NbtElement;
import net.minecraft.registry.RegistryWrapper;
import java.util.Collections;
import java.util.Iterator;
import java.util.Optional;
import java.util.stream.Stream;

public class ReadContext {
	public RegistryWrapper.WrapperLookup registries;
	private DynamicOps<NbtElement> ops;
	public ReadView.ListReadView emptyListReadView;
	private ReadView.TypedListReadView<Object> emptyTypedListReadView;
	private ReadView emptyReadView;
	public ReadContext(RegistryWrapper.WrapperLookup registries, DynamicOps<NbtElement> ops) { throw new UnsupportedOperationException(); }
	public DynamicOps<NbtElement> getOps() { throw new UnsupportedOperationException(); }
	public RegistryWrapper.WrapperLookup getRegistries() { throw new UnsupportedOperationException(); }
	public ReadView getEmptyReadView() { throw new UnsupportedOperationException(); }
	public ReadView.ListReadView getEmptyListReadView() { throw new UnsupportedOperationException(); }
	public <T>ReadView.TypedListReadView<T> getEmptyTypedListReadView() { throw new UnsupportedOperationException(); }
	public ReadContext() {}
}
