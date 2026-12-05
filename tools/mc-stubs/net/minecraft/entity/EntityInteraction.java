package net.minecraft.entity;

public interface EntityInteraction {
	public static final EntityInteraction ZOMBIE_VILLAGER_CURED = null;
	public static final EntityInteraction GOLEM_KILLED = null;
	public static final EntityInteraction VILLAGER_HURT = null;
	public static final EntityInteraction VILLAGER_KILLED = null;
	public static final EntityInteraction TRADE = null;
	static EntityInteraction create(String key) { throw new UnsupportedOperationException(); }
}
