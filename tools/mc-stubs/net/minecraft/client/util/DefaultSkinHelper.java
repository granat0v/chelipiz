package net.minecraft.client.util;

import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;
import java.util.UUID;

public class DefaultSkinHelper {
	private static int STEVE_INDEX;
	private static SkinTextures[] SKINS;
	public static Identifier getTexture() { throw new UnsupportedOperationException(); }
	public static SkinTextures getSteve() { throw new UnsupportedOperationException(); }
	public static SkinTextures getSkinTextures(UUID uuid) { throw new UnsupportedOperationException(); }
	public static SkinTextures getSkinTextures(GameProfile profile) { throw new UnsupportedOperationException(); }
	private static SkinTextures createSkinTextures(String texture, PlayerSkinType type) { throw new UnsupportedOperationException(); }
}
