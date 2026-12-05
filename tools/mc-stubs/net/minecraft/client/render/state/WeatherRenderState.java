package net.minecraft.client.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.client.render.WeatherRendering;
import java.util.ArrayList;
import java.util.List;

public class WeatherRenderState implements FabricRenderState {
	public List<WeatherRendering.Piece> rainPieces;
	public List<WeatherRendering.Piece> snowPieces;
	public float intensity;
	public int radius;
	public void clear() { throw new UnsupportedOperationException(); }
}
