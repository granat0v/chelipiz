package net.minecraft.block.jukebox;

import net.minecraft.block.BlockState;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class JukeboxManager {
	public static int TICKS_PER_SECOND;
	private long ticksSinceSongStarted;
	private RegistryEntry<JukeboxSong> song;
	private BlockPos pos;
	private JukeboxManager.ChangeNotifier changeNotifier;
	public JukeboxManager(JukeboxManager.ChangeNotifier changeNotifier, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isPlaying() { throw new UnsupportedOperationException(); }
	public JukeboxSong getSong() { throw new UnsupportedOperationException(); }
	public long getTicksSinceSongStarted() { throw new UnsupportedOperationException(); }
	public void setValues(RegistryEntry<JukeboxSong> song, long ticksPlaying) { throw new UnsupportedOperationException(); }
	public void startPlaying(WorldAccess world, RegistryEntry<JukeboxSong> song) { throw new UnsupportedOperationException(); }
	public void stopPlaying(WorldAccess world, BlockState state) { throw new UnsupportedOperationException(); }
	public void tick(WorldAccess world, BlockState state) { throw new UnsupportedOperationException(); }
	private boolean hasSecondPassed() { throw new UnsupportedOperationException(); }
	private static void spawnNoteParticles(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public interface ChangeNotifier {
		void notifyChange();
	}
	public JukeboxManager() {}
}
