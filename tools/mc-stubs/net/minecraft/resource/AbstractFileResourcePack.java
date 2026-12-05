package net.minecraft.resource;

import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.JsonHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public abstract class AbstractFileResourcePack implements ResourcePack {
	private static Logger LOGGER;
	private ResourcePackInfo info;
	public AbstractFileResourcePack(ResourcePackInfo info) { throw new UnsupportedOperationException(); }
	public <T>T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) throws IOException { throw new UnsupportedOperationException(); }
	public static <T>T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer, InputStream inputStream, ResourcePackInfo packInfo) { throw new UnsupportedOperationException(); }
	public ResourcePackInfo getInfo() { throw new UnsupportedOperationException(); }
	public AbstractFileResourcePack() {}
}
