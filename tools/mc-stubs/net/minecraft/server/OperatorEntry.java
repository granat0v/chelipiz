package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionLevel;

public class OperatorEntry extends ServerConfigEntry<PlayerConfigEntry> {
	private LeveledPermissionPredicate level;
	private boolean bypassPlayerLimit;
	public OperatorEntry(PlayerConfigEntry player, LeveledPermissionPredicate level, boolean bypassPlayerLimit) { throw new UnsupportedOperationException(); }
	public OperatorEntry(JsonObject json) { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getLevel() { throw new UnsupportedOperationException(); }
	public boolean canBypassPlayerLimit() { throw new UnsupportedOperationException(); }
	protected void write(JsonObject json) { throw new UnsupportedOperationException(); }
	public OperatorEntry() {}
}
