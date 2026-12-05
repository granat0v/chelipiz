package net.minecraft.particle;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;
import org.joml.Vector3f;

public class DustParticleEffect extends AbstractDustParticleEffect {
	public static int RED;
	public static DustParticleEffect DEFAULT;
	public static MapCodec<DustParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, DustParticleEffect> PACKET_CODEC;
	private int color;
	public DustParticleEffect(int color, float scale) { throw new UnsupportedOperationException(); }
	public ParticleType<DustParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public Vector3f getColor() { throw new UnsupportedOperationException(); }
	public DustParticleEffect() {}
}
