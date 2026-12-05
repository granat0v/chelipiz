package net.minecraft.client.session.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import java.util.List;
import java.util.Locale;

public enum AbuseReportReason {
	I_WANT_TO_REPORT_THEM, HATE_SPEECH, HARASSMENT_OR_BULLYING, SELF_HARM_OR_SUICIDE, IMMINENT_HARM, DEFAMATION_IMPERSONATION_FALSE_INFORMATION, ALCOHOL_TOBACCO_DRUGS, CHILD_SEXUAL_EXPLOITATION_OR_ABUSE, TERRORISM_OR_VIOLENT_EXTREMISM, NON_CONSENSUAL_INTIMATE_IMAGERY, SEXUALLY_INAPPROPRIATE;
	AbuseReportReason() {}
	private String id;
	private Text text;
	private Text description;
	AbuseReportReason(String id) { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public Text getDescription() { throw new UnsupportedOperationException(); }
	public static List<AbuseReportReason> getExcludedReasonsForType(AbuseReportType reportType) { throw new UnsupportedOperationException(); }
}
