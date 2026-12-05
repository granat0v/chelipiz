package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class MapRenderState implements FabricRenderState {
	public Identifier texture;
	public List<MapRenderState.Decoration> decorations;
	public static class Decoration implements FabricRenderState {
		public Sprite sprite;
		public byte x;
		public byte z;
		public byte rotation;
		public boolean alwaysRendered;
		public Text name;
	}
}
