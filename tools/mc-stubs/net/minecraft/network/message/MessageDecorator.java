package net.minecraft.network.message;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public interface MessageDecorator {
	public static final MessageDecorator NOOP = null;
	Text decorate(ServerPlayerEntity sender, Text message);
}
