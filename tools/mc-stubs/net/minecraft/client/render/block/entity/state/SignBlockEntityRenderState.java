package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.SignText;
import org.jspecify.annotations.Nullable;

public class SignBlockEntityRenderState extends BlockEntityRenderState {
	public SignText frontText;
	public SignText backText;
	public int textLineHeight;
	public int maxTextWidth;
	public boolean filterText;
	public boolean renderTextOutline;
}
