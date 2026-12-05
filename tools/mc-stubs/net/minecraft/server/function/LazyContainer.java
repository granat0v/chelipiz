package net.minecraft.server.function;

import com.mojang.serialization.Codec;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import java.util.Optional;

public class LazyContainer {
	public static Codec<LazyContainer> CODEC;
	private Identifier id;
	private boolean initialized;
	private Optional<CommandFunction<ServerCommandSource>> function;
	public LazyContainer(Identifier id) { throw new UnsupportedOperationException(); }
	public Optional<CommandFunction<ServerCommandSource>> get(CommandFunctionManager manager) { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public LazyContainer() {}
}
