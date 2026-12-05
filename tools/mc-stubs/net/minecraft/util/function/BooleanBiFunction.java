package net.minecraft.util.function;

public interface BooleanBiFunction {
	public static final BooleanBiFunction FALSE = null;
	public static final BooleanBiFunction NOT_OR = null;
	public static final BooleanBiFunction ONLY_SECOND = null;
	public static final BooleanBiFunction NOT_FIRST = null;
	public static final BooleanBiFunction ONLY_FIRST = null;
	public static final BooleanBiFunction NOT_SECOND = null;
	public static final BooleanBiFunction NOT_SAME = null;
	public static final BooleanBiFunction NOT_AND = null;
	public static final BooleanBiFunction AND = null;
	public static final BooleanBiFunction SAME = null;
	public static final BooleanBiFunction SECOND = null;
	public static final BooleanBiFunction CAUSES = null;
	public static final BooleanBiFunction FIRST = null;
	public static final BooleanBiFunction CAUSED_BY = null;
	public static final BooleanBiFunction OR = null;
	public static final BooleanBiFunction TRUE = null;
	boolean apply(boolean a, boolean b);
}
