package net.minecraft.client.gui.hud;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import java.util.UUID;

public class ClientBossBar extends BossBar {
	private static long HEALTH_CHANGE_ANIMATION_MS;
	protected float healthLatest;
	protected long timeHealthSet;
	public ClientBossBar(UUID uuid, Text name, float percent, BossBar.Color color, BossBar.Style style, boolean darkenSky, boolean dragonMusic, boolean thickenFog) { throw new UnsupportedOperationException(); }
	public void setPercent(float percent) { throw new UnsupportedOperationException(); }
	public float getPercent() { throw new UnsupportedOperationException(); }
	public ClientBossBar() {}
}
