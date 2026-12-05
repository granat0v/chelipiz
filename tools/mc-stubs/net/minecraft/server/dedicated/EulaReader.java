package net.minecraft.server.dedicated;

import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.util.Urls;
import org.slf4j.Logger;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class EulaReader {
	private static Logger LOGGER;
	private Path eulaFile;
	private boolean eulaAgreedTo;
	public EulaReader(Path eulaFile) { throw new UnsupportedOperationException(); }
	private boolean checkEulaAgreement() { throw new UnsupportedOperationException(); }
	public boolean isEulaAgreedTo() { throw new UnsupportedOperationException(); }
	private void createEulaFile() { throw new UnsupportedOperationException(); }
	public EulaReader() {}
}
