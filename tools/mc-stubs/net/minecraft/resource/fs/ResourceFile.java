package net.minecraft.resource.fs;

import java.nio.file.Path;
import java.util.Map;

interface ResourceFile {
	public static final ResourceFile EMPTY = null;
	public static final ResourceFile RELATIVE = null;
	record Directory(Map<String, ResourcePath> children) implements ResourceFile {
	}
	record File(Path contents) implements ResourceFile {
	}
}
