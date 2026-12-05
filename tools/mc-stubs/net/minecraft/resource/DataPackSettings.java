package net.minecraft.resource;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class DataPackSettings {
	public static DataPackSettings SAFE_MODE;
	public static Codec<DataPackSettings> CODEC;
	private List<String> enabled;
	private List<String> disabled;
	public DataPackSettings(List<String> enabled, List<String> disabled) { throw new UnsupportedOperationException(); }
	public List<String> getEnabled() { throw new UnsupportedOperationException(); }
	public List<String> getDisabled() { throw new UnsupportedOperationException(); }
	public DataPackSettings() {}
}
