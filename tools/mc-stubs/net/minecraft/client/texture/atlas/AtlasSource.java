package net.minecraft.client.texture.atlas;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.SpriteContents;
import net.minecraft.client.texture.SpriteOpener;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public interface AtlasSource {
	public static final ResourceFinder RESOURCE_FINDER = null;
	void load(ResourceManager resourceManager, AtlasSource.SpriteRegions regions);
	MapCodec<? extends AtlasSource> getCodec();
	public interface SpriteRegion extends AtlasSource.SpriteSource {
		default void close() { throw new UnsupportedOperationException(); }
	}
	public interface SpriteRegions {
		default void add(Identifier id, Resource resource) { throw new UnsupportedOperationException(); }
		void add(Identifier arg, AtlasSource.SpriteRegion region);
		void removeIf(Predicate<Identifier> predicate);
	}
	public interface SpriteSource {
		SpriteContents load(SpriteOpener spriteOpener);
	}
}
