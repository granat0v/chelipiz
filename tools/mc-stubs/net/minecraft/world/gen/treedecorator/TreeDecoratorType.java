package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class TreeDecoratorType<P> {
	public static TreeDecoratorType<TrunkVineTreeDecorator> TRUNK_VINE;
	public static TreeDecoratorType<LeavesVineTreeDecorator> LEAVE_VINE;
	public static TreeDecoratorType<PaleMossTreeDecorator> PALE_MOSS;
	public static TreeDecoratorType<CreakingHeartTreeDecorator> CREAKING_HEART;
	public static TreeDecoratorType<CocoaTreeDecorator> COCOA;
	public static TreeDecoratorType<BeehiveTreeDecorator> BEEHIVE;
	public static TreeDecoratorType<AlterGroundTreeDecorator> ALTER_GROUND;
	public static TreeDecoratorType<AttachedToLeavesTreeDecorator> ATTACHED_TO_LEAVES;
	public static TreeDecoratorType<PlaceOnGroundTreeDecorator> PLACE_ON_GROUND;
	public static TreeDecoratorType<AttachedToLogsTreeDecorator> ATTACHED_TO_LOGS;
	private MapCodec<P> codec;
	private static <P extends TreeDecorator>TreeDecoratorType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public TreeDecoratorType(MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public MapCodec<P> getCodec() { throw new UnsupportedOperationException(); }
	public TreeDecoratorType() {}
}
