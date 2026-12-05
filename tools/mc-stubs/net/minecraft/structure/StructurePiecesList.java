package net.minecraft.structure;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public record StructurePiecesList(List<StructurePiece> pieces) {
	private static Logger LOGGER;
	private static Identifier JIGSAW;
	private static Map<Identifier, Identifier> ID_UPDATES;
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean contains(BlockPos pos) { throw new UnsupportedOperationException(); }
	public NbtElement toNbt(StructureContext context) { throw new UnsupportedOperationException(); }
	public static StructurePiecesList fromNbt(NbtList list, StructureContext context) { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox() { throw new UnsupportedOperationException(); }
}
