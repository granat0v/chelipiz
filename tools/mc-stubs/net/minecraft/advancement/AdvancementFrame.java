package net.minecraft.advancement;

import com.mojang.serialization.Codec;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;

public enum AdvancementFrame implements StringIdentifiable {
	TASK, CHALLENGE, GOAL;
	AdvancementFrame() {}
	public static Codec<AdvancementFrame> CODEC;
	private String id;
	private Formatting titleFormat;
	private Text toastText;
	AdvancementFrame(String id, Formatting titleFormat) { throw new UnsupportedOperationException(); }
	public Formatting getTitleFormat() { throw new UnsupportedOperationException(); }
	public Text getToastText() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public MutableText getChatAnnouncementText(AdvancementEntry advancementEntry, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
}
