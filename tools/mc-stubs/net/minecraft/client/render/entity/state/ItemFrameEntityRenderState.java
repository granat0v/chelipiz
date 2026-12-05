package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;

public class ItemFrameEntityRenderState extends EntityRenderState {
	public Direction facing;
	public ItemRenderState itemRenderState;
	public int rotation;
	public boolean glow;
	public MapIdComponent mapId;
	public MapRenderState mapRenderState;
}
