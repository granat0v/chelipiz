package net.minecraft.client.session;

import com.mojang.authlib.minecraft.BanDetails;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Urls;
import net.minecraft.util.Util;
import org.apache.commons.lang3.StringUtils;
import java.net.URI;
import java.time.Duration;
import java.time.Instant;

public class Bans {
	private static Text TEMPORARY_TITLE;
	private static Text PERMANENT_TITLE;
	public static Text NAME_TITLE;
	private static Text SKIN_TITLE;
	private static Text SKIN_DESCRIPTION;
	public static ConfirmLinkScreen createBanScreen(BooleanConsumer callback, BanDetails banDetails) { throw new UnsupportedOperationException(); }
	public static ConfirmLinkScreen createSkinBanScreen(Runnable onClose) { throw new UnsupportedOperationException(); }
	public static ConfirmLinkScreen createUsernameBanScreen(String username, Runnable onClose) { throw new UnsupportedOperationException(); }
	private static Text getTitle(BanDetails banDetails) { throw new UnsupportedOperationException(); }
	private static Text getDescriptionText(BanDetails banDetails) { throw new UnsupportedOperationException(); }
	private static Text getReasonText(BanDetails banDetails) { throw new UnsupportedOperationException(); }
	private static Text getDurationText(BanDetails banDetails) { throw new UnsupportedOperationException(); }
	private static Text getTemporaryBanDurationText(BanDetails banDetails) { throw new UnsupportedOperationException(); }
	private static boolean isTemporary(BanDetails banDetails) { throw new UnsupportedOperationException(); }
}
