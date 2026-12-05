package net.minecraft.datafixer.fix;

import com.google.common.collect.Streams;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class HorseArmorFix extends ChoiceWriteReadFix {
	private static int CHEST_ARMOR_SLOT;
	private static float DEFAULT_BODY_ARMOR_DROP_CHANCE;
	private static float DEFAULT_ARMOR_DROP_CHANCE;
	private String oldNbtKey;
	private boolean removeOldArmor;
	public HorseArmorFix(Schema outputSchema, String entityId, String oldNbtKey, boolean removeOldArmor) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> transform(Dynamic<T> data) { throw new UnsupportedOperationException(); }
	public HorseArmorFix() {}
}
