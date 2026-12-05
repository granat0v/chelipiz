package net.minecraft.entity.ai.goal;

import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.player.PlayerEntity;

public class LookAtCustomerGoal extends LookAtEntityGoal {
	private MerchantEntity merchant;
	public LookAtCustomerGoal(MerchantEntity merchant) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public LookAtCustomerGoal() {}
}
