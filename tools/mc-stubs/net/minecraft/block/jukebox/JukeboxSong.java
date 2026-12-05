package net.minecraft.block.jukebox;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.JukeboxPlayableComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;

public record JukeboxSong(RegistryEntry<SoundEvent> soundEvent, Text description, float lengthInSeconds, int comparatorOutput) {
	public static Codec<JukeboxSong> CODEC;
	public static PacketCodec<RegistryByteBuf, JukeboxSong> PACKET_CODEC;
	public static Codec<RegistryEntry<JukeboxSong>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<JukeboxSong>> ENTRY_PACKET_CODEC;
	private static int TICKS_PER_SECOND;
	public int getLengthInTicks() { throw new UnsupportedOperationException(); }
	public boolean shouldStopPlaying(long ticksSinceSongStarted) { throw new UnsupportedOperationException(); }
	public static Optional<RegistryEntry<JukeboxSong>> getSongEntryFromStack(RegistryWrapper.WrapperLookup registries, ItemStack stack) { throw new UnsupportedOperationException(); }
}
