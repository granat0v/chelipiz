package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.network.encryption.PlayerPublicKey;
import net.minecraft.network.encryption.PublicPlayerSession;
import net.minecraft.network.message.MessageVerifier;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public class PlayerListEntry {
	private GameProfile profile;
	private Supplier<SkinTextures> texturesSupplier;
	private GameMode gameMode;
	private int latency;
	private Text displayName;
	private boolean showHat;
	private PublicPlayerSession session;
	private MessageVerifier messageVerifier;
	private int listOrder;
	public PlayerListEntry(GameProfile profile, boolean secureChatEnforced) { throw new UnsupportedOperationException(); }
	public GameProfile getProfile() { throw new UnsupportedOperationException(); }
	public PublicPlayerSession getSession() { throw new UnsupportedOperationException(); }
	public MessageVerifier getMessageVerifier() { throw new UnsupportedOperationException(); }
	public boolean hasPublicKey() { throw new UnsupportedOperationException(); }
	protected void setSession(PublicPlayerSession session) { throw new UnsupportedOperationException(); }
	protected void resetSession(boolean secureChatEnforced) { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	protected void setGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public int getLatency() { throw new UnsupportedOperationException(); }
	protected void setLatency(int latency) { throw new UnsupportedOperationException(); }
	public SkinTextures getSkinTextures() { throw new UnsupportedOperationException(); }
	public Team getScoreboardTeam() { throw new UnsupportedOperationException(); }
	public void setDisplayName(Text displayName) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public void setShowHat(boolean showHat) { throw new UnsupportedOperationException(); }
	public boolean shouldShowHat() { throw new UnsupportedOperationException(); }
	public void setListOrder(int listOrder) { throw new UnsupportedOperationException(); }
	public int getListOrder() { throw new UnsupportedOperationException(); }
	private static Supplier<SkinTextures> createTexturesSupplier(GameProfile profile) { throw new UnsupportedOperationException(); }
	private static MessageVerifier getInitialVerifier(boolean secureChatEnforced) { throw new UnsupportedOperationException(); }
	public PlayerListEntry() {}
}
