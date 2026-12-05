package net.minecraft.dialog.input;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;

public interface InputControl {
	public static final MapCodec<InputControl> CODEC = null;
	MapCodec<? extends InputControl> getCodec();
}
