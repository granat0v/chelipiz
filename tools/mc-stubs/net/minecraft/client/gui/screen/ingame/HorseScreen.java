package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.screen.HorseScreenHandler;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class HorseScreen extends MountScreen<HorseScreenHandler> {
	private static Identifier SLOT_TEXTURE;
	private static Identifier CHEST_SLOTS_TEXTURE;
	private static Identifier TEXTURE;
	public HorseScreen(HorseScreenHandler handler, PlayerInventory inventory, AbstractHorseEntity entity, int slotColumnCount) { throw new UnsupportedOperationException(); }
	protected Identifier getTexture() { throw new UnsupportedOperationException(); }
	protected Identifier getSlotTexture() { throw new UnsupportedOperationException(); }
	protected Identifier getChestSlotsTexture() { throw new UnsupportedOperationException(); }
	protected boolean canEquipSaddle() { throw new UnsupportedOperationException(); }
	protected boolean canEquipArmor() { throw new UnsupportedOperationException(); }
	public HorseScreen() {}
}
