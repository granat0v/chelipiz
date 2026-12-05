package com.mojang.blaze3d.systems;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Matrix4f;

public enum ProjectionType {
	PERSPECTIVE, ORTHOGRAPHIC;
	ProjectionType() {}
	private VertexSorter vertexSorter;
	private Applier applier;
	ProjectionType(VertexSorter vertexSorter, Applier applier) { throw new UnsupportedOperationException(); }
	public VertexSorter getVertexSorter() { throw new UnsupportedOperationException(); }
	public void apply(Matrix4f matrix, float direction) { throw new UnsupportedOperationException(); }
	interface Applier {
		void apply(Matrix4f matrix, float direction);
	}
}
