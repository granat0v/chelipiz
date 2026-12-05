package net.minecraft.client.realms.dto;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class RealmsText {
	private static String TRANSLATION_KEY_KEY;
	private static String ARGS_KEY;
	private String translationKey;
	private String [] args;
	public RealmsText(String translationKey, String [] args) { throw new UnsupportedOperationException(); }
	public Text toText(Text fallback) { throw new UnsupportedOperationException(); }
	public Text toText() { throw new UnsupportedOperationException(); }
	public static RealmsText fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public RealmsText() {}
}
