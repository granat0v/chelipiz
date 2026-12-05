package net.minecraft.resource.featuretoggle;

import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.Consumer;

public class FeatureManager {
	private static Logger LOGGER;
	private FeatureUniverse universe;
	private Map<Identifier, FeatureFlag> featureFlags;
	private FeatureSet featureSet;
	public FeatureManager(FeatureUniverse universe, FeatureSet featureSet, Map<Identifier, FeatureFlag> featureFlags) { throw new UnsupportedOperationException(); }
	public boolean contains(FeatureSet features) { throw new UnsupportedOperationException(); }
	public FeatureSet getFeatureSet() { throw new UnsupportedOperationException(); }
	public FeatureSet featureSetOf(Iterable<Identifier> features) { throw new UnsupportedOperationException(); }
	public FeatureSet featureSetOf(FeatureFlag... features) { throw new UnsupportedOperationException(); }
	public FeatureSet featureSetOf(Iterable<Identifier> features, Consumer<Identifier> unknownFlagConsumer) { throw new UnsupportedOperationException(); }
	public Set<Identifier> toId(FeatureSet features) { throw new UnsupportedOperationException(); }
	public Codec<FeatureSet> getCodec() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private FeatureUniverse universe;
		private int id;
		private Map<Identifier, FeatureFlag> featureFlags;
		public Builder(String universe) { throw new UnsupportedOperationException(); }
		public FeatureFlag addVanillaFlag(String feature) { throw new UnsupportedOperationException(); }
		public FeatureFlag addFlag(Identifier feature) { throw new UnsupportedOperationException(); }
		public FeatureManager build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public FeatureManager() {}
}
