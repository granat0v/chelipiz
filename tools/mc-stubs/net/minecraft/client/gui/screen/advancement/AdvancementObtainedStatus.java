package net.minecraft.client.gui.screen.advancement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.util.Identifier;

public enum AdvancementObtainedStatus {
	OBTAINED, UNOBTAINED;
	AdvancementObtainedStatus() {}
	private Identifier boxTexture;
	private Identifier taskFrameTexture;
	private Identifier challengeFrameTexture;
	private Identifier goalFrameTexture;
	AdvancementObtainedStatus(Identifier boxTexture, Identifier taskFrameTexture, Identifier challengeFrameTexture, Identifier goalFrameTexture) { throw new UnsupportedOperationException(); }
	public Identifier getBoxTexture() { throw new UnsupportedOperationException(); }
	public Identifier getFrameTexture(AdvancementFrame frame) { throw new UnsupportedOperationException(); }
}
