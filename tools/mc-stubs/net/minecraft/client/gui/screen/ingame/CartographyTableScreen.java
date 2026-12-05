package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.screen.CartographyTableScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class CartographyTableScreen extends HandledScreen<CartographyTableScreenHandler> {
	private static Identifier ERROR_TEXTURE;
	private static Identifier SCALED_MAP_TEXTURE;
	private static Identifier DUPLICATED_MAP_TEXTURE;
	private static Identifier MAP_TEXTURE;
	private static Identifier LOCKED_TEXTURE;
	private static Identifier TEXTURE;
	private MapRenderState mapRenderState;
	public CartographyTableScreen(CartographyTableScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawMapPreview(DrawContext context, MapIdComponent mapId, MapState mapState, boolean cloneMode, boolean expandMode, boolean lockMode, boolean cannotExpand) { throw new UnsupportedOperationException(); }
	private void drawMap(DrawContext context, MapIdComponent mapId, MapState mapState, int drawX, int drawY, float scale) { throw new UnsupportedOperationException(); }
	public CartographyTableScreen() {}
}
