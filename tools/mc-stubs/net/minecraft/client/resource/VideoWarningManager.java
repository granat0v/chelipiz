package net.minecraft.client.resource;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.ScopedProfiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VideoWarningManager extends SinglePreparationResourceReloader<VideoWarningManager.WarningPatternLoader> {
	private static Logger LOGGER;
	private static Identifier GPU_WARNLIST_ID;
	private ImmutableMap<String, String> warnings;
	private boolean warningScheduled;
	private boolean warned;
	public boolean hasWarning() { throw new UnsupportedOperationException(); }
	public boolean canWarn() { throw new UnsupportedOperationException(); }
	public void scheduleWarning() { throw new UnsupportedOperationException(); }
	public void acceptAfterWarnings() { throw new UnsupportedOperationException(); }
	public boolean shouldWarn() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public String getRendererWarning() { throw new UnsupportedOperationException(); }
	public String getVersionWarning() { throw new UnsupportedOperationException(); }
	public String getVendorWarning() { throw new UnsupportedOperationException(); }
	public String getWarningsAsString() { throw new UnsupportedOperationException(); }
	protected VideoWarningManager.WarningPatternLoader prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected void apply(VideoWarningManager.WarningPatternLoader warningPatternLoader, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	private static void compilePatterns(JsonArray array, List<Pattern> patterns) { throw new UnsupportedOperationException(); }
	private static JsonObject loadWarnlist(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected static final class WarningPatternLoader {
		private List<Pattern> rendererPatterns;
		private List<Pattern> versionPatterns;
		private List<Pattern> vendorPatterns;
		public WarningPatternLoader(List<Pattern> rendererPatterns, List<Pattern> versionPatterns, List<Pattern> vendorPatterns) { throw new UnsupportedOperationException(); }
		private static String buildWarning(List<Pattern> warningPattern, String info) { throw new UnsupportedOperationException(); }
		ImmutableMap<String, String> buildWarnings() { throw new UnsupportedOperationException(); }
		public WarningPatternLoader() {}
	}
}
