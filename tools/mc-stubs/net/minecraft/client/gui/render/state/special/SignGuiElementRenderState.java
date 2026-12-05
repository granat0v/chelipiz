package net.minecraft.client.gui.render.state.special;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.WoodType;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.model.Model;
import org.jspecify.annotations.Nullable;

public record SignGuiElementRenderState(Model.SinglePartModel signModel, WoodType woodType, int x1, int y1, int x2, int y2, float scale, ScreenRect scissorArea, ScreenRect bounds) implements SpecialGuiElementRenderState {
}
