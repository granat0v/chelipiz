package net.minecraft.entity.ai.goal;

import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.player.PlayerEntity;
import java.util.EnumSet;

public class StopFollowingCustomerGoal extends Goal {
	private static double MAX_CUSTOMER_DISTANCE_SQ;
	private MerchantEntity merchant;
	public StopFollowingCustomerGoal(MerchantEntity merchant) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public StopFollowingCustomerGoal() {}
}
