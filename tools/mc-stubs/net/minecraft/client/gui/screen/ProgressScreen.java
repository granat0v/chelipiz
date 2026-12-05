package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.text.Text;
import net.minecraft.util.ProgressListener;
import org.jspecify.annotations.Nullable;

public class ProgressScreen extends Screen implements ProgressListener {
	private Text title;
	private Text task;
	private int progress;
	private boolean done;
	private boolean closeAfterFinished;
	public ProgressScreen(boolean closeAfterFinished) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	protected boolean hasUsageText() { throw new UnsupportedOperationException(); }
	public void setTitle(Text title) { throw new UnsupportedOperationException(); }
	public void setTitleAndTask(Text title) { throw new UnsupportedOperationException(); }
	public void setTask(Text task) { throw new UnsupportedOperationException(); }
	public void progressStagePercentage(int percentage) { throw new UnsupportedOperationException(); }
	public void setDone() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public ProgressScreen() {}
}
