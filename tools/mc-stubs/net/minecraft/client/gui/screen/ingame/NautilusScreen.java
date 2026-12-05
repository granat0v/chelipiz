package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.NautilusScreenHandler;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class NautilusScreen extends MountScreen<NautilusScreenHandler> {
	private static Identifier SLOT_TEXTURE;
	private static Identifier TEXTURE;
	public NautilusScreen(NautilusScreenHandler handler, PlayerInventory inventory, AbstractNautilusEntity nautilus, int slotColumnCount) { throw new UnsupportedOperationException(); }
	protected Identifier getTexture() { throw new UnsupportedOperationException(); }
	protected Identifier getSlotTexture() { throw new UnsupportedOperationException(); }
	protected Identifier getChestSlotsTexture() { throw new UnsupportedOperationException(); }
	protected boolean canEquipSaddle() { throw new UnsupportedOperationException(); }
	protected boolean canEquipArmor() { throw new UnsupportedOperationException(); }
	public NautilusScreen() {}
}
