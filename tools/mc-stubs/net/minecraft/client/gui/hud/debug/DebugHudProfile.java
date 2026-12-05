package net.minecraft.client.gui.hud.debug;

import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.Map.Entry;

public class DebugHudProfile {
	private static Logger LOGGER;
	private static int PROFILE_COLOR;
	private Map<Identifier, DebugHudEntryVisibility> visibilityMap;
	private List<Identifier> visibleEntries;
	private boolean f3Enabled;
	private DebugProfileType type;
	private File file;
	private long version;
	private Codec<DebugHudProfile.Serialization> codec;
	public DebugHudProfile(File file) { throw new UnsupportedOperationException(); }
	public void readProfileFile() { throw new UnsupportedOperationException(); }
	public void setProfileType(DebugProfileType profileType) { throw new UnsupportedOperationException(); }
	private void setToDefault() { throw new UnsupportedOperationException(); }
	public DebugHudEntryVisibility getVisibility(Identifier entryId) { throw new UnsupportedOperationException(); }
	public boolean isEntryVisible(Identifier entryId) { throw new UnsupportedOperationException(); }
	public void setEntryVisibility(Identifier entryId, DebugHudEntryVisibility visibility) { throw new UnsupportedOperationException(); }
	public boolean toggleVisibility(Identifier entryId) { throw new UnsupportedOperationException(); }
	public Collection<Identifier> getVisibleEntries() { throw new UnsupportedOperationException(); }
	public void toggleF3Enabled() { throw new UnsupportedOperationException(); }
	public void setF3Enabled(boolean enabled) { throw new UnsupportedOperationException(); }
	public boolean isF3Enabled() { throw new UnsupportedOperationException(); }
	public void updateVisibleEntries() { throw new UnsupportedOperationException(); }
	public long getVersion() { throw new UnsupportedOperationException(); }
	public boolean profileTypeMatches(DebugProfileType profileType) { throw new UnsupportedOperationException(); }
	public void saveProfileFile() { throw new UnsupportedOperationException(); }
	record Serialization(Optional<DebugProfileType> profile, Optional<Map<Identifier, DebugHudEntryVisibility>> custom) {
		private static Codec<Map<Identifier, DebugHudEntryVisibility>> VISIBILITY_MAP_CODEC;
		public static Codec<DebugHudProfile.Serialization> CODEC;
	}
	public DebugHudProfile() {}
}
