package net.minecraft.client.font;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.freetype.FT_Vector;
import org.lwjgl.util.freetype.FreeType;
import org.slf4j.Logger;

public class FreeTypeUtil {
	private static Logger LOGGER;
	private static float FREETYPE_SCALE;
	public static Object LOCK;
	private static long freeType;
	public static long initialize() { throw new UnsupportedOperationException(); }
	public static void checkFatalError(int code, String description) { throw new UnsupportedOperationException(); }
	public static boolean checkError(int code, String description) { throw new UnsupportedOperationException(); }
	private static String getErrorMessage(int code) { throw new UnsupportedOperationException(); }
	public static FT_Vector set(FT_Vector vec, float x, float y) { throw new UnsupportedOperationException(); }
	public static float getX(FT_Vector vec) { throw new UnsupportedOperationException(); }
	public static void release() { throw new UnsupportedOperationException(); }
}
