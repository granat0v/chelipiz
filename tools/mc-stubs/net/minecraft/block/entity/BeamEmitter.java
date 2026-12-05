package net.minecraft.block.entity;

import java.util.List;

public interface BeamEmitter {
	List<BeamEmitter.BeamSegment> getBeamSegments();
	class BeamSegment {
		private int color;
		private int height;
		public BeamSegment(int color) { throw new UnsupportedOperationException(); }
		public void increaseHeight() { throw new UnsupportedOperationException(); }
		public int getColor() { throw new UnsupportedOperationException(); }
		public int getHeight() { throw new UnsupportedOperationException(); }
		public BeamSegment() {}
	}
}
