package net.minecraft.client.session;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public enum BanReason {
	GENERIC_VIOLATION, FALSE_REPORTING, HATE_SPEECH, HATE_TERRORISM_NOTORIOUS_FIGURE, HARASSMENT_OR_BULLYING, DEFAMATION_IMPERSONATION_FALSE_INFORMATION, DRUGS, FRAUD, SPAM_OR_ADVERTISING, NUDITY_OR_PORNOGRAPHY, SEXUALLY_INAPPROPRIATE, EXTREME_VIOLENCE_OR_GORE, IMMINENT_HARM_TO_PERSON_OR_PROPERTY;
	BanReason() {}
	private Text description;
	BanReason(String id) { throw new UnsupportedOperationException(); }
	public Text getDescription() { throw new UnsupportedOperationException(); }
	public static BanReason byId(int id) { throw new UnsupportedOperationException(); }
}
