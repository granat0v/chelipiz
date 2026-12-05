package net.minecraft.client.sound;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.ALC10;
import org.slf4j.Logger;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioFormat.Encoding;

public class AlUtil {
	private static Logger LOGGER;
	private static int MONO_8_BIT_FORMAT;
	private static int MONO_16_BIT_FORMAT;
	private static int STEREO_8_BIT_FORMAT;
	private static int STEREO_16_BIT_FORMAT;
	private static int MONO_CHANNELS;
	private static int STEREO_CHANNELS;
	private static int BITS_8;
	private static int BITS_16;
	private static String getErrorMessage(int errorCode) { throw new UnsupportedOperationException(); }
	static boolean checkErrors(String sectionName) { throw new UnsupportedOperationException(); }
	private static String getAlcErrorMessage(int errorCode) { throw new UnsupportedOperationException(); }
	static boolean checkAlcErrors(long deviceHandle, String sectionName) { throw new UnsupportedOperationException(); }
	static int getFormatId(AudioFormat format) { throw new UnsupportedOperationException(); }
}
