package net.minecraft.client.gl;

import com.google.common.collect.EvictingQueue;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.platform.GLX;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.Untracker;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.*;
import org.slf4j.Logger;
import java.util.HexFormat;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class GlDebug {
	private static Logger LOGGER;
	private static int DEBUG_MESSAGE_QUEUE_SIZE;
	private static List<Integer> KHR_VERBOSITY_LEVELS;
	private static List<Integer> ARB_VERBOSITY_LEVELS;
	private static int GL_DEBUG_OUTPUT;
	private static int GL_DEBUG_OUTPUT_SYNCHRONOUS;
	private static int GL_DONT_CARE;
	private Queue<DebugMessage> debugMessages;
	private DebugMessage lastDebugMessage;
	public static String getSource(int opcode) { throw new UnsupportedOperationException(); }
	public static String getType(int opcode) { throw new UnsupportedOperationException(); }
	public static String getSeverity(int opcode) { throw new UnsupportedOperationException(); }
	public static GlDebug enableDebug(int verbosity, boolean sync, Set<String> usedGlCaps) { throw new UnsupportedOperationException(); }
	public List<String> collectDebugMessages() { throw new UnsupportedOperationException(); }
	private void onDebugMessage(int source, int type, int id, int severity, int length, long message, long userParam) { throw new UnsupportedOperationException(); }
	private static String unknown(int opcode) { throw new UnsupportedOperationException(); }
	static class DebugMessage {
		private int id;
		private int source;
		private int type;
		private int severity;
		private String message;
		public int count;
		public DebugMessage(int source, int type, int id, int severity, String message) { throw new UnsupportedOperationException(); }
		boolean equals(int source, int type, int id, int severity, String message) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public DebugMessage() {}
	}
}
