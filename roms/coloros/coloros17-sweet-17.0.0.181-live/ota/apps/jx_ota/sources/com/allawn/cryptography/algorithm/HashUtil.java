package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.LogUtil;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class HashUtil {
    private static final String SHA224 = "SHA-224";
    private static final int SHA224_MESSAGE_BLOCK_SIZE = 64;
    private static final String SHA256 = "SHA-256";
    private static final int SHA256_MESSAGE_BLOCK_SIZE = 64;
    private static final String SHA384 = "SHA-384";
    private static final int SHA384_MESSAGE_BLOCK_SIZE = 128;
    private static final String SHA512 = "SHA-512";
    private static final int SHA512_MESSAGE_BLOCK_SIZE = 128;
    private static final String TAG = "HashUtil";

    public static int getSHABlockSize(String str) throws NoSuchAlgorithmException {
        str.getClass();
        switch (str) {
            case "SHA-224":
            case "SHA-256":
                return 64;
            case "SHA-384":
            case "SHA-512":
                return 128;
            default:
                throw new NoSuchAlgorithmException(str.concat(" not available"));
        }
    }

    private static byte[] sha2(String str, byte[]... bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        for (byte[] bArr2 : bArr) {
            messageDigest.update(bArr2);
        }
        return messageDigest.digest();
    }

    public static byte[] sha256(byte[]... bArr) throws NoSuchAlgorithmException {
        return sha2(SHA256, bArr);
    }

    public static byte[] sha384(byte[]... bArr) throws NoSuchAlgorithmException {
        return sha2(SHA384, bArr);
    }

    public static byte[] sha512(byte[]... bArr) throws NoSuchAlgorithmException {
        return sha2(SHA512, bArr);
    }

    public static String sha256(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Base64Utils.encodeToString(sha256(str.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e3) {
            LogUtil.e(TAG, "sha256 error: " + e3);
            return null;
        }
    }
}
