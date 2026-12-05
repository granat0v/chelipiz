package net.minecraft.entity.passive;

import net.minecraft.block.Oxidizable;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import java.util.Map;

public class CopperGolemOxidationLevels {
	private static CopperGolemOxidationLevel UNAFFECTED;
	private static CopperGolemOxidationLevel EXPOSED;
	private static CopperGolemOxidationLevel WEATHERED;
	private static CopperGolemOxidationLevel OXIDIZED;
	private static Map<Oxidizable.OxidationLevel, CopperGolemOxidationLevel> LEVELS;
	public static CopperGolemOxidationLevel get(Oxidizable.OxidationLevel oxidationLevel) { throw new UnsupportedOperationException(); }
}
