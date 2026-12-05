package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.render.entity.model.BookModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.EnchantmentScreenHandler;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Optional;

public class EnchantmentScreen extends HandledScreen<EnchantmentScreenHandler> {
	private static Identifier[] LEVEL_TEXTURES;
	private static Identifier[] LEVEL_DISABLED_TEXTURES;
	private static Identifier ENCHANTMENT_SLOT_DISABLED_TEXTURE;
	private static Identifier ENCHANTMENT_SLOT_HIGHLIGHTED_TEXTURE;
	private static Identifier ENCHANTMENT_SLOT_TEXTURE;
	private static Identifier TEXTURE;
	private static Identifier BOOK_TEXTURE;
	private static int SLOT_COUNT;
	private static int SLOT_HEIGHT;
	private static int SLOT_WIDTH;
	private static int SLOT_OFFSET_X;
	private static int SLOT_OFFSET_Y;
	private static int COLOR_DISABLED;
	private static int COLOR_ACTIVE;
	private static int COLOR_HIGHLIGHTED;
	private static int COLOR_INSUFFICIENT;
	private static float PAGE_TURN_SPEED;
	private static float PAGE_ROTATION_DAMPING;
	private static float MAX_PAGE_DELTA;
	private Random random;
	private BookModel bookModel;
	public float nextPageAngle;
	public float pageAngle;
	public float approximatePageAngle;
	public float pageRotationSpeed;
	public float nextPageTurningSpeed;
	public float pageTurningSpeed;
	private ItemStack stack;
	public EnchantmentScreen(EnchantmentScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void handledScreenTick() { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawBook(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void doTick() { throw new UnsupportedOperationException(); }
	public EnchantmentScreen() {}
}
