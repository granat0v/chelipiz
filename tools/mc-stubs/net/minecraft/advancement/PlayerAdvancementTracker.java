package net.minecraft.advancement;

import com.google.gson.*;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.advancement.criterion.Criterion;
import net.minecraft.advancement.criterion.CriterionConditions;
import net.minecraft.advancement.criterion.CriterionProgress;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SelectAdvancementTabS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.ServerAdvancementLoader;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.path.PathUtil;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;

public class PlayerAdvancementTracker {
	private static Logger LOGGER;
	private static Gson GSON;
	private static int ADVANCEMENTS_DATA_VERSION;
	private PlayerManager playerManager;
	private Path filePath;
	private AdvancementManager advancementManager;
	private Map<AdvancementEntry, AdvancementProgress> progress;
	private Set<AdvancementEntry> visibleAdvancements;
	private Set<AdvancementEntry> progressUpdates;
	private Set<PlacedAdvancement> updatedRoots;
	private ServerPlayerEntity owner;
	private AdvancementEntry currentDisplayTab;
	private boolean dirty;
	private Codec<ProgressMap> progressMapCodec;
	public PlayerAdvancementTracker(DataFixer dataFixer, PlayerManager playerManager, ServerAdvancementLoader advancementLoader, Path filePath, ServerPlayerEntity owner) { throw new UnsupportedOperationException(); }
	public void setOwner(ServerPlayerEntity owner) { throw new UnsupportedOperationException(); }
	public void clearCriteria() { throw new UnsupportedOperationException(); }
	public void reload(ServerAdvancementLoader advancementLoader) { throw new UnsupportedOperationException(); }
	private void beginTrackingAllAdvancements(ServerAdvancementLoader advancementLoader) { throw new UnsupportedOperationException(); }
	private void rewardEmptyAdvancements(ServerAdvancementLoader advancementLoader) { throw new UnsupportedOperationException(); }
	private void load(ServerAdvancementLoader advancementLoader) { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	private void loadProgressMap(ServerAdvancementLoader loader, ProgressMap progressMap) { throw new UnsupportedOperationException(); }
	private ProgressMap createProgressMap() { throw new UnsupportedOperationException(); }
	public boolean grantCriterion(AdvancementEntry advancement, String criterionName) { throw new UnsupportedOperationException(); }
	public boolean revokeCriterion(AdvancementEntry advancement, String criterionName) { throw new UnsupportedOperationException(); }
	private void onStatusUpdate(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	private void beginTracking(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	private <T extends CriterionConditions>void beginTracking(AdvancementEntry advancement, String id, AdvancementCriterion<T> criterion) { throw new UnsupportedOperationException(); }
	private void endTrackingCompleted(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	private <T extends CriterionConditions>void endTrackingCompleted(AdvancementEntry advancement, String id, AdvancementCriterion<T> criterion) { throw new UnsupportedOperationException(); }
	public void sendUpdate(ServerPlayerEntity player, boolean showToast) { throw new UnsupportedOperationException(); }
	public void setDisplayTab(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public AdvancementProgress getProgress(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	private void initProgress(AdvancementEntry advancement, AdvancementProgress advancementProgress) { throw new UnsupportedOperationException(); }
	private void calculateDisplay(PlacedAdvancement root, Set<AdvancementEntry> added, Set<Identifier> removed) { throw new UnsupportedOperationException(); }
	record ProgressMap(Map<Identifier, AdvancementProgress> map) {
		public static Codec<ProgressMap> CODEC;
		public void forEach(BiConsumer<Identifier, AdvancementProgress> consumer) { throw new UnsupportedOperationException(); }
	}
	public PlayerAdvancementTracker() {}
}
