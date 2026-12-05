package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;

public abstract class AbstractClientPlayerEntity extends PlayerEntity implements ClientPlayerLikeEntity {
	private PlayerListEntry playerListEntry;
	private boolean deadmau5;
	private ClientPlayerLikeState state;
	public AbstractClientPlayerEntity(ClientWorld world, GameProfile profile) { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	protected PlayerListEntry getPlayerListEntry() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void addDistanceMoved(float distanceMoved) { throw new UnsupportedOperationException(); }
	public ClientPlayerLikeState getState() { throw new UnsupportedOperationException(); }
	public Text getMannequinName() { throw new UnsupportedOperationException(); }
	public SkinTextures getSkin() { throw new UnsupportedOperationException(); }
	public ParrotEntity.Variant getShoulderParrotVariant(boolean leftShoulder) { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void tickPlayerMovement() { throw new UnsupportedOperationException(); }
	public float getFovMultiplier(boolean firstPerson, float fovEffectScale) { throw new UnsupportedOperationException(); }
	public boolean hasExtraEars() { throw new UnsupportedOperationException(); }
	public AbstractClientPlayerEntity() {}
}
