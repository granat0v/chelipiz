package net.minecraft.block.vault;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.MathHelper;
import java.util.*;

public class VaultServerData {
	public static String SERVER_DATA_KEY;
	public static Codec<VaultServerData> codec;
	private static int MAX_STORED_REWARDED_PLAYERS;
	private Set<UUID> rewardedPlayers;
	private long stateUpdatingResumesAt;
	private List<ItemStack> itemsToEject;
	private long lastFailedUnlockTime;
	private int totalEjectionsNeeded;
	public boolean dirty;
	public VaultServerData(Set<UUID> rewardedPlayers, long stateUpdatingResumesAt, List<ItemStack> itemsToEject, int totalEjectionsNeeded) { throw new UnsupportedOperationException(); }
	public VaultServerData() { throw new UnsupportedOperationException(); }
	public void setLastFailedUnlockTime(long lastFailedUnlockTime) { throw new UnsupportedOperationException(); }
	public long getLastFailedUnlockTime() { throw new UnsupportedOperationException(); }
	public Set<UUID> getRewardedPlayers() { throw new UnsupportedOperationException(); }
	public boolean hasRewardedPlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void markPlayerAsRewarded(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public long getStateUpdatingResumeTime() { throw new UnsupportedOperationException(); }
	public void setStateUpdatingResumeTime(long stateUpdatingResumesAt) { throw new UnsupportedOperationException(); }
	public List<ItemStack> getItemsToEject() { throw new UnsupportedOperationException(); }
	public void finishEjecting() { throw new UnsupportedOperationException(); }
	public void setItemsToEject(List<ItemStack> itemsToEject) { throw new UnsupportedOperationException(); }
	public ItemStack getItemToDisplay() { throw new UnsupportedOperationException(); }
	public ItemStack getItemToEject() { throw new UnsupportedOperationException(); }
	public void copyFrom(VaultServerData data) { throw new UnsupportedOperationException(); }
	private void markDirty() { throw new UnsupportedOperationException(); }
	public float getEjectSoundPitchModifier() { throw new UnsupportedOperationException(); }
}
