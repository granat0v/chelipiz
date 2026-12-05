package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public interface ClientPlayerLikeEntity {
	ClientPlayerLikeState getState();
	SkinTextures getSkin();
	Text getMannequinName();
	ParrotEntity.Variant getShoulderParrotVariant(boolean leftShoulder);
	boolean hasExtraEars();
}
