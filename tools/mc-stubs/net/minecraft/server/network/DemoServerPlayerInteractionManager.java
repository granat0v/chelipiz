package net.minecraft.server.network;

import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class DemoServerPlayerInteractionManager extends ServerPlayerInteractionManager {
	public static int DEMO_DAYS;
	public static int DEMO_TIME;
	private boolean sentHelp;
	private boolean demoEnded;
	private int reminderTicks;
	private int tick;
	public DemoServerPlayerInteractionManager(ServerPlayerEntity serverPlayerEntity) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	private void sendDemoReminder() { throw new UnsupportedOperationException(); }
	public void processBlockBreakingAction(BlockPos pos, PlayerActionC2SPacket.Action action, Direction direction, int worldHeight, int sequence) { throw new UnsupportedOperationException(); }
	public ActionResult interactItem(ServerPlayerEntity player, World world, ItemStack stack, Hand hand) { throw new UnsupportedOperationException(); }
	public ActionResult interactBlock(ServerPlayerEntity player, World world, ItemStack stack, Hand hand, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public DemoServerPlayerInteractionManager() {}
}
