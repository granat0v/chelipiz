package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.world.World;
import java.util.Optional;

public record BedRule(Condition canSleep, Condition canSetSpawn, boolean explodes, Optional<Text> errorMessage) {
	public static BedRule OVERWORLD;
	public static BedRule OTHER_DIMENSION;
	public static Codec<BedRule> CODEC;
	public boolean canSleep(World world) { throw new UnsupportedOperationException(); }
	public boolean canSetSpawn(World world) { throw new UnsupportedOperationException(); }
	public PlayerEntity.SleepFailureReason getFailureReason() { throw new UnsupportedOperationException(); }
	public enum Condition implements StringIdentifiable {
		ALWAYS, WHEN_DARK, NEVER;
		Condition() {}
		public static Codec<Condition> CODEC;
		private String name;
		Condition(String name) { throw new UnsupportedOperationException(); }
		public boolean test(World world) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
