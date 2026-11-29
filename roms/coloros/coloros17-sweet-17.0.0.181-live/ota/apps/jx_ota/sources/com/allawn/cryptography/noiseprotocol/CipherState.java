package com.allawn.cryptography.noiseprotocol;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.algorithm.KDFUtil;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.noiseprotocol.entity.CipherInfo;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.allawn.cryptography.util.KeyUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public class CipherState {
    private final int mIvLen;
    private final int mKeyLen;
    private final NoiseCipherEnum mNoiseCipher;
    private NonceModeEnum mNonceMode;
    private byte[] mKey = null;
    private int mNonce = 0;
    private byte[] mSalt = null;

    public CipherState(NoiseCipherEnum noiseCipherEnum, NonceModeEnum nonceModeEnum) {
        this.mNoiseCipher = noiseCipherEnum;
        this.mKeyLen = noiseCipherEnum.getKeyLen();
        this.mIvLen = noiseCipherEnum.getIvLen();
        this.mNonceMode = nonceModeEnum;
    }

    private void deriveKeyAndIv(byte[] bArr, byte[] bArr2, int i9, byte[] bArr3, int i10, byte[] bArr4) throws EncryptException {
        if (i9 < 0 || i9 > bArr3.length || i10 < 0 || i10 > bArr4.length) {
            throw new IllegalArgumentException();
        }
        if (bArr2 == null) {
            bArr2 = "".getBytes(StandardCharsets.UTF_8);
        }
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrHkdfWithSha256 = KDFUtil.hkdfWithSha256(bArr, bArr2, "Noise Key".getBytes(charset), i9);
        byte[] bArrHkdfWithSha257 = KDFUtil.hkdfWithSha256(bArr, bArr2, "Noise IV".getBytes(charset), i10);
        System.arraycopy(bArrHkdfWithSha256, 0, bArr3, 0, i9);
        System.arraycopy(bArrHkdfWithSha257, 0, bArr4, 0, i10);
    }

    public CipherState copy() {
        CipherState cipherState = new CipherState(this.mNoiseCipher, this.mNonceMode);
        byte[] bArr = this.mKey;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            cipherState.mKey = bArr2;
        }
        cipherState.mNonce = this.mNonce;
        byte[] bArr3 = this.mSalt;
        if (bArr3 != null) {
            byte[] bArr4 = new byte[bArr3.length];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            cipherState.mSalt = bArr4;
        }
        return cipherState;
    }

    public byte[] decryptWithAd(byte[] bArr, CipherInfo cipherInfo) throws EncryptException {
        SecretKey secretKeyBytesToSecretKey;
        byte[] iv;
        try {
            byte[] cipherText = cipherInfo.getCipherText();
            if (cipherText == null) {
                throw new InvalidArgumentException("The cipher text is not found");
            }
            if (this.mNonceMode == NonceModeEnum.TIME_XOR_IV) {
                int i9 = this.mKeyLen;
                byte[] bArr2 = new byte[i9];
                int i10 = this.mIvLen;
                byte[] bArr3 = new byte[i10];
                deriveKeyAndIv(this.mKey, this.mSalt, i9, bArr2, i10, bArr3);
                secretKeyBytesToSecretKey = KeyUtil.bytesToSecretKey(bArr2, KeyUtil.AES);
                long time = cipherInfo.getTime();
                if (time == -1) {
                    throw new InvalidArgumentException("The timestamp is not found");
                }
                byte[] bArr4 = new byte[8];
                NoiseUtil.longToBytes(time, bArr4, 0);
                iv = NoiseUtil.bitwiseXOR(bArr3, bArr4);
            } else {
                secretKeyBytesToSecretKey = KeyUtil.bytesToSecretKey(this.mKey, KeyUtil.AES);
                if (this.mNonceMode == NonceModeEnum.RANDOM_IV) {
                    iv = cipherInfo.getIv();
                    if (iv == null) {
                        throw new InvalidArgumentException("The random iv is not found");
                    }
                } else {
                    byte[] bArr5 = new byte[this.mIvLen];
                    Arrays.fill(bArr5, (byte) 0);
                    if (this.mNonceMode == NonceModeEnum.EXPLICIT_NONCE) {
                        int nonce = cipherInfo.getNonce();
                        if (nonce == -1) {
                            throw new InvalidArgumentException("The explicit nonce is not found");
                        }
                        NoiseUtil.intToBytes(nonce, bArr5, this.mIvLen - 4);
                    } else {
                        NoiseUtil.intToBytes(this.mNonce, bArr5, this.mIvLen - 4);
                    }
                    iv = bArr5;
                }
            }
            this.mNonce++;
            return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(this.mNoiseCipher.getAlgorithm()).setKey(secretKeyBytesToSecretKey).setIV(iv).setAad(bArr).setCryptoText(cipherText).build());
        } catch (EncryptException | InvalidArgumentException e3) {
            throw new EncryptException(e3);
        }
    }

    public void destroy() {
        NoiseUtil.destroy(this.mKey);
    }

    public CipherInfo encryptWithAd(byte[] bArr, byte[] bArr2) throws EncryptException {
        SecretKey secretKeyBytesToSecretKey;
        try {
            CipherInfo cipherInfo = new CipherInfo();
            int i9 = this.mIvLen;
            byte[] bArrBitwiseXOR = new byte[i9];
            if (this.mNonceMode == NonceModeEnum.TIME_XOR_IV) {
                int i10 = this.mKeyLen;
                byte[] bArr3 = new byte[i10];
                deriveKeyAndIv(this.mKey, this.mSalt, i10, bArr3, i9, bArrBitwiseXOR);
                secretKeyBytesToSecretKey = KeyUtil.bytesToSecretKey(bArr3, KeyUtil.AES);
                long jCurrentTimeMillis = System.currentTimeMillis();
                cipherInfo.setTime(jCurrentTimeMillis);
                byte[] bArr4 = new byte[8];
                NoiseUtil.longToBytes(jCurrentTimeMillis, bArr4, 0);
                bArrBitwiseXOR = NoiseUtil.bitwiseXOR(bArrBitwiseXOR, bArr4);
            } else {
                secretKeyBytesToSecretKey = KeyUtil.bytesToSecretKey(this.mKey, KeyUtil.AES);
                if (this.mNonceMode == NonceModeEnum.RANDOM_IV) {
                    new SecureRandom().nextBytes(bArrBitwiseXOR);
                    cipherInfo.setIv(bArrBitwiseXOR);
                } else {
                    Arrays.fill(bArrBitwiseXOR, (byte) 0);
                    NoiseUtil.intToBytes(this.mNonce, bArrBitwiseXOR, this.mIvLen - 4);
                    if (this.mNonceMode == NonceModeEnum.EXPLICIT_NONCE) {
                        cipherInfo.setNonce(this.mNonce);
                    }
                }
            }
            cipherInfo.setCipherText(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(this.mNoiseCipher.getAlgorithm()).setKey(secretKeyBytesToSecretKey).setIV(bArrBitwiseXOR).setAad(bArr).setCryptoText(bArr2).build()).getCipher());
            this.mNonce++;
            return cipherInfo;
        } catch (EncryptException | InvalidArgumentException e3) {
            throw new EncryptException(e3);
        }
    }

    public CipherState fork(byte[] bArr) {
        CipherState cipherState = new CipherState(this.mNoiseCipher, this.mNonceMode);
        cipherState.initializeKey(bArr);
        return cipherState;
    }

    public byte[] getKey() {
        return this.mKey;
    }

    public int getKeyLength() {
        return this.mKeyLen;
    }

    public boolean hasKey() {
        return this.mKey != null;
    }

    public void initializeKey(byte[] bArr) {
        this.mKey = bArr;
        this.mNonce = 0;
    }

    public void reKey() throws EncryptException, InvalidArgumentException {
        byte[] bArr = new byte[this.mIvLen];
        Arrays.fill(bArr, (byte) 0);
        NoiseUtil.intToBytes((int) (Math.pow(2.0d, 64.0d) - 1.0d), bArr, this.mIvLen - 4);
        byte[] bArr2 = new byte[this.mKeyLen];
        Arrays.fill(bArr2, (byte) 0);
        System.arraycopy(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(this.mNoiseCipher.getAlgorithm()).setKey(KeyUtil.bytesToSecretKey(this.mKey, KeyUtil.AES)).setIV(bArr).setAad(new byte[0]).setCryptoText(bArr2).build()).getCipher(), 0, this.mKey, 0, this.mKeyLen);
    }

    public void resetNonceMode(NonceModeEnum nonceModeEnum) {
        this.mNonceMode = nonceModeEnum;
    }

    public void resetSalt(byte[] bArr) {
        this.mSalt = bArr;
    }

    public void setNonce(int i9) {
        this.mNonce = i9;
    }
}
