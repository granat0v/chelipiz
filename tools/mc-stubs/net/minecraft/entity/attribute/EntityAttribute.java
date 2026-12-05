package net.minecraft.entity.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Formatting;

public class EntityAttribute {
	public static Codec<RegistryEntry<EntityAttribute>> CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<EntityAttribute>> PACKET_CODEC;
	private double fallback;
	private String translationKey;
	private boolean tracked;
	private Category category;
	public EntityAttribute(String translationKey, double fallback) { throw new UnsupportedOperationException(); }
	public double getDefaultValue() { throw new UnsupportedOperationException(); }
	public boolean isTracked() { throw new UnsupportedOperationException(); }
	public EntityAttribute setTracked(boolean tracked) { throw new UnsupportedOperationException(); }
	public EntityAttribute setCategory(Category category) { throw new UnsupportedOperationException(); }
	public double clamp(double value) { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public Formatting getFormatting(boolean addition) { throw new UnsupportedOperationException(); }
	public enum Category {
		POSITIVE, NEUTRAL, NEGATIVE;
		public Formatting getFormatting(boolean addition) { throw new UnsupportedOperationException(); }
	}
	public EntityAttribute() {}
}
