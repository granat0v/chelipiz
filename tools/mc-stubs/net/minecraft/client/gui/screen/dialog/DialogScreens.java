package net.minecraft.client.gui.screen.dialog;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.dialog.type.*;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;

public class DialogScreens {
	private static Map<MapCodec<? extends Dialog>, DialogScreens.Factory<?>> DIALOG_SCREEN_FACTORIES;
	private static <T extends Dialog>void register(MapCodec<T> dialogCodec, DialogScreens.Factory<? super T> factory) { throw new UnsupportedOperationException(); }
	public static <T extends Dialog>DialogScreen<T> create(T dialog, Screen parent, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	public static void bootstrap() { throw new UnsupportedOperationException(); }
	public interface Factory<T> {
		DialogScreen<T> create(Screen parent, T dialog, DialogNetworkAccess networkAccess);
	}
}
