package net.minecraft.world.level.storage;

import net.minecraft.GameVersion;
import net.minecraft.SharedConstants;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringHelper;
import net.minecraft.world.GameMode;
import net.minecraft.world.level.LevelInfo;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;

public class LevelSummary implements Comparable<LevelSummary> {
	public static Text SELECT_WORLD_TEXT;
	private LevelInfo levelInfo;
	private SaveVersionInfo versionInfo;
	private String name;
	private boolean requiresConversion;
	private boolean locked;
	private boolean experimental;
	private Path iconPath;
	private Text details;
	public LevelSummary(LevelInfo levelInfo, SaveVersionInfo versionInfo, String name, boolean requiresConversion, boolean locked, boolean experimental, Path iconPath) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String getDisplayName() { throw new UnsupportedOperationException(); }
	public Path getIconPath() { throw new UnsupportedOperationException(); }
	public boolean requiresConversion() { throw new UnsupportedOperationException(); }
	public boolean isExperimental() { throw new UnsupportedOperationException(); }
	public long getLastPlayed() { throw new UnsupportedOperationException(); }
	public int compareTo(LevelSummary other) { throw new UnsupportedOperationException(); }
	public LevelInfo getLevelInfo() { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public boolean hasCheats() { throw new UnsupportedOperationException(); }
	public MutableText getVersion() { throw new UnsupportedOperationException(); }
	public SaveVersionInfo getVersionInfo() { throw new UnsupportedOperationException(); }
	public boolean shouldPromptBackup() { throw new UnsupportedOperationException(); }
	public boolean wouldBeDowngraded() { throw new UnsupportedOperationException(); }
	public ConversionWarning getConversionWarning() { throw new UnsupportedOperationException(); }
	public boolean isLocked() { throw new UnsupportedOperationException(); }
	public boolean isUnavailable() { throw new UnsupportedOperationException(); }
	public boolean isVersionAvailable() { throw new UnsupportedOperationException(); }
	public Text getDetails() { throw new UnsupportedOperationException(); }
	private Text createDetails() { throw new UnsupportedOperationException(); }
	public Text getSelectWorldText() { throw new UnsupportedOperationException(); }
	public boolean isSelectable() { throw new UnsupportedOperationException(); }
	public boolean isImmediatelyLoadable() { throw new UnsupportedOperationException(); }
	public boolean isEditable() { throw new UnsupportedOperationException(); }
	public boolean isRecreatable() { throw new UnsupportedOperationException(); }
	public boolean isDeletable() { throw new UnsupportedOperationException(); }
	public enum ConversionWarning {
		NONE, DOWNGRADE, UPGRADE_TO_SNAPSHOT;
		ConversionWarning() {}
		private boolean backup;
		private boolean dangerous;
		private String translationKeySuffix;
		ConversionWarning(boolean backup, boolean dangerous, String translationKeySuffix) { throw new UnsupportedOperationException(); }
		public boolean promptsBackup() { throw new UnsupportedOperationException(); }
		public boolean isDangerous() { throw new UnsupportedOperationException(); }
		public String getTranslationKeySuffix() { throw new UnsupportedOperationException(); }
	}
	public static class RecoveryWarning extends LevelSummary {
		private static Text WARNING_TEXT;
		private static Text BUTTON_TEXT;
		private long lastPlayed;
		public RecoveryWarning(String name, Path iconPath, long lastPlayed) { throw new UnsupportedOperationException(); }
		public String getDisplayName() { throw new UnsupportedOperationException(); }
		public Text getDetails() { throw new UnsupportedOperationException(); }
		public long getLastPlayed() { throw new UnsupportedOperationException(); }
		public boolean isUnavailable() { throw new UnsupportedOperationException(); }
		public Text getSelectWorldText() { throw new UnsupportedOperationException(); }
		public boolean isSelectable() { throw new UnsupportedOperationException(); }
		public boolean isImmediatelyLoadable() { throw new UnsupportedOperationException(); }
		public boolean isEditable() { throw new UnsupportedOperationException(); }
		public boolean isRecreatable() { throw new UnsupportedOperationException(); }
		public RecoveryWarning() {}
	}
	public static class SymlinkLevelSummary extends LevelSummary {
		private static Text MORE_INFO_TEXT;
		private static Text TITLE_TEXT;
		public SymlinkLevelSummary(String name, Path iconPath) { throw new UnsupportedOperationException(); }
		public String getDisplayName() { throw new UnsupportedOperationException(); }
		public Text getDetails() { throw new UnsupportedOperationException(); }
		public long getLastPlayed() { throw new UnsupportedOperationException(); }
		public boolean isUnavailable() { throw new UnsupportedOperationException(); }
		public Text getSelectWorldText() { throw new UnsupportedOperationException(); }
		public boolean isSelectable() { throw new UnsupportedOperationException(); }
		public boolean isImmediatelyLoadable() { throw new UnsupportedOperationException(); }
		public boolean isEditable() { throw new UnsupportedOperationException(); }
		public boolean isRecreatable() { throw new UnsupportedOperationException(); }
		public SymlinkLevelSummary() {}
	}
	public LevelSummary() {}
}
