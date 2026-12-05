package net.minecraft.network.packet.s2c.play;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import it.unimi.dsi.fastutil.objects.*;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.ArgumentTypes;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.function.BiPredicate;

public class CommandTreeS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, CommandTreeS2CPacket> CODEC;
	private static byte NODE_TYPE_MASK;
	private static byte EXECUTABLE;
	private static byte HAS_REDIRECT;
	private static byte HAS_SUGGESTION_PROVIDER;
	private static byte REQUIRES_LEVEL;
	private static byte NODE_TYPE_ROOT;
	private static byte NODE_TYPE_LITERAL;
	private static byte NODE_TYPE_ARGUMENT;
	private int rootSize;
	private List<CommandTreeS2CPacket.CommandNodeData> nodes;
	public <S>CommandTreeS2CPacket(RootCommandNode<S> rootIndex, CommandTreeS2CPacket.CommandNodeInspector<S> inspector) { throw new UnsupportedOperationException(); }
	public CommandTreeS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private static void validate(List<CommandTreeS2CPacket.CommandNodeData> nodeDatas, BiPredicate<CommandTreeS2CPacket.CommandNodeData, IntSet> validator) { throw new UnsupportedOperationException(); }
	private static void validate(List<CommandTreeS2CPacket.CommandNodeData> nodeDatas) { throw new UnsupportedOperationException(); }
	private static <S>Object2IntMap<CommandNode<S>> traverse(RootCommandNode<S> commandTree) { throw new UnsupportedOperationException(); }
	private static <S>List<CommandTreeS2CPacket.CommandNodeData> collectNodes(Object2IntMap<CommandNode<S>> nodeOrdinals, CommandTreeS2CPacket.CommandNodeInspector<S> inspector) { throw new UnsupportedOperationException(); }
	private static CommandTreeS2CPacket.CommandNodeData readCommandNode(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private static CommandTreeS2CPacket.SuggestableNode readArgumentBuilder(PacketByteBuf buf, byte flags) { throw new UnsupportedOperationException(); }
	private static <S>CommandTreeS2CPacket.CommandNodeData createNodeData(CommandNode<S> node, CommandTreeS2CPacket.CommandNodeInspector<S> inspector, Object2IntMap<CommandNode<S>> nodeOrdinals) { throw new UnsupportedOperationException(); }
	public PacketType<CommandTreeS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public <S>RootCommandNode<S> getCommandTree(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory) { throw new UnsupportedOperationException(); }
	record ArgumentNode(String name, ArgumentSerializer.ArgumentTypeProperties<?> properties, Identifier id) implements CommandTreeS2CPacket.SuggestableNode {
		public <S>ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory) { throw new UnsupportedOperationException(); }
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private static <A extends ArgumentType<?>>void write(PacketByteBuf buf, ArgumentSerializer.ArgumentTypeProperties<A> properties) { throw new UnsupportedOperationException(); }
		private static <A extends ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>>void write(PacketByteBuf buf, ArgumentSerializer<A, T> serializer, ArgumentSerializer.ArgumentTypeProperties<A> properties) { throw new UnsupportedOperationException(); }
	}
	record CommandNodeData(CommandTreeS2CPacket.SuggestableNode suggestableNode, int flags, int redirectNodeIndex, int childNodeIndices) {
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public boolean validateRedirectNodeIndex(IntSet indices) { throw new UnsupportedOperationException(); }
		public boolean validateChildNodeIndices(IntSet indices) { throw new UnsupportedOperationException(); }
	}
	public interface CommandNodeInspector<S> {
		Identifier getSuggestionProviderId(ArgumentCommandNode<S, ?> node);
		boolean isExecutable(CommandNode<S> node);
		boolean hasRequiredLevel(CommandNode<S> node);
	}
	static class CommandTree<S> {
		private CommandRegistryAccess commandRegistryAccess;
		private CommandTreeS2CPacket.NodeFactory<S> nodeFactory;
		private List<CommandTreeS2CPacket.CommandNodeData> nodeDatas;
		private List<CommandNode<S>> nodes;
		public CommandTree(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory, List<CommandTreeS2CPacket.CommandNodeData> nodeDatas) { throw new UnsupportedOperationException(); }
		public CommandNode<S> getNode(int index) { throw new UnsupportedOperationException(); }
		public CommandTree() {}
	}
	record LiteralNode(String literal) implements CommandTreeS2CPacket.SuggestableNode {
		public <S>ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory) { throw new UnsupportedOperationException(); }
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	}
	public interface NodeFactory<S> {
		ArgumentBuilder<S, ?> literal(String name);
		ArgumentBuilder<S, ?> argument(String name, ArgumentType<?> type, Identifier suggestionProviderId);
		ArgumentBuilder<S, ?> modifyNode(ArgumentBuilder<S, ?> arg, boolean disableExecution, boolean requireTrusted);
	}
	interface SuggestableNode {
		<S>ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory);
		void write(PacketByteBuf buf);
	}
	public CommandTreeS2CPacket() {}
}
