package net.minecraft.dialog.body;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;

public interface DialogBody {
	public static final Codec<DialogBody> CODEC = null;
	public static final Codec<List<DialogBody>> LIST_CODEC = null;
	MapCodec<? extends DialogBody> getTypeCodec();
}
