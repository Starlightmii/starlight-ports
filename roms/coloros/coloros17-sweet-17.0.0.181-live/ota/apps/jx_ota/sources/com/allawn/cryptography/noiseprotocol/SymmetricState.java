package com.allawn.cryptography.noiseprotocol;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.noiseprotocol.entity.CipherInfo;
import com.allawn.cryptography.noiseprotocol.entity.CipherStatePair;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHashEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.allawn.cryptography.util.cbor.CborException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SymmetricState {
    private static final String TAG = "SymmetricState";
    private byte[] ck;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f3070h;
    private boolean hasKey;
    private CipherState mCipherState;
    private MessageDigest mHash;

    public SymmetricState(String str, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum, NonceModeEnum nonceModeEnum) throws NoSuchAlgorithmException {
        MessageDigest messageDigestCreateHash = NoiseUtil.createHash(noiseHashEnum);
        this.mHash = messageDigestCreateHash;
        int digestLength = messageDigestCreateHash.getDigestLength();
        this.f3070h = new byte[digestLength];
        this.ck = new byte[digestLength];
        this.hasKey = false;
        this.mCipherState = new CipherState(noiseCipherEnum, nonceModeEnum);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length <= digestLength) {
            System.arraycopy(bytes, 0, this.f3070h, 0, bytes.length);
            byte[] bArr = this.f3070h;
            Arrays.fill(bArr, bytes.length, bArr.length, (byte) 0);
        } else {
            this.f3070h = hash(bytes);
        }
        System.arraycopy(this.f3070h, 0, this.ck, 0, digestLength);
    }

    private byte[] hash(byte[]... bArr) {
        this.mHash.reset();
        for (byte[] bArr2 : bArr) {
            this.mHash.update(bArr2);
        }
        return this.mHash.digest();
    }

    private void hkdf(byte[] bArr, byte[] bArr2, byte[]... bArr3) throws NoSuchAlgorithmException, InvalidKeyException {
        hkdf(bArr, bArr2, 0, bArr2.length, bArr3);
    }

    private byte[] hmac(byte[] bArr, byte[] bArr2, int i9, int i10) throws NoSuchAlgorithmException, InvalidKeyException {
        if (this.mHash.getAlgorithm().equals("SHA-256")) {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
            mac.update(bArr2, i9, i10);
            return mac.doFinal();
        }
        throw new NoSuchAlgorithmException("Hmac " + this.mHash.getAlgorithm() + " not found");
    }

    public byte[] decryptAndHash(byte[] bArr) throws EncryptException, CborException {
        byte[] bArrDecryptWithAd = this.hasKey ? this.mCipherState.decryptWithAd(this.f3070h, CipherInfo.createFromCborByteArray(bArr)) : bArr;
        mixHash(bArr);
        return bArrDecryptWithAd;
    }

    public void destroy() {
        this.hasKey = false;
        CipherState cipherState = this.mCipherState;
        if (cipherState != null) {
            cipherState.destroy();
            this.mCipherState = null;
        }
        MessageDigest messageDigest = this.mHash;
        if (messageDigest != null) {
            messageDigest.reset();
            this.mHash = null;
        }
        byte[] bArr = this.ck;
        if (bArr != null) {
            NoiseUtil.destroy(bArr);
            this.ck = null;
        }
        byte[] bArr2 = this.f3070h;
        if (bArr2 != null) {
            NoiseUtil.destroy(bArr2);
            this.f3070h = null;
        }
    }

    public byte[] encryptAndHash(byte[] bArr) throws EncryptException, CborException {
        if (this.hasKey) {
            bArr = this.mCipherState.encryptWithAd(this.f3070h, bArr).toCborByteArray();
        }
        mixHash(bArr);
        return bArr;
    }

    public boolean hasKey() {
        return this.hasKey;
    }

    public void mixHash(byte[] bArr) {
        this.f3070h = hash(this.f3070h, bArr);
    }

    public void mixKey(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[this.mCipherState.getKeyLength()];
        byte[] bArr3 = this.ck;
        hkdf(bArr3, bArr, bArr3, bArr2);
        this.mCipherState.initializeKey(bArr2);
        this.hasKey = true;
    }

    public void mixKeyAndHash(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        int digestLength = this.mHash.getDigestLength();
        byte[] bArr2 = new byte[this.mCipherState.getKeyLength()];
        int keyLength = this.mCipherState.getKeyLength();
        byte[] bArr3 = new byte[keyLength];
        byte[] bArr4 = this.ck;
        hkdf(bArr4, bArr, bArr4, bArr2, bArr3);
        mixHash(bArr2);
        if (keyLength > digestLength) {
            byte[] bArr5 = new byte[digestLength];
            System.arraycopy(bArr3, 0, bArr5, 0, digestLength);
            bArr3 = bArr5;
        }
        this.mCipherState.initializeKey(bArr3);
        this.hasKey = true;
    }

    public CipherStatePair split() throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr = new byte[this.mCipherState.getKeyLength()];
        byte[] bArr2 = new byte[this.mCipherState.getKeyLength()];
        hkdf(this.ck, new byte[0], 0, 0, bArr, bArr2);
        return new CipherStatePair(this.mCipherState.fork(bArr), this.mCipherState.fork(bArr2));
    }

    private void hkdf(byte[] bArr, byte[] bArr2, int i9, int i10, byte[]... bArr3) throws NoSuchAlgorithmException, InvalidKeyException {
        int length = bArr3.length;
        int digestLength = this.mHash.getDigestLength();
        int i11 = digestLength + 1;
        byte[] bArr4 = new byte[i11];
        byte[] bArrHmac = hmac(bArr, bArr2, i9, i10);
        bArr4[0] = 1;
        byte[] bArrHmac2 = hmac(bArrHmac, bArr4, 0, 1);
        byte[] bArr5 = bArr3[0];
        System.arraycopy(bArrHmac2, 0, bArr5, 0, bArr5.length);
        System.arraycopy(bArrHmac2, 0, bArr4, 0, digestLength);
        if (length == 1) {
            return;
        }
        bArr4[digestLength] = 2;
        byte[] bArrHmac3 = hmac(bArrHmac, bArr4, 0, i11);
        byte[] bArr6 = bArr3[1];
        System.arraycopy(bArrHmac3, 0, bArr6, 0, bArr6.length);
        System.arraycopy(bArrHmac3, 0, bArr4, 0, digestLength);
        if (length == 2) {
            return;
        }
        bArr4[digestLength] = 3;
        byte[] bArrHmac4 = hmac(bArrHmac, bArr4, 0, i11);
        byte[] bArr7 = bArr3[2];
        System.arraycopy(bArrHmac4, 0, bArr7, 0, bArr7.length);
        System.arraycopy(bArrHmac4, 0, bArr4, 0, digestLength);
    }
}
