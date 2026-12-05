package net.minecraft.client.realms.dto;

import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.mojang.logging.LogUtils;
import com.mojang.util.UUIDTypeAdapter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.realms.CheckedGson;
import net.minecraft.client.realms.RealmsSerializable;
import net.minecraft.client.realms.util.DontSerialize;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class RealmsServer extends ValueObject implements RealmsSerializable {
	private static Logger LOGGER;
	private static long NO_PARENT_ID;
	private static int SLOT_COUNT;
	public static Text REALM_CLOSED_TEXT;
	public long id;
	public String remoteSubscriptionId;
	public String name;
	public String description;
	public RealmsServer.State state;
	public String owner;
	public UUID ownerUUID;
	public List<PlayerInfo> players;
	private List<RealmsSlot> emptySlots;
	public Map<Integer, RealmsSlot> slots;
	public boolean expired;
	public boolean expiredTrial;
	public int daysLeft;
	public RealmsServer.WorldType worldType;
	public boolean hardcore;
	public int gameMode;
	public int activeSlot;
	public String minigameName;
	public int minigameId;
	public String minigameImage;
	public long parentWorldId;
	public String parentWorldName;
	public String activeVersion;
	public RealmsServer.Compatibility compatibility;
	public RealmsRegionSelectionPreference regionSelectionPreference;
	public String getDescription() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String getMinigameName() { throw new UnsupportedOperationException(); }
	public void setName(String name) { throw new UnsupportedOperationException(); }
	public void setDescription(String description) { throw new UnsupportedOperationException(); }
	public static RealmsServer parse(CheckedGson gson, String json) { throw new UnsupportedOperationException(); }
	public static void replaceNullsWithDefaults(RealmsServer server) { throw new UnsupportedOperationException(); }
	private static void sortInvited(RealmsServer server) { throw new UnsupportedOperationException(); }
	private static void populateSlots(RealmsServer server) { throw new UnsupportedOperationException(); }
	private static List<RealmsSlot> getEmptySlots() { throw new UnsupportedOperationException(); }
	public boolean isCompatible() { throw new UnsupportedOperationException(); }
	public boolean needsUpgrade() { throw new UnsupportedOperationException(); }
	public boolean needsDowngrade() { throw new UnsupportedOperationException(); }
	public boolean shouldAllowPlay() { throw new UnsupportedOperationException(); }
	private boolean isPlayerOwner() { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public RealmsServer copy() { throw new UnsupportedOperationException(); }
	public Map<Integer, RealmsSlot> cloneSlots(Map<Integer, RealmsSlot> source) { throw new UnsupportedOperationException(); }
	public boolean isPrerelease() { throw new UnsupportedOperationException(); }
	public boolean isMinigame() { throw new UnsupportedOperationException(); }
	public String getWorldName(int slotId) { throw new UnsupportedOperationException(); }
	public ServerInfo createServerInfo(String address) { throw new UnsupportedOperationException(); }
	public enum Compatibility {
		UNVERIFIABLE, INCOMPATIBLE, RELEASE_TYPE_INCOMPATIBLE, NEEDS_DOWNGRADE, NEEDS_UPGRADE, COMPATIBLE;
		public boolean isCompatible() { throw new UnsupportedOperationException(); }
		public boolean needsUpgrade() { throw new UnsupportedOperationException(); }
		public boolean needsDowngrade() { throw new UnsupportedOperationException(); }
	}
	public static class McoServerComparator implements Comparator<RealmsServer> {
		private String refOwner;
		public McoServerComparator(String owner) { throw new UnsupportedOperationException(); }
		public int compare(RealmsServer first, RealmsServer second) { throw new UnsupportedOperationException(); }
		public McoServerComparator() {}
	}
	public enum State {
		CLOSED, OPEN, UNINITIALIZED;
	}
	public enum WorldType {
		NORMAL, MINIGAME, ADVENTUREMAP, EXPERIENCE, INSPIRATION, UNKNOWN;
		WorldType() {}
		private static String TRANSLATION_PREFIX;
		private Text displayText;
		WorldType(String translationSuffix) { throw new UnsupportedOperationException(); }
		public Text getDisplayText() { throw new UnsupportedOperationException(); }
	}
}
