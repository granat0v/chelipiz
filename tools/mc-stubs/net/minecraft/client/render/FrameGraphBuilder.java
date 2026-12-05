package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.ClosableFactory;
import net.minecraft.client.util.ObjectAllocator;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class FrameGraphBuilder {
	private List<FrameGraphBuilder.ResourceNode<?>> resourceNodes;
	private List<FrameGraphBuilder.ObjectNode<?>> objectNodes;
	private List<FrameGraphBuilder.FramePassImpl> passes;
	public FramePass createPass(String name) { throw new UnsupportedOperationException(); }
	public <T>net.minecraft.client.util.Handle<T> createObjectNode(String name, T object) { throw new UnsupportedOperationException(); }
	public <T>net.minecraft.client.util.Handle<T> createResourceHandle(String name, ClosableFactory<T> factory) { throw new UnsupportedOperationException(); }
	<T>FrameGraphBuilder.ResourceNode<T> createResourceNode(String name, ClosableFactory<T> factory, FrameGraphBuilder.FramePassImpl stageNode) { throw new UnsupportedOperationException(); }
	public void run(ObjectAllocator allocator) { throw new UnsupportedOperationException(); }
	public void run(ObjectAllocator allocator, FrameGraphBuilder.Profiler profiler) { throw new UnsupportedOperationException(); }
	private BitSet collectPassesToVisit() { throw new UnsupportedOperationException(); }
	private void markForVisit(FrameGraphBuilder.FramePassImpl pass, BitSet result, Deque<FrameGraphBuilder.FramePassImpl> queue) { throw new UnsupportedOperationException(); }
	private void visit(FrameGraphBuilder.FramePassImpl node, BitSet unvisited, BitSet visiting, List<FrameGraphBuilder.FramePassImpl> topologicalOrderOut) { throw new UnsupportedOperationException(); }
	private void checkResources(Collection<FrameGraphBuilder.FramePassImpl> orderedPasses) { throw new UnsupportedOperationException(); }
	class FramePassImpl implements FramePass {
		public int id;
		public String name;
		public List<FrameGraphBuilder.Handle<?>> transferredHandles;
		public BitSet requiredResourceIds;
		public BitSet requiredPassIds;
		public Runnable renderer;
		public List<FrameGraphBuilder.ResourceNode<?>> resourcesToAcquire;
		public BitSet resourcesToRelease;
		public boolean toBeVisited;
		public FramePassImpl(int id, String name) { throw new UnsupportedOperationException(); }
		private <T>void addRequired(FrameGraphBuilder.Handle<T> handle) { throw new UnsupportedOperationException(); }
		private void addRequired(FrameGraphBuilder.FramePassImpl child) { throw new UnsupportedOperationException(); }
		public <T>net.minecraft.client.util.Handle<T> addRequiredResource(String name, ClosableFactory<T> factory) { throw new UnsupportedOperationException(); }
		public <T>void dependsOn(net.minecraft.client.util.Handle<T> handle) { throw new UnsupportedOperationException(); }
		private <T>void dependsOn(FrameGraphBuilder.Handle<T> handle) { throw new UnsupportedOperationException(); }
		public <T>net.minecraft.client.util.Handle<T> transfer(net.minecraft.client.util.Handle<T> handle) { throw new UnsupportedOperationException(); }
		public void addRequired(FramePass pass) { throw new UnsupportedOperationException(); }
		public void markToBeVisited() { throw new UnsupportedOperationException(); }
		private <T>FrameGraphBuilder.Handle<T> transfer(FrameGraphBuilder.Handle<T> handle) { throw new UnsupportedOperationException(); }
		public void setRenderer(Runnable renderer) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public FramePassImpl() {}
	}
	static class Handle<T> implements net.minecraft.client.util.Handle<T> {
		public FrameGraphBuilder.Node<T> parent;
		private int id;
		public FrameGraphBuilder.FramePassImpl from;
		public BitSet dependents;
		private FrameGraphBuilder.Handle<T> movedTo;
		public Handle(FrameGraphBuilder.Node<T> parent, int id, FrameGraphBuilder.FramePassImpl from) { throw new UnsupportedOperationException(); }
		public T get() { throw new UnsupportedOperationException(); }
		FrameGraphBuilder.Handle<T> moveTo(FrameGraphBuilder.FramePassImpl pass) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Handle() {}
	}
	abstract static class Node<T> {
		public String name;
		public FrameGraphBuilder.Handle<T> handle;
		public Node(String name, FrameGraphBuilder.FramePassImpl from) { throw new UnsupportedOperationException(); }
		public abstract T get();
		public String toString() { throw new UnsupportedOperationException(); }
		public Node() {}
	}
	static class ObjectNode<T> extends FrameGraphBuilder.Node<T> {
		private T value;
		public ObjectNode(String name, FrameGraphBuilder.FramePassImpl parent, T value) { throw new UnsupportedOperationException(); }
		public T get() { throw new UnsupportedOperationException(); }
		public ObjectNode() {}
	}
	public interface Profiler {
		public static final Profiler NONE = null;
		default void acquire(String name) { throw new UnsupportedOperationException(); }
		default void release(String name) { throw new UnsupportedOperationException(); }
		default void push(String location) { throw new UnsupportedOperationException(); }
		default void pop(String location) { throw new UnsupportedOperationException(); }
	}
	static class ResourceNode<T> extends FrameGraphBuilder.Node<T> {
		public int id;
		private ClosableFactory<T> factory;
		private T resource;
		public ResourceNode(int id, String name, FrameGraphBuilder.FramePassImpl from, ClosableFactory<T> factory) { throw new UnsupportedOperationException(); }
		public T get() { throw new UnsupportedOperationException(); }
		public void acquire(ObjectAllocator allocator) { throw new UnsupportedOperationException(); }
		public void release(ObjectAllocator allocator) { throw new UnsupportedOperationException(); }
		public ResourceNode() {}
	}
}
