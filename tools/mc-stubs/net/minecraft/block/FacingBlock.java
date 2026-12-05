package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.Direction;

public abstract class FacingBlock extends Block {
	public static EnumProperty<Direction> FACING;
	public FacingBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends FacingBlock> getCodec();
	public FacingBlock() {}
}
