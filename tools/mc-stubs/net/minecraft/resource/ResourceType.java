package net.minecraft.resource;

public enum ResourceType {
	CLIENT_RESOURCES, SERVER_DATA;
	ResourceType() {}
	private String directory;
	ResourceType(String directory) { throw new UnsupportedOperationException(); }
	public String getDirectory() { throw new UnsupportedOperationException(); }
}
