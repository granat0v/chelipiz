package net.minecraft.client.resource;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.SplashTextRenderer;
import net.minecraft.client.session.Session;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Holidays;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import org.jspecify.annotations.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.time.MonthDay;
import java.util.List;
import java.util.Locale;

public class SplashTextResourceSupplier extends SinglePreparationResourceReloader<List<Text>> {
	private static Style SPLASH_TEXT_STYLE;
	public static Text MERRY_X_MAS_;
	public static Text HAPPY_NEW_YEAR_;
	public static Text OOOOO_O_O_OOOOO__SPOOKY_;
	private static Identifier RESOURCE_ID;
	private static Random RANDOM;
	private List<Text> splashTexts;
	private Session session;
	public SplashTextResourceSupplier(Session session) { throw new UnsupportedOperationException(); }
	private static Text create(String text) { throw new UnsupportedOperationException(); }
	protected List<Text> prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected void apply(List<Text> list, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public SplashTextRenderer get() { throw new UnsupportedOperationException(); }
	public SplashTextResourceSupplier() {}
}
