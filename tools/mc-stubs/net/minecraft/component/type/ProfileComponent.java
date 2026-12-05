package net.minecraft.component.type;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.GameProfileResolver;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.Uuids;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public abstract class ProfileComponent implements TooltipAppender {
	private static Codec<ProfileComponent> COMPONENT_CODEC;
	public static Codec<ProfileComponent> CODEC;
	public static PacketCodec<ByteBuf, ProfileComponent> PACKET_CODEC;
	protected GameProfile profile;
	protected SkinTextures.SkinOverride override;
	private static ProfileComponent ofDispatched(Either<GameProfile, ProfileComponent.Data> profileOrData, SkinTextures.SkinOverride override) { throw new UnsupportedOperationException(); }
	public static ProfileComponent ofStatic(GameProfile profile) { throw new UnsupportedOperationException(); }
	public static ProfileComponent ofDynamic(String name) { throw new UnsupportedOperationException(); }
	public static ProfileComponent ofDynamic(UUID id) { throw new UnsupportedOperationException(); }
	protected abstract Either<GameProfile, ProfileComponent.Data> get();
	public ProfileComponent(GameProfile profile, SkinTextures.SkinOverride override) { throw new UnsupportedOperationException(); }
	public abstract CompletableFuture<GameProfile> resolve(GameProfileResolver resolver);
	public GameProfile getGameProfile() { throw new UnsupportedOperationException(); }
	public SkinTextures.SkinOverride getOverride() { throw new UnsupportedOperationException(); }
	static GameProfile createGameProfile(Optional<String> name, Optional<UUID> id, PropertyMap properties) { throw new UnsupportedOperationException(); }
	public abstract Optional<String> getName();
	protected record Data(Optional<String> name, Optional<UUID> id, PropertyMap properties) {
		public static ProfileComponent.Data EMPTY;
		static MapCodec<ProfileComponent.Data> CODEC;
		public static PacketCodec<ByteBuf, ProfileComponent.Data> PACKET_CODEC;
		private GameProfile createGameProfile() { throw new UnsupportedOperationException(); }
	}
	public static final class Dynamic extends ProfileComponent {
		private static Text TEXT;
		private Either<String, UUID> nameOrId;
		public Dynamic(Either<String, UUID> nameOrId, SkinTextures.SkinOverride override) { throw new UnsupportedOperationException(); }
		public Optional<String> getName() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		protected Either<GameProfile, Data> get() { throw new UnsupportedOperationException(); }
		public CompletableFuture<GameProfile> resolve(GameProfileResolver resolver) { throw new UnsupportedOperationException(); }
		public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
		public Dynamic() {}
	}
	public static final class Static extends ProfileComponent {
		public static ProfileComponent.Static EMPTY;
		private Either<GameProfile, ProfileComponent.Data> profileOrData;
		public Static(Either<GameProfile, Data> profileOrData, SkinTextures.SkinOverride override) { throw new UnsupportedOperationException(); }
		public CompletableFuture<GameProfile> resolve(GameProfileResolver resolver) { throw new UnsupportedOperationException(); }
		protected Either<GameProfile, Data> get() { throw new UnsupportedOperationException(); }
		public Optional<String> getName() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
		public Static() {}
	}
	public ProfileComponent() {}
}
