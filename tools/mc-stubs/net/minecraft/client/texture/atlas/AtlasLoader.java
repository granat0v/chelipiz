package net.minecraft.client.texture.atlas;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Predicate;

public class AtlasLoader {
	private static Logger LOGGER;
	private static ResourceFinder FINDER;
	private List<AtlasSource> sources;
	public AtlasLoader(List<AtlasSource> sources) { throw new UnsupportedOperationException(); }
	public List<AtlasSource.SpriteSource> loadSources(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	public static AtlasLoader of(ResourceManager resourceManager, Identifier id) { throw new UnsupportedOperationException(); }
	public AtlasLoader() {}
}
