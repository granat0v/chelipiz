package net.minecraft.client.particle;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Streams;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import java.util.List;

public class ParticleTextureData {
	private List<Identifier> textureList;
	public ParticleTextureData(List<Identifier> textureList) { throw new UnsupportedOperationException(); }
	public List<Identifier> getTextureList() { throw new UnsupportedOperationException(); }
	public static ParticleTextureData load(JsonObject json) { throw new UnsupportedOperationException(); }
	public ParticleTextureData() {}
}
