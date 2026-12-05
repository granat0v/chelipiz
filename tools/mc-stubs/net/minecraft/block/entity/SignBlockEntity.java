package net.minecraft.block.entity;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BlockState;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.filter.FilteredMessage;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.UUID;
import java.util.function.UnaryOperator;

public class SignBlockEntity extends BlockEntity {
	private static Logger LOGGER;
	private static int MAX_TEXT_WIDTH;
	private static int TEXT_LINE_HEIGHT;
	private static int LINE_COUNT;
	private static double EDIT_REACH_DISTANCE;
	private UUID editor;
	private SignText frontText;
	private SignText backText;
	private boolean waxed;
	public SignBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public SignBlockEntity(BlockEntityType blockEntityType, BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	protected SignText createText() { throw new UnsupportedOperationException(); }
	public boolean isPlayerFacingFront(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public SignText getText(boolean front) { throw new UnsupportedOperationException(); }
	public SignText getFrontText() { throw new UnsupportedOperationException(); }
	public SignText getBackText() { throw new UnsupportedOperationException(); }
	public int getTextLineHeight() { throw new UnsupportedOperationException(); }
	public int getMaxTextWidth() { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	private SignText parseLines(SignText signText) { throw new UnsupportedOperationException(); }
	private Text parseLine(Text text) { throw new UnsupportedOperationException(); }
	public void tryChangeText(PlayerEntity player, boolean front, List<FilteredMessage> messages) { throw new UnsupportedOperationException(); }
	public boolean changeText(UnaryOperator<SignText> textChanger, boolean front) { throw new UnsupportedOperationException(); }
	private SignText getTextWithMessages(PlayerEntity player, List<FilteredMessage> messages, SignText text) { throw new UnsupportedOperationException(); }
	public boolean setText(SignText text, boolean front) { throw new UnsupportedOperationException(); }
	private boolean setBackText(SignText newBackText) { throw new UnsupportedOperationException(); }
	private boolean setFrontText(SignText newFrontText) { throw new UnsupportedOperationException(); }
	public boolean canRunCommandClickEvent(boolean front, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean runCommandClickEvent(ServerWorld world, PlayerEntity player, BlockPos pos, boolean front) { throw new UnsupportedOperationException(); }
	private static ServerCommandSource createCommandSource(PlayerEntity player, ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void setEditor(UUID editor) { throw new UnsupportedOperationException(); }
	public UUID getEditor() { throw new UnsupportedOperationException(); }
	private void updateListeners() { throw new UnsupportedOperationException(); }
	public boolean isWaxed() { throw new UnsupportedOperationException(); }
	public boolean setWaxed(boolean newWaxed) { throw new UnsupportedOperationException(); }
	public boolean isPlayerTooFarToEdit(UUID uuid) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, SignBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public SoundEvent getInteractionFailSound() { throw new UnsupportedOperationException(); }
	public SignBlockEntity() {}
}
