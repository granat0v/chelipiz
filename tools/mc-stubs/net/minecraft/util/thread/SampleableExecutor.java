package net.minecraft.util.thread;

import net.minecraft.util.profiler.Sampler;
import java.util.List;

public interface SampleableExecutor {
	List<Sampler> createSamplers();
}
