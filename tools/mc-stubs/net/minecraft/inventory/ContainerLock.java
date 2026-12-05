package net.minecraft.inventory;

import com.mojang.serialization.Codec;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;

public record ContainerLock(ItemPredicate predicate) {
	public static ContainerLock EMPTY;
	public static Codec<ContainerLock> CODEC;
	public static String LOCK_KEY;
	public boolean canOpen(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean checkUnlocked(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void write(WriteView view) { throw new UnsupportedOperationException(); }
	public static ContainerLock read(ReadView view) { throw new UnsupportedOperationException(); }
}
