package net.minecraft.village.raid;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.SharedConstants;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.block.entity.BannerPatterns;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Rarity;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LocalDifficulty;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Raid {
	public static SpawnLocation RAVAGER_SPAWN_LOCATION;
	public static MapCodec<Raid> CODEC;
	private static int MAX_WAVE_COUNT_HARD;
	private static int RAIDERS_REMAINING_THRESHOLD;
	private static int SPAWN_RADIUS;
	private static int MAX_ACTIVE_TICKS;
	private static int MAX_SPAWN_FAILURES;
	private static int POST_RAID_VICTORY_TICKS;
	private static int DEFAULT_PRE_RAID_TICKS;
	private static int OUT_OF_RAID_COUNTER_MAX;
	private static int MAX_SPAWN_HEIGHT_DIFF;
	private static int SPAWN_LOCATION_CHECK_RADIUS;
	private static int SPAWN_LOCATION_RECALC_INTERVAL;
	private static int BAR_UPDATE_INTERVAL;
	private static float HORN_SOUND_DISTANCE;
	private static float HORN_SOUND_VOLUME;
	private static float SPAWN_RADIUS_SCALE;
	private static float SPAWN_RADIUS_OFFSET;
	public static int MAX_RAID_OMEN_LEVEL;
	public static int MAX_DESPAWN_COUNTER;
	public static int FINISH_COOLDOWN_MAX_TICKS;
	public static int MAX_BAD_OMEN_LEVEL;
	public static int SQUARED_RAID_CENTER_DISTANCE;
	public static int SQUARED_MAX_RAIDER_DISTANCE;
	private static Text EVENT_TEXT;
	private static Text VICTORY_TITLE;
	private static Text DEFEAT_TITLE;
	private static Text OMINOUS_BANNER_TRANSLATION_KEY;
	private Map<Integer, RaiderEntity> waveToCaptain;
	private Map<Integer, Set<RaiderEntity>> waveToRaiders;
	private Set<UUID> heroesOfTheVillage;
	private ServerBossBar bar;
	private Random random;
	private int waveCount;
	private long ticksActive;
	private BlockPos center;
	private boolean started;
	private float totalHealth;
	private int raidOmenLevel;
	private boolean active;
	private int wavesSpawned;
	private int postRaidTicks;
	private int preRaidTicks;
	private Raid.Status status;
	private int finishCooldown;
	private Optional<BlockPos> preCalculatedRaidersSpawnLocation;
	public Raid(BlockPos center, Difficulty difficulty) { throw new UnsupportedOperationException(); }
	public Raid(boolean started, boolean active, long ticksActive, int raidOmenLevel, int wavesSpawned, int preRaidTicks, int postRaidTicks, float totalHealth, int waveCount, Raid.Status status, BlockPos center, Set<UUID> heroesOfTheVillage) { throw new UnsupportedOperationException(); }
	public boolean isFinished() { throw new UnsupportedOperationException(); }
	public boolean isPreRaid() { throw new UnsupportedOperationException(); }
	public boolean hasSpawned() { throw new UnsupportedOperationException(); }
	public boolean hasStopped() { throw new UnsupportedOperationException(); }
	public boolean hasWon() { throw new UnsupportedOperationException(); }
	public boolean hasLost() { throw new UnsupportedOperationException(); }
	public float getTotalHealth() { throw new UnsupportedOperationException(); }
	public Set<RaiderEntity> getAllRaiders() { throw new UnsupportedOperationException(); }
	public boolean hasStarted() { throw new UnsupportedOperationException(); }
	public int getGroupsSpawned() { throw new UnsupportedOperationException(); }
	private Predicate<ServerPlayerEntity> isInRaidDistance() { throw new UnsupportedOperationException(); }
	private void updateBarToPlayers(ServerWorld world) { throw new UnsupportedOperationException(); }
	public int getMaxAcceptableBadOmenLevel() { throw new UnsupportedOperationException(); }
	public int getBadOmenLevel() { throw new UnsupportedOperationException(); }
	public void setBadOmenLevel(int badOmenLevel) { throw new UnsupportedOperationException(); }
	public boolean start(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void invalidate() { throw new UnsupportedOperationException(); }
	public void tick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickOngoing(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickPreRaid(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void updateBarName(int raiderCount) { throw new UnsupportedOperationException(); }
	private void trySpawnWaves(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickVictory(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickFinished(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void moveRaidCenter(ServerWorld world) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> getRaidersSpawnLocation(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean shouldSpawnMoreGroups() { throw new UnsupportedOperationException(); }
	private boolean hasSpawnedFinalWave() { throw new UnsupportedOperationException(); }
	private boolean hasExtraWave() { throw new UnsupportedOperationException(); }
	private boolean hasSpawnedExtraWave() { throw new UnsupportedOperationException(); }
	private boolean isSpawningExtraWave() { throw new UnsupportedOperationException(); }
	private void removeObsoleteRaiders(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void playRaidHorn(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void spawnNextWave(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private RaiderEntity spawnRavagerRider(ServerWorld world, int wave, int riderIndex) { throw new UnsupportedOperationException(); }
	public void addRaider(ServerWorld world, int wave, RaiderEntity raider, BlockPos pos, boolean existing) { throw new UnsupportedOperationException(); }
	public void updateBar() { throw new UnsupportedOperationException(); }
	public float getCurrentRaiderHealth() { throw new UnsupportedOperationException(); }
	private boolean canSpawnRaiders() { throw new UnsupportedOperationException(); }
	public int getRaiderCount() { throw new UnsupportedOperationException(); }
	public void removeFromWave(ServerWorld world, RaiderEntity raider, boolean countHealth) { throw new UnsupportedOperationException(); }
	private void markDirty(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static ItemStack createOminousBanner(RegistryEntryLookup<BannerPattern> bannerPatternLookup) { throw new UnsupportedOperationException(); }
	public RaiderEntity getCaptain(int wave) { throw new UnsupportedOperationException(); }
	private BlockPos findRandomRaidersSpawnLocation(ServerWorld world, int proximity) { throw new UnsupportedOperationException(); }
	private boolean addToWave(ServerWorld world, int wave, RaiderEntity raider) { throw new UnsupportedOperationException(); }
	public boolean addToWave(ServerWorld world, int wave, RaiderEntity raider, boolean countHealth) { throw new UnsupportedOperationException(); }
	public void setWaveCaptain(int wave, RaiderEntity entity) { throw new UnsupportedOperationException(); }
	public void removeLeader(int wave) { throw new UnsupportedOperationException(); }
	public BlockPos getCenter() { throw new UnsupportedOperationException(); }
	private void setCenter(BlockPos center) { throw new UnsupportedOperationException(); }
	private int getCount(Raid.Member member, int wave, boolean extra) { throw new UnsupportedOperationException(); }
	private int getBonusCount(Raid.Member member, Random random, int wave, LocalDifficulty localDifficulty, boolean extra) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public int getMaxWaves(Difficulty difficulty) { throw new UnsupportedOperationException(); }
	public float getEnchantmentChance() { throw new UnsupportedOperationException(); }
	public void addHero(Entity entity) { throw new UnsupportedOperationException(); }
	enum Member {
		VINDICATOR, EVOKER, PILLAGER, WITCH, RAVAGER;
		Member() {}
		static Raid.Member[] VALUES;
		public EntityType<? extends RaiderEntity> type;
		public int[] countInWave;
		Member(EntityType<? extends RaiderEntity> type, int[] countInWave) { throw new UnsupportedOperationException(); }
	}
	enum Status implements StringIdentifiable {
		ONGOING, VICTORY, LOSS, STOPPED;
		Status() {}
		public static Codec<Raid.Status> CODEC;
		private String id;
		Status(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public Raid() {}
}
