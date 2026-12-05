package net.minecraft.client.texture;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.MapColor;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Identifier;

public class MapTextureManager implements AutoCloseable {
	private static int MAP_SIZE;
	private Int2ObjectMap<MapTextureManager.MapTexture> texturesByMapId;
	public TextureManager textureManager;
	public MapTextureManager(TextureManager textureManager) { throw new UnsupportedOperationException(); }
	public void setNeedsUpdate(MapIdComponent mapIdComponent, MapState mapState) { throw new UnsupportedOperationException(); }
	public Identifier getTextureId(MapIdComponent mapIdComponent, MapState mapState) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	private MapTextureManager.MapTexture getMapTexture(MapIdComponent mapId, MapState mapState) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	class MapTexture implements AutoCloseable {
		private MapState state;
		private NativeImageBackedTexture texture;
		private boolean needsUpdate;
		public Identifier textureId;
		public MapTexture(int id, MapState state) { throw new UnsupportedOperationException(); }
		void setState(MapState state) { throw new UnsupportedOperationException(); }
		public void setNeedsUpdate() { throw new UnsupportedOperationException(); }
		void updateTexture() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public MapTexture() {}
	}
	public MapTextureManager() {}
}
