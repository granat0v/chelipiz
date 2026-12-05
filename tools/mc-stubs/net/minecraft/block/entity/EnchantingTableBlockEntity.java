package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Nameable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class EnchantingTableBlockEntity extends BlockEntity implements Nameable {
	private static Text CONTAINER_NAME_TEXT;
	private static Random RANDOM;
	private static float PLAYER_DETECTION_RADIUS;
	private static float BOOK_ROTATION_LERP_FACTOR;
	private static float PAGE_FLIP_LERP_FACTOR;
	private static float PAGE_FLIP_CLAMP;
	private static float PAGE_FLIP_SPEED;
	private static float TURNING_SPEED_STEP;
	private static float IDLE_ROTATION_SPEED;
	private static int PAGE_FLIP_RANDOM_INTERVAL;
	public int ticks;
	public float nextPageAngle;
	public float pageAngle;
	public float flipRandom;
	public float flipTurn;
	public float nextPageTurningSpeed;
	public float pageTurningSpeed;
	public float bookRotation;
	public float lastBookRotation;
	public float targetBookRotation;
	private Text customName;
	public EnchantingTableBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, EnchantingTableBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public void setCustomName(Text customName) { throw new UnsupportedOperationException(); }
	public Text getCustomName() { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public EnchantingTableBlockEntity() {}
}
