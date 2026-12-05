package net.minecraft.client.render.block.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;

public class BlockEntityRenderState implements FabricRenderState {
	public BlockPos pos;
	public BlockState blockState;
	public BlockEntityType<?> type;
	public int lightmapCoordinates;
	public ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay;
	public static void updateBlockEntityRenderState(BlockEntity blockEntity, BlockEntityRenderState state, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) { throw new UnsupportedOperationException(); }
	public void populateCrashReport(CrashReportSection crashReportSection) { throw new UnsupportedOperationException(); }
}
