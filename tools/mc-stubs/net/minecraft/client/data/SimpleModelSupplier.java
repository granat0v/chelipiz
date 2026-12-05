package net.minecraft.client.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public class SimpleModelSupplier implements ModelSupplier {
	private Identifier parent;
	public SimpleModelSupplier(Identifier parent) { throw new UnsupportedOperationException(); }
	public JsonElement get() { throw new UnsupportedOperationException(); }
	public SimpleModelSupplier() {}
}
