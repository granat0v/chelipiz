package net.minecraft.network.encryption;

import com.google.common.primitives.Longs;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.bytes.ByteArrays;
import net.minecraft.network.PacketByteBuf;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.EncodedKeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Base64.Encoder;

public class NetworkEncryptionUtils {
	private static String AES;
	private static int AES_KEY_LENGTH;
	private static String RSA;
	private static int RSA_KEY_LENGTH;
	private static String ISO_8859_1;
	private static String SHA1;
	public static String SHA256_WITH_RSA;
	public static int SHA256_BITS;
	private static String RSA_PRIVATE_KEY_PREFIX;
	private static String RSA_PRIVATE_KEY_SUFFIX;
	public static String RSA_PUBLIC_KEY_PREFIX;
	private static String RSA_PUBLIC_KEY_SUFFIX;
	public static String LINEBREAK;
	public static Encoder BASE64_ENCODER;
	public static Codec<PublicKey> RSA_PUBLIC_KEY_CODEC;
	public static Codec<PrivateKey> RSA_PRIVATE_KEY_CODEC;
	public static SecretKey generateSecretKey() throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static KeyPair generateServerKeyPair() throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static byte[] computeServerId(String baseServerId, PublicKey publicKey, SecretKey secretKey) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	private static byte[] hash(byte[]... parts) throws Exception { throw new UnsupportedOperationException(); }
	private static <T extends Key>T decodePem(String key, String prefix, String suffix, NetworkEncryptionUtils.KeyDecoder<T> decoder) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static PrivateKey decodeRsaPrivateKeyPem(String key) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static PublicKey decodeRsaPublicKeyPem(String key) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static String encodeRsaPublicKey(PublicKey key) { throw new UnsupportedOperationException(); }
	public static String encodeRsaPrivateKey(PrivateKey key) { throw new UnsupportedOperationException(); }
	private static PrivateKey decodeEncodedRsaPrivateKey(byte[] key) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static PublicKey decodeEncodedRsaPublicKey(byte[] key) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static SecretKey decryptSecretKey(PrivateKey privateKey, byte[] encryptedSecretKey) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static byte[] encrypt(Key key, byte[] data) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public static byte[] decrypt(Key key, byte[] data) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	private static byte[] crypt(int opMode, Key key, byte[] data) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	private static Cipher createCipher(int opMode, String algorithm, Key key) throws Exception { throw new UnsupportedOperationException(); }
	public static Cipher cipherFromKey(int opMode, Key key) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	interface KeyDecoder<T> {
		T apply(byte[] key) throws NetworkEncryptionException;
	}
	public static class SecureRandomUtil {
		private static SecureRandom SECURE_RANDOM;
		public static long nextLong() { throw new UnsupportedOperationException(); }
	}
	public record SignatureData(long salt, byte signature) {
		public static NetworkEncryptionUtils.SignatureData NONE;
		public boolean isSignaturePresent() { throw new UnsupportedOperationException(); }
		public static void write(PacketByteBuf buf, NetworkEncryptionUtils.SignatureData signatureData) { throw new UnsupportedOperationException(); }
		public byte[] getSalt() { throw new UnsupportedOperationException(); }
	}
}
