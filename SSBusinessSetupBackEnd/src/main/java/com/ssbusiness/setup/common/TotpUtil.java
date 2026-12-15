package com.ssbusiness.setup.common;

import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.time.Instant;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base32;

public final class TotpUtil {

    private static final String HMAC_ALGO = "HmacSHA1";
    private static final int DIGITS = 6;
    private static final int TIME_STEP_SECONDS = 30;
    private static final Base32 BASE32 = new Base32();
    private static final SecureRandom RANDOM = new SecureRandom();

    private TotpUtil() {}

    public static String generateSecret() {
        byte[] buffer = new byte[20]; // 160-bit secret
        RANDOM.nextBytes(buffer);
        return BASE32.encodeToString(buffer).replace("=", "");
    }

    public static String buildOtpAuthUrl(String issuer, String account, String secret) {
        String encIssuer = urlEncode(issuer);
        String encAccount = urlEncode(account);
        return String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s&digits=%d&period=%d",
                encIssuer, encAccount, secret, encIssuer, DIGITS, TIME_STEP_SECONDS);
    }

    public static boolean verifyCode(String secret, int code) {
        if (secret == null || secret.isEmpty()) return false;
        long timestep = Instant.now().getEpochSecond() / TIME_STEP_SECONDS;
        // allow small window +/- 1 timestep for clock skew
        for (long i = -1; i <= 1; i++) {
            if (generateCode(secret, timestep + i) == code) {
                return true;
            }
        }
        return false;
    }

    private static int generateCode(String secret, long timestep) {
        try {
            byte[] key = BASE32.decode(secret);
            byte[] data = ByteBuffer.allocate(8).putLong(timestep).array();

            Mac mac = Mac.getInstance(HMAC_ALGO);
            mac.init(new SecretKeySpec(key, HMAC_ALGO));
            byte[] hash = mac.doFinal(data);

            int offset = hash[hash.length - 1] & 0x0F;
            int binary = ((hash[offset] & 0x7f) << 24) |
                    ((hash[offset + 1] & 0xff) << 16) |
                    ((hash[offset + 2] & 0xff) << 8) |
                    (hash[offset + 3] & 0xff);

            int otp = binary % (int) Math.pow(10, DIGITS);
            return otp;
        } catch (GeneralSecurityException e) {
            return -1;
        }
    }

    private static String urlEncode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}

