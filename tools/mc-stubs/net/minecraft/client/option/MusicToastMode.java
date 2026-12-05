package net.minecraft.client.option;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;

public enum MusicToastMode implements StringIdentifiable {
	NEVER, PAUSE, PAUSE_AND_TOAST;
	MusicToastMode() {}
	public static Codec<MusicToastMode> CODEC;
	private String id;
	private Text text;
	private Text tooltipText;
	MusicToastMode(String id, String translationKey) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public Text getTooltipText() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean canShow() { throw new UnsupportedOperationException(); }
	public boolean canShowAsToast() { throw new UnsupportedOperationException(); }
}
