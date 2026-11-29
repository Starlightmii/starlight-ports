package defpackage;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.archivers.sevenz.a;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    static final String ALGORITHM = "AES";
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    static final String TRANSFORMATION = "AES/CBC/NoPadding";
    private final Cipher cipher;
    private final byte[] iv;
    private final int numCyclesPower;
    private final byte[] salt;

    public d(char[] cArr, byte[] bArr, byte[] bArr2, int i) {
        this.salt = bArr;
        this.iv = bArr2;
        this.numCyclesPower = i;
        SecretKeySpec secretKeySpecNewSecretKeySpec = newSecretKeySpec(a.sha256Password(cArr, i, bArr));
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            this.cipher = cipher;
            cipher.init(1, secretKeySpecNewSecretKeySpec, new IvParameterSpec(bArr2));
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Encryption error (do you have the JCE Unlimited Strength Jurisdiction Policy Files installed?)", e);
        }
    }

    public static SecretKeySpec newSecretKeySpec(byte[] bArr) {
        return new SecretKeySpec(bArr, ALGORITHM);
    }

    private static byte[] randomBytes(int i) {
        byte[] bArr = new byte[i];
        try {
            SecureRandom.getInstanceStrong().nextBytes(bArr);
            return bArr;
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No strong secure random available to generate strong AES key", e);
        }
    }

    public Cipher getCipher() {
        return this.cipher;
    }

    public byte[] getIv() {
        return this.iv;
    }

    public int getNumCyclesPower() {
        return this.numCyclesPower;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public d(char[] cArr) {
        this(cArr, EMPTY_BYTE_ARRAY, randomBytes(16), 19);
    }
}
