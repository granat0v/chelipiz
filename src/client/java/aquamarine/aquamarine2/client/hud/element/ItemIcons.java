package aquamarine.aquamarine2.client.hud.element;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

/** Game item icons placed in HUD blocks, in the block's local units. */
final class ItemIcons {
    private ItemIcons() {
    }

    /** Draws {@code stack} centered at (cx, cy), {@code size} local units across. */
    static void draw(DrawContext context, ItemStack stack, float cx, float cy, float size) {
        var m = context.getMatrices();
        m.pushMatrix();
        m.translate(cx, cy);
        m.scale(size / 16f, size / 16f);
        context.drawItem(stack, -8, -8);
        m.popMatrix();
    }
}
