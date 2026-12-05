package net.minecraft.client.util;

import com.mojang.blaze3d.platform.GLX;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.Pointer;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Untracker {
	private static MethodHandle ALLOCATOR_UNTRACK;
	public static void untrack(long address) { throw new UnsupportedOperationException(); }
	public static void untrack(Pointer pointer) { throw new UnsupportedOperationException(); }
}
