package net.minecraft.command.permission;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public interface Permission {
	public static final Codec<Permission> UNABBREVIATED_CODEC = null;
	public static final Codec<Permission> CODEC = null;
	MapCodec<? extends Permission> getCodec();
	record Atom(Identifier id) implements Permission {
		public static MapCodec<Permission.Atom> CODEC;
		public MapCodec<Permission.Atom> getCodec() { throw new UnsupportedOperationException(); }
		public static Permission.Atom ofVanilla(String path) { throw new UnsupportedOperationException(); }
		public static Permission.Atom of(Identifier id) { throw new UnsupportedOperationException(); }
	}
	record Level(PermissionLevel level) implements Permission {
		public static MapCodec<Permission.Level> CODEC;
		public MapCodec<Permission.Level> getCodec() { throw new UnsupportedOperationException(); }
	}
}
