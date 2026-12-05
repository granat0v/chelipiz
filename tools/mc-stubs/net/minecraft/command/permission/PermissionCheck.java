package net.minecraft.command.permission;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;

public interface PermissionCheck {
	public static final Codec<PermissionCheck> CODEC = null;
	boolean allows(PermissionPredicate permissions);
	MapCodec<? extends PermissionCheck> getCodec();
	class AlwaysPass implements PermissionCheck {
		public static PermissionCheck.AlwaysPass INSTANCE;
		public static MapCodec<PermissionCheck.AlwaysPass> CODEC;
		public AlwaysPass() { throw new UnsupportedOperationException(); }
		public boolean allows(PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
		public MapCodec<PermissionCheck.AlwaysPass> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Require(Permission permission) implements PermissionCheck {
		public static MapCodec<PermissionCheck.Require> CODEC;
		public MapCodec<PermissionCheck.Require> getCodec() { throw new UnsupportedOperationException(); }
		public boolean allows(PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	}
}
