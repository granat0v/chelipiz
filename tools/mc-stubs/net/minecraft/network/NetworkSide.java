package net.minecraft.network;

public enum NetworkSide {
	SERVERBOUND, CLIENTBOUND;
	NetworkSide() {}
	private String name;
	NetworkSide(String name) { throw new UnsupportedOperationException(); }
	public NetworkSide getOpposite() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
