package net.minecraft.advancement.criterion;

import net.minecraft.network.PacketByteBuf;
import org.jspecify.annotations.Nullable;
import java.time.Instant;

public class CriterionProgress {
	private Instant obtainedTime;
	public CriterionProgress() { throw new UnsupportedOperationException(); }
	public CriterionProgress(Instant obtainedTime) { throw new UnsupportedOperationException(); }
	public boolean isObtained() { throw new UnsupportedOperationException(); }
	public void obtain() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public Instant getObtainedTime() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void toPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static CriterionProgress fromPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
}
