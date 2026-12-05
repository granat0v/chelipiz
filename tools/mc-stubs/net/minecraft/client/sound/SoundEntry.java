package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class SoundEntry {
	private List<Sound> sounds;
	private boolean replace;
	private String subtitle;
	public SoundEntry(List<Sound> sounds, boolean replace, String subtitle) { throw new UnsupportedOperationException(); }
	public List<Sound> getSounds() { throw new UnsupportedOperationException(); }
	public boolean canReplace() { throw new UnsupportedOperationException(); }
	public String getSubtitle() { throw new UnsupportedOperationException(); }
	public SoundEntry() {}
}
