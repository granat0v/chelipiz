package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public class PlayerEntityRenderState extends BipedEntityRenderState {
	public SkinTextures skinTextures;
	public float capeFlap;
	public float capeForwardTilt;
	public float capeSideTilt;
	public int stuckArrowCount;
	public int stingerCount;
	public boolean spectator;
	public boolean hatVisible;
	public boolean jacketVisible;
	public boolean leftPantsLegVisible;
	public boolean rightPantsLegVisible;
	public boolean leftSleeveVisible;
	public boolean rightSleeveVisible;
	public boolean capeVisible;
	public float glidingTicks;
	public boolean applyFlyingRotation;
	public float flyingRotation;
	public Text playerName;
	public ParrotEntity.Variant leftShoulderParrotVariant;
	public ParrotEntity.Variant rightShoulderParrotVariant;
	public int id;
	public boolean extraEars;
	public ItemRenderState spyglassState;
	public float getGlidingProgress() { throw new UnsupportedOperationException(); }
}
