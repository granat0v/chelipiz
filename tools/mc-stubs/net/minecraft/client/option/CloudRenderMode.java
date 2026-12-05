package net.minecraft.client.option;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;

public enum CloudRenderMode implements StringIdentifiable {
	OFF, FAST, FANCY;
	CloudRenderMode() {}
	public static Codec<CloudRenderMode> CODEC;
	private String serializedId;
	private Text text;
	CloudRenderMode(String serializedId, String translationKey) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
