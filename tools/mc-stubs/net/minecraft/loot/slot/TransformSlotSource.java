package net.minecraft.loot.slot;

import com.mojang.datafixers.Products.P1;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;

public abstract class TransformSlotSource implements SlotSource {
	protected SlotSource slotSource;
	public TransformSlotSource(SlotSource slotSource) { throw new UnsupportedOperationException(); }
	public abstract MapCodec<? extends TransformSlotSource> getCodec();
	protected static <T extends TransformSlotSource>P1<Mu<T>, SlotSource> addSlotSourceField(Instance<T> instance) { throw new UnsupportedOperationException(); }
	protected abstract ItemStream transform(ItemStream stream);
	public final ItemStream stream(LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public TransformSlotSource() {}
}
