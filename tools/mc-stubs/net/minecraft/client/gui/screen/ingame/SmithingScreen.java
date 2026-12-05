package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.state.ArmorStandEntityRenderState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.SmithingScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import java.util.List;
import java.util.Optional;

public class SmithingScreen extends ForgingScreen<SmithingScreenHandler> {
	private static Identifier ERROR_TEXTURE;
	private static Identifier EMPTY_SLOT_SMITHING_TEMPLATE_ARMOR_TRIM_TEXTURE;
	private static Identifier EMPTY_SLOT_SMITHING_TEMPLATE_NETHERITE_UPGRADE_TEXTURE;
	private static Text MISSING_TEMPLATE_TOOLTIP;
	private static Text ERROR_TOOLTIP;
	private static List<Identifier> EMPTY_SLOT_TEXTURES;
	private static int TITLE_X;
	private static int TITLE_Y;
	private static int ERROR_ARROW_WIDTH;
	private static int ERROR_ARROW_HEIGHT;
	private static int ERROR_ARROW_X;
	private static int ERROR_ARROW_Y;
	private static int TOOLTIP_MAX_WIDTH;
	private static int ARMOR_STAND_SCALE;
	private static int ARMOR_STAND_X1;
	private static int ARMOR_STAND_Y1;
	private static int ARMOR_STAND_X2;
	private static int ARMOR_STAND_Y2;
	private static float ARMOR_STAND_PITCH;
	private static float ARMOR_STAND_BODY_YAW;
	private static Vector3f ARMOR_STAND_TRANSLATION;
	private static Quaternionf ARMOR_STAND_ROTATION;
	private static int SLOT_TEMPLATE;
	private static int SLOT_BASE;
	private static int SLOT_ADDITIONS;
	private static int SLOT_RESULT;
	private CyclingSlotIcon templateSlotIcon;
	private CyclingSlotIcon baseSlotIcon;
	private CyclingSlotIcon additionsSlotIcon;
	private ArmorStandEntityRenderState armorStand;
	public SmithingScreen(SmithingScreenHandler handler, PlayerInventory playerInventory, Text title) { throw new UnsupportedOperationException(); }
	protected void setup() { throw new UnsupportedOperationException(); }
	public void handledScreenTick() { throw new UnsupportedOperationException(); }
	private Optional<SmithingTemplateItem> getSmithingTemplate() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) { throw new UnsupportedOperationException(); }
	private void equipArmorStand(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void drawInvalidRecipeArrow(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	private void renderSlotTooltip(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private boolean hasInvalidRecipe() { throw new UnsupportedOperationException(); }
	public SmithingScreen() {}
}
