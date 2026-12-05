package net.minecraft.registry.tag;

import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.List;

public class TagBuilder {
	private List<TagEntry> entries;
	public static TagBuilder create() { throw new UnsupportedOperationException(); }
	public List<TagEntry> build() { throw new UnsupportedOperationException(); }
	public TagBuilder add(TagEntry entry) { throw new UnsupportedOperationException(); }
	public TagBuilder add(Identifier id) { throw new UnsupportedOperationException(); }
	public TagBuilder addOptional(Identifier id) { throw new UnsupportedOperationException(); }
	public TagBuilder addTag(Identifier id) { throw new UnsupportedOperationException(); }
	public TagBuilder addOptionalTag(Identifier id) { throw new UnsupportedOperationException(); }
}
