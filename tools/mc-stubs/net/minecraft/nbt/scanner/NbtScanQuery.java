package net.minecraft.nbt.scanner;

import net.minecraft.nbt.NbtType;
import java.util.List;

public record NbtScanQuery(List<String> path, NbtType<?> type, String key) {
}
