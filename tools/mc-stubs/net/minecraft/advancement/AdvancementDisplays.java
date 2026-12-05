package net.minecraft.advancement;

import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Optional;
import java.util.function.Predicate;

public class AdvancementDisplays {
	private static int DISPLAY_DEPTH;
	private static Status getStatus(Advancement advancement, boolean done) { throw new UnsupportedOperationException(); }
	private static boolean shouldDisplay(Stack<Status> statuses) { throw new UnsupportedOperationException(); }
	private static boolean shouldDisplay(PlacedAdvancement advancement, Stack<Status> statuses, Predicate<PlacedAdvancement> donePredicate, ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	public static void calculateDisplay(PlacedAdvancement advancement, Predicate<PlacedAdvancement> donePredicate, ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	public interface ResultConsumer {
		void accept(PlacedAdvancement advancement, boolean shouldDisplay);
	}
	enum Status {
		SHOW, HIDE, NO_CHANGE;
	}
}
