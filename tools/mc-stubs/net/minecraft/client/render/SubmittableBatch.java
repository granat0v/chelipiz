package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.state.CameraRenderState;
import java.util.ArrayList;
import java.util.List;

public class SubmittableBatch {
	public List<Submittable> batch;
	public void onFrameEnd() { throw new UnsupportedOperationException(); }
	public void add(Submittable submittable) { throw new UnsupportedOperationException(); }
	public void submit(OrderedRenderCommandQueueImpl queue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
}
