package laundry.util;

import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordUtil {
    private PasswordUtil() { }

    public static String hash(char[] password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        Base64.Encoder enc = Base64.getEncoder();
        return enc.encodeToString(salt) + ":" + enc.encodeToString(pbkdf2(password, salt));
    }

    public static boolean cocok(char[] password, String tersimpan) {
        String[] bagian = tersimpan.split(":");
        byte[] salt = Base64.getDecoder().decode(bagian[0]);
        byte[] asli = Base64.getDecoder().decode(bagian[1]);
        return MessageDigest.isEqual(asli, pbkdf2(password, salt));
    }

    private static byte[] pbkdf2(char[] password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password, salt, 65536, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Gagal membuat hash", e);
        }
    }
}