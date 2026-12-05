package net.minecraft.entity.boss;

import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.MathHelper;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class CommandBossBar extends ServerBossBar {
	private static int DEFAULT_MAX_VALUE;
	private Identifier id;
	private Set<UUID> playerUuids;
	private int value;
	private int maxValue;
	public CommandBossBar(Identifier id, Text displayName) { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public void addPlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void addPlayer(UUID uuid) { throw new UnsupportedOperationException(); }
	public void removePlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clearPlayers() { throw new UnsupportedOperationException(); }
	public int getValue() { throw new UnsupportedOperationException(); }
	public int getMaxValue() { throw new UnsupportedOperationException(); }
	public void setValue(int value) { throw new UnsupportedOperationException(); }
	public void setMaxValue(int maxValue) { throw new UnsupportedOperationException(); }
	public final Text toHoverableText() { throw new UnsupportedOperationException(); }
	public boolean addPlayers(Collection<ServerPlayerEntity> players) { throw new UnsupportedOperationException(); }
	public static CommandBossBar fromSerialized(Identifier id, Serialized serialized) { throw new UnsupportedOperationException(); }
	public Serialized toSerialized() { throw new UnsupportedOperationException(); }
	public void onPlayerConnect(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onPlayerDisconnect(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public record Serialized(Text name, boolean visible, int value, int max, BossBar.Color color, BossBar.Style overlay, boolean darkenScreen, boolean playBossMusic, boolean createWorldFog, Set<UUID> players) {
		public static Codec<Serialized> CODEC;
	}
	public CommandBossBar() {}
}
