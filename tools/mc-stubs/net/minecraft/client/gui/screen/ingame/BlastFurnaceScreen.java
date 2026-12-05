package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.recipebook.RecipeBookWidget;
import net.minecraft.client.recipebook.RecipeBookType;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.screen.BlastFurnaceScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.List;

public class BlastFurnaceScreen extends AbstractFurnaceScreen<BlastFurnaceScreenHandler> {
	private static Identifier LIT_PROGRESS_TEXTURE;
	private static Identifier BURN_PROGRESS_TEXTURE;
	private static Identifier TEXTURE;
	private static Text TOGGLE_BLASTABLE_TEXT;
	private static List<RecipeBookWidget.Tab> TABS;
	public BlastFurnaceScreen(BlastFurnaceScreenHandler container, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	public BlastFurnaceScreen() {}
}
