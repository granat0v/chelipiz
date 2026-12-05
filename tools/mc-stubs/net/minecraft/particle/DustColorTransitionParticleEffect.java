package net.minecraft.particle;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;
import org.joml.Vector3f;

public class DustColorTransitionParticleEffect extends AbstractDustParticleEffect {
	public static int SCULK_BLUE;
	public static DustColorTransitionParticleEffect DEFAULT;
	public static MapCodec<DustColorTransitionParticleEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, DustColorTransitionParticleEffect> PACKET_CODEC;
	private int fromColor;
	private int toColor;
	public DustColorTransitionParticleEffect(int fromColor, int toColor, float scale) { throw new UnsupportedOperationException(); }
	public ParticleType<DustColorTransitionParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public Vector3f getFromColor() { throw new UnsupportedOperationException(); }
	public Vector3f getToColor() { throw new UnsupportedOperationException(); }
	public DustColorTransitionParticleEffect() {}
}
