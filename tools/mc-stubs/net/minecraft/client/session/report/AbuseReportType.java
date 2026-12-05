package net.minecraft.client.session.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Locale;

public enum AbuseReportType {
	CHAT, SKIN, USERNAME;
	AbuseReportType() {}
	private String name;
	AbuseReportType(String name) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
