package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.nbt.NbtElement;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.ServerLinks;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public interface DialogNetworkAccess {
	void disconnect(Text reason);
	void runClickEventCommand(String command, Screen afterActionScreen);
	void showDialog(RegistryEntry<Dialog> dialog, Screen afterActionScreen);
	void sendCustomClickActionPacket(Identifier id, Optional<NbtElement> payload);
	ServerLinks getServerLinks();
}
