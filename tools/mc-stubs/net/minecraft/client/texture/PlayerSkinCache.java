package net.minecraft.client.texture;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderLayerSet;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.SkullBlockEntityRenderer;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.server.GameProfileResolver;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class PlayerSkinCache {
	public static RenderLayer DEFAULT_RENDER_LAYER;
	public static Duration TIME_TO_LIVE;
	private LoadingCache<ProfileComponent, CompletableFuture<Optional<Entry>>> fetchingCache;
	private LoadingCache<ProfileComponent, Entry> immediateCache;
	public TextureManager textureManager;
	public PlayerSkinProvider playerSkinProvider;
	public GameProfileResolver gameProfileResolver;
	public PlayerSkinCache(TextureManager textureManager, PlayerSkinProvider playerSkinProvider, GameProfileResolver gameProfileResolver) { throw new UnsupportedOperationException(); }
	public Entry get(ProfileComponent profile) { throw new UnsupportedOperationException(); }
	public Supplier<Entry> getSupplier(ProfileComponent profile) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Optional<Entry>> getFuture(ProfileComponent profile) { throw new UnsupportedOperationException(); }
	static RenderLayer getRenderLayer(SkinTextures skinTextures) { throw new UnsupportedOperationException(); }
	public final class Entry {
		private GameProfile profile;
		private SkinTextures textures;
		private RenderLayer renderLayer;
		private GpuTextureView textureView;
		private TextRenderLayerSet textRenderLayers;
		public Entry(GameProfile profile, SkinTextures textures, SkinTextures.SkinOverride skinOverride) { throw new UnsupportedOperationException(); }
		public GameProfile getProfile() { throw new UnsupportedOperationException(); }
		public SkinTextures getTextures() { throw new UnsupportedOperationException(); }
		public RenderLayer getRenderLayer() { throw new UnsupportedOperationException(); }
		public GpuTextureView getTextureView() { throw new UnsupportedOperationException(); }
		public TextRenderLayerSet getTextRenderLayers() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public PlayerSkinCache() {}
}
