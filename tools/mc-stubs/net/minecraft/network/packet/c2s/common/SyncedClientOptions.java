package net.minecraft.network.packet.c2s.common;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.message.ChatVisibility;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.util.Arm;

public record SyncedClientOptions(String language, int viewDistance, ChatVisibility chatVisibility, boolean chatColorsEnabled, int playerModelParts, Arm mainArm, boolean filtersText, boolean allowsServerListing, ParticlesMode particleStatus) {
	public static int MAX_LANGUAGE_CODE_LENGTH;
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static SyncedClientOptions createDefault() { throw new UnsupportedOperationException(); }
}
