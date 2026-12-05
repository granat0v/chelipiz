package net.minecraft.server.dedicated;

import com.mojang.logging.LogUtils;
import net.minecraft.server.MinecraftServer;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import javax.management.*;
import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class ServerMBean implements DynamicMBean {
	private static Logger LOGGER;
	private MinecraftServer server;
	private MBeanInfo mBeanInfo;
	private Map<String, ServerMBean.Entry> entries;
	public ServerMBean(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public static void register(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private float getAverageTickTime() { throw new UnsupportedOperationException(); }
	private long[] getTickTimes() { throw new UnsupportedOperationException(); }
	public Object getAttribute(String attribute) { throw new UnsupportedOperationException(); }
	public void setAttribute(Attribute attribute) { throw new UnsupportedOperationException(); }
	public AttributeList getAttributes(String[] attributes) { throw new UnsupportedOperationException(); }
	public AttributeList setAttributes(AttributeList attributes) { throw new UnsupportedOperationException(); }
	public Object invoke(String actionName, Object[] params, String[] signature) { throw new UnsupportedOperationException(); }
	public MBeanInfo getMBeanInfo() { throw new UnsupportedOperationException(); }
	static final class Entry {
		public String name;
		public Supplier<Object> getter;
		private String description;
		private Class<?> type;
		public Entry(String name, Supplier<Object> getter, String description, Class<?> type) { throw new UnsupportedOperationException(); }
		private MBeanAttributeInfo createInfo() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public ServerMBean() {}
}
