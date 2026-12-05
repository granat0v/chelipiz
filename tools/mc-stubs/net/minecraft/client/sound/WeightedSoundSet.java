package net.minecraft.client.sound;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class WeightedSoundSet implements SoundContainer<Sound> {
	private List<SoundContainer<Sound>> sounds;
	private Text subtitle;
	public WeightedSoundSet(Identifier id, String subtitle) { throw new UnsupportedOperationException(); }
	public int getWeight() { throw new UnsupportedOperationException(); }
	public Sound getSound(Random random) { throw new UnsupportedOperationException(); }
	public void add(SoundContainer<Sound> container) { throw new UnsupportedOperationException(); }
	public Text getSubtitle() { throw new UnsupportedOperationException(); }
	public void preload(SoundSystem soundSystem) { throw new UnsupportedOperationException(); }
	public WeightedSoundSet() {}
}
