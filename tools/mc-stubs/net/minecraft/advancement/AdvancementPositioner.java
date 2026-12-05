package net.minecraft.advancement;

import com.google.common.collect.Lists;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class AdvancementPositioner {
	private PlacedAdvancement advancement;
	private AdvancementPositioner parent;
	private AdvancementPositioner previousSibling;
	private int childrenSize;
	private List<AdvancementPositioner> children;
	private AdvancementPositioner optionalLast;
	private AdvancementPositioner substituteChild;
	private int depth;
	private float row;
	private float relativeRowInSiblings;
	private float rowShift;
	private float rowOffset;
	public AdvancementPositioner(PlacedAdvancement advancement, AdvancementPositioner parent, AdvancementPositioner previousSibling, int childrenSize, int depth) { throw new UnsupportedOperationException(); }
	private AdvancementPositioner findChildrenRecursively(PlacedAdvancement advancement, AdvancementPositioner lastChild) { throw new UnsupportedOperationException(); }
	private void calculateRecursively() { throw new UnsupportedOperationException(); }
	private float findMinRowRecursively(float deltaRow, int depth, float minRow) { throw new UnsupportedOperationException(); }
	private void increaseRowRecursively(float deltaRow) { throw new UnsupportedOperationException(); }
	private void onFinishChildrenCalculation() { throw new UnsupportedOperationException(); }
	private AdvancementPositioner getFirstChild() { throw new UnsupportedOperationException(); }
	private AdvancementPositioner getLastChild() { throw new UnsupportedOperationException(); }
	private AdvancementPositioner onFinishCalculation(AdvancementPositioner last) { throw new UnsupportedOperationException(); }
	private void pushDown(AdvancementPositioner positioner, float extraRowDistance) { throw new UnsupportedOperationException(); }
	private AdvancementPositioner getLast(AdvancementPositioner positioner, AdvancementPositioner fallback) { throw new UnsupportedOperationException(); }
	private void apply() { throw new UnsupportedOperationException(); }
	public static void arrangeForTree(PlacedAdvancement root) { throw new UnsupportedOperationException(); }
	public AdvancementPositioner() {}
}
