package net.minecraft.client.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class WorldRenderState implements FabricRenderState {
	public CameraRenderState cameraRenderState;
	public List<EntityRenderState> entityRenderStates;
	public List<BlockEntityRenderState> blockEntityRenderStates;
	public boolean hasOutline;
	public OutlineRenderState outlineRenderState;
	public List<BreakingBlockRenderState> breakingBlockRenderStates;
	public WeatherRenderState weatherRenderState;
	public WorldBorderRenderState worldBorderRenderState;
	public SkyRenderState skyRenderState;
	public long time;
	public void clear() { throw new UnsupportedOperationException(); }
}
