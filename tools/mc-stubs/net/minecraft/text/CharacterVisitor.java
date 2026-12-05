package net.minecraft.text;

public interface CharacterVisitor {
	boolean accept(int index, Style style, int codePoint);
}
