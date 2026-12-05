package net.minecraft.server.dedicated.management;

import com.mojang.logging.LogUtils;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import org.slf4j.Logger;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.KeyStore;

public class ManagementServerEncryption {
	private static String PASSWORD_ENVIRONMENT_VARIABLE_NAME;
	private static String PASSWORD_PROPERTY_NAME;
	private static Logger LOGGER;
	public static SslContext createContext(String keystore, String password) throws Exception { throw new UnsupportedOperationException(); }
	private static String getKeystorePassword(String fallback) { throw new UnsupportedOperationException(); }
	private static SslContext createContext(File keystore, String password) throws Exception { throw new UnsupportedOperationException(); }
	public static void logInstructions() { throw new UnsupportedOperationException(); }
}
