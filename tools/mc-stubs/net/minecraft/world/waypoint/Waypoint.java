package net.minecraft.world.waypoint;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.Item;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public interface Waypoint {
	public static final int DEFAULT_PLAYER_RANGE = 0;
	public static final EntityAttributeModifier DISABLE_TRACKING = null;
	static Item.Settings disableTracking(Item.Settings settings) { throw new UnsupportedOperationException(); }
	class Config {
		public static Codec<Config> CODEC;
		public static PacketCodec<ByteBuf, Config> PACKET_CODEC;
		public static Config DEFAULT;
		public RegistryKey<WaypointStyle> style;
		public Optional<Integer> color;
		public Config() { throw new UnsupportedOperationException(); }
		public Config(RegistryKey<WaypointStyle> style, Optional<Integer> color) { throw new UnsupportedOperationException(); }
		public boolean hasCustomStyle() { throw new UnsupportedOperationException(); }
		public Config withTeamColorOf(LivingEntity entity) { throw new UnsupportedOperationException(); }
		public void copyFrom(Config other) { throw new UnsupportedOperationException(); }
		private RegistryKey<WaypointStyle> getStyle() { throw new UnsupportedOperationException(); }
	}
}
