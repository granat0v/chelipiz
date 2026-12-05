package net.minecraft.client.network;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.telemetry.WorldSession;
import net.minecraft.client.toast.AdvancementToast;
import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket;
import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

public class ClientAdvancementManager {
	private static Logger LOGGER;
	private MinecraftClient client;
	private WorldSession worldSession;
	private AdvancementManager manager;
	private Map<AdvancementEntry, AdvancementProgress> advancementProgresses;
	private ClientAdvancementManager.Listener listener;
	private AdvancementEntry selectedTab;
	public ClientAdvancementManager(MinecraftClient client, WorldSession worldSession) { throw new UnsupportedOperationException(); }
	public void onAdvancements(AdvancementUpdateS2CPacket packet) { throw new UnsupportedOperationException(); }
	public AdvancementManager getManager() { throw new UnsupportedOperationException(); }
	public void selectTab(AdvancementEntry tab, boolean local) { throw new UnsupportedOperationException(); }
	public void setListener(ClientAdvancementManager.Listener listener) { throw new UnsupportedOperationException(); }
	public AdvancementEntry get(Identifier id) { throw new UnsupportedOperationException(); }
	public interface Listener extends AdvancementManager.Listener {
		void setProgress(PlacedAdvancement advancement, AdvancementProgress progress);
		void selectTab(AdvancementEntry advancement);
	}
	public ClientAdvancementManager() {}
}
