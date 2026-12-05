package net.minecraft.command.permission;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum PermissionLevel implements StringIdentifiable {
	ALL, MODERATORS, GAMEMASTERS, ADMINS, OWNERS;
	PermissionLevel() {}
	public static Codec<PermissionLevel> CODEC;
	private static IntFunction<PermissionLevel> BY_LEVEL;
	public static Codec<PermissionLevel> NUMERIC_CODEC;
	private String name;
	private int level;
	PermissionLevel(String name, int level) { throw new UnsupportedOperationException(); }
	public boolean isAtLeast(PermissionLevel other) { throw new UnsupportedOperationException(); }
	public static PermissionLevel fromLevel(int level) { throw new UnsupportedOperationException(); }
	public int getLevel() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
