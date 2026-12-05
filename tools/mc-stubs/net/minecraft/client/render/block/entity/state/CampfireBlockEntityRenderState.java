package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.util.math.Direction;
import java.util.Collections;
import java.util.List;

public class CampfireBlockEntityRenderState extends BlockEntityRenderState {
	public List<ItemRenderState> cookedItemStates;
	public Direction facing;
}
