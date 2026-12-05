package net.minecraft.entity.boss;

import com.mojang.serialization.Codec;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;
import java.util.UUID;

public abstract class BossBar {
	private UUID uuid;
	protected Text name;
	protected float percent;
	protected Color color;
	protected Style style;
	protected boolean darkenSky;
	protected boolean dragonMusic;
	protected boolean thickenFog;
	public BossBar(UUID uuid, Text name, Color color, Style style) { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public void setName(Text name) { throw new UnsupportedOperationException(); }
	public float getPercent() { throw new UnsupportedOperationException(); }
	public void setPercent(float percent) { throw new UnsupportedOperationException(); }
	public Color getColor() { throw new UnsupportedOperationException(); }
	public void setColor(Color color) { throw new UnsupportedOperationException(); }
	public Style getStyle() { throw new UnsupportedOperationException(); }
	public void setStyle(Style style) { throw new UnsupportedOperationException(); }
	public boolean shouldDarkenSky() { throw new UnsupportedOperationException(); }
	public BossBar setDarkenSky(boolean darkenSky) { throw new UnsupportedOperationException(); }
	public boolean hasDragonMusic() { throw new UnsupportedOperationException(); }
	public BossBar setDragonMusic(boolean dragonMusic) { throw new UnsupportedOperationException(); }
	public BossBar setThickenFog(boolean thickenFog) { throw new UnsupportedOperationException(); }
	public boolean shouldThickenFog() { throw new UnsupportedOperationException(); }
	public enum Color implements StringIdentifiable {
		PINK, BLUE, RED, GREEN, YELLOW, PURPLE, WHITE;
		Color() {}
		public static Codec<Color> CODEC;
		private String name;
		private Formatting format;
		Color(String name, Formatting format) { throw new UnsupportedOperationException(); }
		public Formatting getTextFormat() { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public enum Style implements StringIdentifiable {
		PROGRESS, NOTCHED_6, NOTCHED_10, NOTCHED_12, NOTCHED_20;
		Style() {}
		public static Codec<Style> CODEC;
		private String name;
		Style(String name) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public BossBar() {}
}
