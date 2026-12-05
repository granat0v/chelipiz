package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.StructureBoxRendering;
import org.jspecify.annotations.Nullable;

public class StructureBlockBlockEntityRenderState extends BlockEntityRenderState {
	public boolean visible;
	public StructureBoxRendering.RenderMode renderMode;
	public StructureBoxRendering.StructureBox structureBox;
	public StructureBlockBlockEntityRenderState.InvisibleRenderType [] invisibleBlocks;
	public boolean [] structureVoidBlocks;
	public static enum InvisibleRenderType {
		AIR, BARRIER, LIGHT, STRUCTURE_VOID;
	}
}
