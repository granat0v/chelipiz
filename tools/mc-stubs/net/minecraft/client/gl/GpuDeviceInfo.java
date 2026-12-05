package net.minecraft.client.gl;

import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.systems.GpuDevice;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;

public class GpuDeviceInfo {
	private static List<String> OTHER_INTEL_DEVICES;
	private static List<String> ATOM_DEVICES;
	private static List<String> CELERON_DEVICES;
	private static List<String> PENTIUM_DEVICES;
	private static GpuDeviceInfo instance;
	private WeakReference<GpuDevice> device;
	private boolean requiresRecreateOnUploadToBuffer;
	private boolean shouldDisableArbDirectAccess;
	private boolean isAmdGpu;
	public GpuDeviceInfo(GpuDevice device) { throw new UnsupportedOperationException(); }
	public static GpuDeviceInfo get(GpuDevice device) { throw new UnsupportedOperationException(); }
	public boolean requiresRecreateOnUploadToBuffer() { throw new UnsupportedOperationException(); }
	public boolean shouldDisableArbDirectAccess() { throw new UnsupportedOperationException(); }
	public boolean isAmdGpu() { throw new UnsupportedOperationException(); }
	private static boolean requiresRecreateOnUploadToBuffer(GpuDevice device) { throw new UnsupportedOperationException(); }
	private static boolean shouldDisableArbDirectAccess(GpuDevice device) { throw new UnsupportedOperationException(); }
	private static boolean detectAmdGpu(GpuDevice gpuDevice) { throw new UnsupportedOperationException(); }
	public GpuDeviceInfo() {}
}
