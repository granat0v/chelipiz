package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.boss.BossBar;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketDecoder;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import java.util.UUID;

public class BossBarS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, BossBarS2CPacket> CODEC;
	private static int DARKEN_SKY_MASK;
	private static int DRAGON_MUSIC_MASK;
	private static int THICKEN_FOG_MASK;
	private UUID uuid;
	private BossBarS2CPacket.Action action;
	static BossBarS2CPacket.Action REMOVE_ACTION;
	public BossBarS2CPacket(UUID uuid, BossBarS2CPacket.Action action) { throw new UnsupportedOperationException(); }
	public BossBarS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public static BossBarS2CPacket add(BossBar bar) { throw new UnsupportedOperationException(); }
	public static BossBarS2CPacket remove(UUID uuid) { throw new UnsupportedOperationException(); }
	public static BossBarS2CPacket updateProgress(BossBar bar) { throw new UnsupportedOperationException(); }
	public static BossBarS2CPacket updateName(BossBar bar) { throw new UnsupportedOperationException(); }
	public static BossBarS2CPacket updateStyle(BossBar bar) { throw new UnsupportedOperationException(); }
	public static BossBarS2CPacket updateProperties(BossBar bar) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	static int maskProperties(boolean darkenSky, boolean dragonMusic, boolean thickenFog) { throw new UnsupportedOperationException(); }
	public PacketType<BossBarS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public void accept(BossBarS2CPacket.Consumer consumer) { throw new UnsupportedOperationException(); }
	interface Action {
		BossBarS2CPacket.Type getType();
		void accept(UUID uuid, BossBarS2CPacket.Consumer consumer);
		void toPacket(RegistryByteBuf buf);
	}
	static class AddAction implements BossBarS2CPacket.Action {
		private Text name;
		private float percent;
		private BossBar.Color color;
		private BossBar.Style style;
		private boolean darkenSky;
		private boolean dragonMusic;
		private boolean thickenFog;
		public AddAction(BossBar bar) { throw new UnsupportedOperationException(); }
		public AddAction(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public BossBarS2CPacket.Type getType() { throw new UnsupportedOperationException(); }
		public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) { throw new UnsupportedOperationException(); }
		public void toPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public AddAction() {}
	}
	public interface Consumer {
		default void add(UUID uuid, Text name, float percent, BossBar.Color color, BossBar.Style style, boolean darkenSky, boolean dragonMusic, boolean thickenFog) { throw new UnsupportedOperationException(); }
		default void remove(UUID uuid) { throw new UnsupportedOperationException(); }
		default void updateProgress(UUID uuid, float percent) { throw new UnsupportedOperationException(); }
		default void updateName(UUID uuid, Text name) { throw new UnsupportedOperationException(); }
		default void updateStyle(UUID id, BossBar.Color color, BossBar.Style style) { throw new UnsupportedOperationException(); }
		default void updateProperties(UUID uuid, boolean darkenSky, boolean dragonMusic, boolean thickenFog) { throw new UnsupportedOperationException(); }
	}
	enum Type {
		ADD, REMOVE, UPDATE_PROGRESS, UPDATE_NAME, UPDATE_STYLE, UPDATE_PROPERTIES;
		Type() {}
		public PacketDecoder<RegistryByteBuf, BossBarS2CPacket.Action> parser;
		Type(PacketDecoder<RegistryByteBuf, BossBarS2CPacket.Action> parser) { throw new UnsupportedOperationException(); }
	}
	record UpdateNameAction(Text name) implements BossBarS2CPacket.Action {
		public BossBarS2CPacket.Type getType() { throw new UnsupportedOperationException(); }
		public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) { throw new UnsupportedOperationException(); }
		public void toPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	}
	record UpdateProgressAction(float progress) implements BossBarS2CPacket.Action {
		public BossBarS2CPacket.Type getType() { throw new UnsupportedOperationException(); }
		public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) { throw new UnsupportedOperationException(); }
		public void toPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	}
	static class UpdatePropertiesAction implements BossBarS2CPacket.Action {
		private boolean darkenSky;
		private boolean dragonMusic;
		private boolean thickenFog;
		public UpdatePropertiesAction(boolean darkenSky, boolean dragonMusic, boolean thickenFog) { throw new UnsupportedOperationException(); }
		public UpdatePropertiesAction(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public BossBarS2CPacket.Type getType() { throw new UnsupportedOperationException(); }
		public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) { throw new UnsupportedOperationException(); }
		public void toPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public UpdatePropertiesAction() {}
	}
	static class UpdateStyleAction implements BossBarS2CPacket.Action {
		private BossBar.Color color;
		private BossBar.Style style;
		public UpdateStyleAction(BossBar.Color color, BossBar.Style style) { throw new UnsupportedOperationException(); }
		public UpdateStyleAction(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public BossBarS2CPacket.Type getType() { throw new UnsupportedOperationException(); }
		public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) { throw new UnsupportedOperationException(); }
		public void toPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public UpdateStyleAction() {}
	}
	public BossBarS2CPacket() {}
}
