package net.minecraft.item.tooltip;

public interface TooltipType {
	public static final TooltipType.Default BASIC = null;
	public static final TooltipType.Default ADVANCED = null;
	boolean isAdvanced();
	boolean isCreative();
	public record Default(boolean advanced, boolean creative) implements TooltipType {
		public boolean isAdvanced() { throw new UnsupportedOperationException(); }
		public boolean isCreative() { throw new UnsupportedOperationException(); }
		public TooltipType.Default withCreative() { throw new UnsupportedOperationException(); }
	}
}
