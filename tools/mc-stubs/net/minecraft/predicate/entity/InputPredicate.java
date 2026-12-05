package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.PlayerInput;
import java.util.Optional;

public record InputPredicate(Optional<Boolean> forward, Optional<Boolean> backward, Optional<Boolean> left, Optional<Boolean> right, Optional<Boolean> jump, Optional<Boolean> sneak, Optional<Boolean> sprint) {
	public static Codec<InputPredicate> CODEC;
	public boolean matches(PlayerInput playerInput) { throw new UnsupportedOperationException(); }
	private boolean keyMatches(Optional<Boolean> expected, boolean actual) { throw new UnsupportedOperationException(); }
}
