package net.minecraft.client.resource.waypoint;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import java.util.List;

public record WaypointStyleAsset(int nearDistance, int farDistance, List<Identifier> sprites, List<Identifier> spriteLocations) {
	public static String LOCATOR_BAR_DOT_PATH;
	public static int DEFAULT_NEAR_DISTANCE;
	public static int DEFAULT_FAR_DISTANCE;
	private static Codec<Integer> DISTANCE_CODEC;
	public static Codec<WaypointStyleAsset> CODEC;
	public DataResult<WaypointStyleAsset> validate() { throw new UnsupportedOperationException(); }
	public Identifier getSpriteForDistance(float distance) { throw new UnsupportedOperationException(); }
}
