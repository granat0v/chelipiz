package net.minecraft.client.realms.util;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.Map;

public class RealmsTextureManager {
	private static Map<String, RealmsTextureManager.RealmsTexture> TEXTURES;
	private static Logger LOGGER;
	private static Identifier ISLES;
	public static Identifier getTextureId(String id, String image) { throw new UnsupportedOperationException(); }
	private static Identifier getTextureIdInternal(String id, String image) { throw new UnsupportedOperationException(); }
	private static NativeImage loadImage(String image) { throw new UnsupportedOperationException(); }
	public record RealmsTexture(String image, Identifier textureId) {
	}
}
