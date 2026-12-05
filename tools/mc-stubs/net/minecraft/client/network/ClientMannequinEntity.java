package net.minecraft.client.network;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.decoration.MannequinEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ClientMannequinEntity extends MannequinEntity implements ClientPlayerLikeEntity {
	private static Logger LOGGER;
	public static SkinTextures DEFAULT_TEXTURES;
	private ClientPlayerLikeState state;
	private PlayerSkinCache skinCache;
	private CompletableFuture<Optional<SkinTextures>> skinLookup;
	private SkinTextures skin;
	public static void setFactory(PlayerSkinCache cache) { throw new UnsupportedOperationException(); }
	public ClientMannequinEntity(World world, PlayerSkinCache skinCache) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public ClientPlayerLikeState getState() { throw new UnsupportedOperationException(); }
	public SkinTextures getSkin() { throw new UnsupportedOperationException(); }
	public Text getMannequinName() { throw new UnsupportedOperationException(); }
	public ParrotEntity.Variant getShoulderParrotVariant(boolean leftShoulder) { throw new UnsupportedOperationException(); }
	public boolean hasExtraEars() { throw new UnsupportedOperationException(); }
	private void refreshSkin() { throw new UnsupportedOperationException(); }
	public ClientMannequinEntity() {}
}
