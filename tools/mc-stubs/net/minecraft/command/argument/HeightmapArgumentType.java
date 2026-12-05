package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.serialization.Codec;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.world.Heightmap;
import java.util.Arrays;
import java.util.Locale;

public class HeightmapArgumentType extends EnumArgumentType<Heightmap.Type> {
	private static Codec<Heightmap.Type> HEIGHTMAP_CODEC;
	private static Heightmap.Type[] getHeightmapTypes() { throw new UnsupportedOperationException(); }
	public HeightmapArgumentType() { throw new UnsupportedOperationException(); }
	public static HeightmapArgumentType heightmap() { throw new UnsupportedOperationException(); }
	public static Heightmap.Type getHeightmap(CommandContext<ServerCommandSource> context, String id) { throw new UnsupportedOperationException(); }
	protected String transformValueName(String name) { throw new UnsupportedOperationException(); }
}
