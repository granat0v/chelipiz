package net.minecraft.registry.tag;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.event.GameEvent;

public class GameEventTags {
	public static TagKey<GameEvent> VIBRATIONS;
	public static TagKey<GameEvent> WARDEN_CAN_LISTEN;
	public static TagKey<GameEvent> SHRIEKER_CAN_LISTEN;
	public static TagKey<GameEvent> IGNORE_VIBRATIONS_SNEAKING;
	public static TagKey<GameEvent> ALLAY_CAN_LISTEN;
	private static TagKey<GameEvent> of(String id) { throw new UnsupportedOperationException(); }
}
