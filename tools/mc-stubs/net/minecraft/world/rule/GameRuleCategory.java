package net.minecraft.world.rule;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GameRuleCategory(Identifier id) {
	private static List<GameRuleCategory> CATEGORIES;
	public static GameRuleCategory PLAYER;
	public static GameRuleCategory MOBS;
	public static GameRuleCategory SPAWNING;
	public static GameRuleCategory DROPS;
	public static GameRuleCategory UPDATES;
	public static GameRuleCategory CHAT;
	public static GameRuleCategory MISC;
	public Identifier getCategory() { throw new UnsupportedOperationException(); }
	private static GameRuleCategory register(String name) { throw new UnsupportedOperationException(); }
	public static GameRuleCategory register(Identifier id) { throw new UnsupportedOperationException(); }
	public MutableText getText() { throw new UnsupportedOperationException(); }
}
