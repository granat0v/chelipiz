package net.minecraft.block.vault;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class VaultSharedData {
	public static String SHARED_DATA_KEY;
	public static Codec<VaultSharedData> codec;
	private ItemStack displayItem;
	private Set<UUID> connectedPlayers;
	private double connectedParticlesRange;
	public boolean dirty;
	public VaultSharedData(ItemStack displayItem, Set<UUID> connectedPlayers, double connectedParticlesRange) { throw new UnsupportedOperationException(); }
	public VaultSharedData() { throw new UnsupportedOperationException(); }
	public ItemStack getDisplayItem() { throw new UnsupportedOperationException(); }
	public boolean hasDisplayItem() { throw new UnsupportedOperationException(); }
	public void setDisplayItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean hasConnectedPlayers() { throw new UnsupportedOperationException(); }
	public Set<UUID> getConnectedPlayers() { throw new UnsupportedOperationException(); }
	public double getConnectedParticlesRange() { throw new UnsupportedOperationException(); }
	public void updateConnectedPlayers(ServerWorld world, BlockPos pos, VaultServerData serverData, VaultConfig config, double radius) { throw new UnsupportedOperationException(); }
	private void markDirty() { throw new UnsupportedOperationException(); }
	public void copyFrom(VaultSharedData data) { throw new UnsupportedOperationException(); }
}
