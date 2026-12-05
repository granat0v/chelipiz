package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BeaconBlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.input.AbstractInput;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateBeaconC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.BeaconScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerListener;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class BeaconScreen extends HandledScreen<BeaconScreenHandler> {
	private static Identifier TEXTURE;
	static Identifier BUTTON_DISABLED_TEXTURE;
	static Identifier BUTTON_SELECTED_TEXTURE;
	static Identifier BUTTON_HIGHLIGHTED_TEXTURE;
	static Identifier BUTTON_TEXTURE;
	static Identifier CONFIRM_TEXTURE;
	static Identifier CANCEL_TEXTURE;
	private static Text PRIMARY_POWER_TEXT;
	private static Text SECONDARY_POWER_TEXT;
	private static int BACKGROUND_WIDTH_BEACON;
	private static int BACKGROUND_HEIGHT_BEACON;
	private static int PRIMARY_LEVELS;
	private static int SECONDARY_LEVEL;
	private List<BeaconScreen.BeaconButtonWidget> buttons;
	public RegistryEntry<StatusEffect> primaryEffect;
	public RegistryEntry<StatusEffect> secondaryEffect;
	public BeaconScreen(BeaconScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	private <T extends ClickableWidget & BeaconScreen.BeaconButtonWidget>void addButton(T button) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void handledScreenTick() { throw new UnsupportedOperationException(); }
	void tickButtons() { throw new UnsupportedOperationException(); }
	protected void drawForeground(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	abstract static class BaseButtonWidget extends PressableWidget implements BeaconScreen.BeaconButtonWidget {
		private boolean disabled;
		public BaseButtonWidget(int x, int y) { throw new UnsupportedOperationException(); }
		public BaseButtonWidget(int x, int y, Text message) { throw new UnsupportedOperationException(); }
		public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		protected abstract void renderExtra(DrawContext context);
		public boolean isDisabled() { throw new UnsupportedOperationException(); }
		public void setDisabled(boolean disabled) { throw new UnsupportedOperationException(); }
		public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
		public BaseButtonWidget() {}
	}
	interface BeaconButtonWidget {
		void tick(int level);
	}
	class CancelButtonWidget extends BeaconScreen.IconButtonWidget {
		public CancelButtonWidget(int x, int y) { throw new UnsupportedOperationException(); }
		public void onPress(AbstractInput input) { throw new UnsupportedOperationException(); }
		public void tick(int level) { throw new UnsupportedOperationException(); }
		public CancelButtonWidget() {}
	}
	class DoneButtonWidget extends BeaconScreen.IconButtonWidget {
		public DoneButtonWidget(int x, int y) { throw new UnsupportedOperationException(); }
		public void onPress(AbstractInput input) { throw new UnsupportedOperationException(); }
		public void tick(int level) { throw new UnsupportedOperationException(); }
		public DoneButtonWidget() {}
	}
	class EffectButtonWidget extends BeaconScreen.BaseButtonWidget {
		private boolean primary;
		protected int level;
		private RegistryEntry<StatusEffect> effect;
		private Identifier sprite;
		public EffectButtonWidget(int x, int y, RegistryEntry<StatusEffect> effect, boolean primary, int level) { throw new UnsupportedOperationException(); }
		protected void init(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
		protected MutableText getEffectName(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
		public void onPress(AbstractInput input) { throw new UnsupportedOperationException(); }
		protected void renderExtra(DrawContext context) { throw new UnsupportedOperationException(); }
		public void tick(int level) { throw new UnsupportedOperationException(); }
		protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
		public EffectButtonWidget() {}
	}
	abstract static class IconButtonWidget extends BeaconScreen.BaseButtonWidget {
		private Identifier texture;
		public IconButtonWidget(int x, int y, Identifier identifier, Text message) { throw new UnsupportedOperationException(); }
		protected void renderExtra(DrawContext context) { throw new UnsupportedOperationException(); }
		public IconButtonWidget() {}
	}
	class LevelTwoEffectButtonWidget extends BeaconScreen.EffectButtonWidget {
		public LevelTwoEffectButtonWidget(int x, int y, RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
		protected MutableText getEffectName(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
		public void tick(int level) { throw new UnsupportedOperationException(); }
		public LevelTwoEffectButtonWidget() {}
	}
	public BeaconScreen() {}
}
