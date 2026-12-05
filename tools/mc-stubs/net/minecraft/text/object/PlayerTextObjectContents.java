package net.minecraft.text.object;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.text.StyleSpriteSource;

public record PlayerTextObjectContents(ProfileComponent player, boolean hat) implements TextObjectContents {
	public static MapCodec<PlayerTextObjectContents> CODEC;
	public StyleSpriteSource spriteSource() { throw new UnsupportedOperationException(); }
	public String asText() { throw new UnsupportedOperationException(); }
	public MapCodec<PlayerTextObjectContents> getCodec() { throw new UnsupportedOperationException(); }
}
