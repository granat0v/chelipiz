package net.minecraft.recipe.book;

public class RecipeBook {
	protected RecipeBookOptions options;
	public boolean isGuiOpen(RecipeBookType category) { throw new UnsupportedOperationException(); }
	public void setGuiOpen(RecipeBookType category, boolean open) { throw new UnsupportedOperationException(); }
	public boolean isFilteringCraftable(RecipeBookType category) { throw new UnsupportedOperationException(); }
	public void setFilteringCraftable(RecipeBookType category, boolean filteringCraftable) { throw new UnsupportedOperationException(); }
	public void setOptions(RecipeBookOptions newOptions) { throw new UnsupportedOperationException(); }
	public RecipeBookOptions getOptions() { throw new UnsupportedOperationException(); }
	public void setCategoryOptions(RecipeBookType category, boolean guiOpen, boolean filteringCraftable) { throw new UnsupportedOperationException(); }
}
