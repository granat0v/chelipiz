package net.minecraft.client.gui.screen.world;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.DataResult;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRuleCategory;
import net.minecraft.world.rule.GameRuleVisitor;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Consumer;

public class EditGameRulesScreen extends Screen {
	private static Text TITLE;
	private static int RULE_PADDING;
	public ThreePartsLayoutWidget layout;
	private Consumer<Optional<GameRules>> ruleSaver;
	private Set<EditGameRulesScreen.AbstractRuleWidget> invalidRuleWidgets;
	public GameRules gameRules;
	private EditGameRulesScreen.RuleListWidget ruleListWidget;
	private ButtonWidget doneButton;
	public EditGameRulesScreen(GameRules gameRules, Consumer<Optional<GameRules>> ruleSaveConsumer) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void updateDoneButton() { throw new UnsupportedOperationException(); }
	void markInvalid(EditGameRulesScreen.AbstractRuleWidget ruleWidget) { throw new UnsupportedOperationException(); }
	void markValid(EditGameRulesScreen.AbstractRuleWidget ruleWidget) { throw new UnsupportedOperationException(); }
	public abstract static class AbstractRuleWidget extends ElementListWidget.Entry<EditGameRulesScreen.AbstractRuleWidget> {
		public List<OrderedText> description;
		public AbstractRuleWidget(List<OrderedText> description) { throw new UnsupportedOperationException(); }
		public AbstractRuleWidget() {}
	}
	public class BooleanRuleWidget extends EditGameRulesScreen.NamedRuleWidget {
		private CyclingButtonWidget<Boolean> toggleButton;
		public BooleanRuleWidget(Text name, List<OrderedText> description, String ruleName, GameRule<Boolean> rule) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public BooleanRuleWidget() {}
	}
	public class IntRuleWidget extends EditGameRulesScreen.NamedRuleWidget {
		private TextFieldWidget valueWidget;
		public IntRuleWidget(Text name, List<OrderedText> description, String ruleName, GameRule<Integer> rule) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public IntRuleWidget() {}
	}
	public abstract class NamedRuleWidget extends EditGameRulesScreen.AbstractRuleWidget {
		private List<OrderedText> name;
		protected List<ClickableWidget> children;
		public NamedRuleWidget(List<OrderedText> description, Text name) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		protected void drawName(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
		public NamedRuleWidget() {}
	}
	public class RuleCategoryWidget extends EditGameRulesScreen.AbstractRuleWidget {
		public Text name;
		public RuleCategoryWidget(Text text) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public RuleCategoryWidget() {}
	}
	public class RuleListWidget extends ElementListWidget<EditGameRulesScreen.AbstractRuleWidget> {
		private static int RULE_ENTRY_HEIGHT;
		public RuleListWidget(GameRules gameRules) { throw new UnsupportedOperationException(); }
		public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public RuleListWidget() {}
	}
	interface RuleWidgetFactory<T> {
		EditGameRulesScreen.AbstractRuleWidget create(Text name, List<OrderedText> description, String ruleName, GameRule<T> rule);
	}
	public EditGameRulesScreen() {}
}
