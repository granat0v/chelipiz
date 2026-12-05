package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Map;

public class HandledScreens {
	private static Logger LOGGER;
	private static Map<ScreenHandlerType<?>, HandledScreens.Provider<?, ?>> PROVIDERS;
	public static <T extends ScreenHandler>void open(ScreenHandlerType<T> type, MinecraftClient client, int id, Text title) { throw new UnsupportedOperationException(); }
	private static <T extends ScreenHandler>HandledScreens.Provider<T, ?> getProvider(ScreenHandlerType<T> type) { throw new UnsupportedOperationException(); }
	public static <M extends ScreenHandler, U extends Screen & ScreenHandlerProvider<M>>void register(ScreenHandlerType<? extends M> type, HandledScreens.Provider<M, U> provider) { throw new UnsupportedOperationException(); }
	public static boolean isMissingScreens() { throw new UnsupportedOperationException(); }
	public interface Provider<T, U> {
		default void open(Text name, ScreenHandlerType<T> type, MinecraftClient client, int id) { throw new UnsupportedOperationException(); }
		U create(T handler, PlayerInventory playerInventory, Text title);
	}
}
