package net.minecraft.inventory;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntLists;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class SlotRanges {
	private static int WEAPON_SLOT_OFFSET;
	private static int ARMOR_SLOT_OFFSET;
	private static int BODY_SLOT_OFFSET;
	private static int SADDLE_SLOT_OFFSET;
	private static int HORSE_CHEST_SLOT_ID;
	private static int PLAYER_CRAFTING_START_SLOT;
	private static List<SlotRange> SLOT_RANGES;
	public static Codec<SlotRange> CODEC;
	private static Function<String, SlotRange> FROM_NAME;
	private static SlotRange create(String name, int slotId) { throw new UnsupportedOperationException(); }
	private static SlotRange create(String name, IntList slotIds) { throw new UnsupportedOperationException(); }
	private static SlotRange create(String name, int... slotIds) { throw new UnsupportedOperationException(); }
	private static void createAndAdd(List<SlotRange> list, String name, int slotId) { throw new UnsupportedOperationException(); }
	private static void createAndAdd(List<SlotRange> list, String baseName, int firstSlotId, int slotCount) { throw new UnsupportedOperationException(); }
	private static void createAndAdd(List<SlotRange> list, String name, int... slots) { throw new UnsupportedOperationException(); }
	public static SlotRange fromName(String name) { throw new UnsupportedOperationException(); }
	public static Stream<String> streamNames() { throw new UnsupportedOperationException(); }
	public static Stream<String> streamSingleSlotNames() { throw new UnsupportedOperationException(); }
}
