package net.minecraft.nbt;

public interface NbtPrimitive extends NbtElement {
	default NbtElement copy() { throw new UnsupportedOperationException(); }
}
