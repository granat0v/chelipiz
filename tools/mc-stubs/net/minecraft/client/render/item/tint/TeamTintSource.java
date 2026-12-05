package net.minecraft.client.render.item.tint;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.util.Formatting;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;

public record TeamTintSource(int defaultColor) implements TintSource {
	public static MapCodec<TeamTintSource> CODEC;
	public int getTint(ItemStack stack, ClientWorld world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public MapCodec<TeamTintSource> getCodec() { throw new UnsupportedOperationException(); }
}
