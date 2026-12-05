package net.minecraft.server.rcon;

import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class RconCommandOutput implements CommandOutput {
	private static String RCON_NAME;
	private static Text RCON_NAME_TEXT;
	private StringBuffer buffer;
	private MinecraftServer server;
	public RconCommandOutput(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public ServerCommandSource createRconCommandSource() { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message) { throw new UnsupportedOperationException(); }
	public boolean shouldReceiveFeedback() { throw new UnsupportedOperationException(); }
	public boolean shouldTrackOutput() { throw new UnsupportedOperationException(); }
	public boolean shouldBroadcastConsoleToOps() { throw new UnsupportedOperationException(); }
	public RconCommandOutput() {}
}
