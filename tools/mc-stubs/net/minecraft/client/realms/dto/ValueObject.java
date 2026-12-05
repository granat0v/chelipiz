package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public abstract class ValueObject {
	public String toString() { throw new UnsupportedOperationException(); }
	private static String getName(Field f) { throw new UnsupportedOperationException(); }
	private static boolean isStatic(Field f) { throw new UnsupportedOperationException(); }
}
