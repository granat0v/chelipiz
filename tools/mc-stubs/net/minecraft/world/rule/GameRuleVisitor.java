package net.minecraft.world.rule;

public interface GameRuleVisitor {
	default <T>void visit(GameRule<T> rule) { throw new UnsupportedOperationException(); }
	default void visitBoolean(GameRule<Boolean> rule) { throw new UnsupportedOperationException(); }
	default void visitInt(GameRule<Integer> rule) { throw new UnsupportedOperationException(); }
}
