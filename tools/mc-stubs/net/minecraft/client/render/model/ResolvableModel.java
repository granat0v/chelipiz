package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public interface ResolvableModel {
	void resolve(ResolvableModel.Resolver resolver);
	interface Resolver {
		void markDependency(Identifier id);
	}
}
