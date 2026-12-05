package net.minecraft.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public record BabyModelPair<T>(T adultModel, T babyModel) {
	public T get(boolean baby) { throw new UnsupportedOperationException(); }
}
