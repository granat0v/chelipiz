package net.minecraft.client.gui.render.state.special;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.block.entity.model.BannerFlagBlockModel;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.util.DyeColor;
import org.jspecify.annotations.Nullable;

public record BannerResultGuiElementRenderState(BannerFlagBlockModel flag, DyeColor baseColor, BannerPatternsComponent resultBannerPatterns, int x1, int y1, int x2, int y2, ScreenRect scissorArea, ScreenRect bounds) implements SpecialGuiElementRenderState {
	public float scale() { throw new UnsupportedOperationException(); }
}
