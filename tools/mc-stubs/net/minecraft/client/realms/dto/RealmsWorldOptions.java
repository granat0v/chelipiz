package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.CheckedGson;
import net.minecraft.client.realms.RealmsSerializable;
import net.minecraft.client.realms.util.DontSerialize;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.util.StringHelper;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.level.LevelInfo;
import org.jspecify.annotations.Nullable;

public class RealmsWorldOptions extends ValueObject implements RealmsSerializable {
	public int spawnProtection;
	public boolean forceGameMode;
	public int difficulty;
	public int gameMode;
	private String slotName;
	public String version;
	public RealmsServer.Compatibility compatibility;
	public long templateId;
	public String templateImage;
	public boolean empty;
	public RealmsWorldOptions() { throw new UnsupportedOperationException(); }
	public RealmsWorldOptions(int i, int j, int spawnProtection, boolean bl, String string, String string2, RealmsServer.Compatibility compatibility) { throw new UnsupportedOperationException(); }
	public static RealmsWorldOptions getDefaults() { throw new UnsupportedOperationException(); }
	public static RealmsWorldOptions create(GameMode gameMode, Difficulty difficulty, boolean bl, String string, String string2) { throw new UnsupportedOperationException(); }
	public static RealmsWorldOptions create(LevelInfo levelInfo, String string) { throw new UnsupportedOperationException(); }
	public static RealmsWorldOptions getEmptyDefaults() { throw new UnsupportedOperationException(); }
	public void setEmpty(boolean empty) { throw new UnsupportedOperationException(); }
	public static RealmsWorldOptions fromJson(CheckedGson gson, String json) { throw new UnsupportedOperationException(); }
	private static void replaceNullsWithDefaults(RealmsWorldOptions options) { throw new UnsupportedOperationException(); }
	public String getSlotName(int index) { throw new UnsupportedOperationException(); }
	public String getDefaultSlotName(int index) { throw new UnsupportedOperationException(); }
	public RealmsWorldOptions copy() { throw new UnsupportedOperationException(); }
}
