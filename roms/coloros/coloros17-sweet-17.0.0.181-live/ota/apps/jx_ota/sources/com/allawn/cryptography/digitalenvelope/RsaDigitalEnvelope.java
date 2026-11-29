package com.allawn.cryptography.digitalenvelope;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RsaDigitalEnvelope {
    private static final int BYTE_TO_BIT_MULTIPLE = 8;
    private static final String PROTECTED_KEY_TAG = "protectedKey";
    private final DigitalEnvelopeCipherEnum mCipherMode;
    private PrivateKey mReceiverPrivateKey;
    private PublicKey mReceiverPublicKey;
    private SecretKey mSecretKey = null;

    public RsaDigitalEnvelope(DigitalEnvelopeCipherEnum digitalEnvelopeCipherEnum) {
        this.mCipherMode = digitalEnvelopeCipherEnum;
    }

    public void clearSecretKey() {
        this.mSecretKey = null;
    }

    public byte[] decrypt(String str) throws EncryptException {
        return decrypt(null, str);
    }

    public String encrypt(byte[] bArr) throws EncryptException {
        return encrypt(null, bArr);
    }

    public SecretKey getSecretKey() {
        return this.mSecretKey;
    }

    public void setDecryptPrivateKey(PrivateKey privateKey) {
        this.mReceiverPrivateKey = privateKey;
    }

    public void setEncryptPublicKey(PublicKey publicKey) {
        this.mReceiverPublicKey = publicKey;
    }

    public byte[] decrypt(byte[] bArr, String str) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            CipherContainer cipherContainerUnwrap = CipherUtil.unwrap(jSONObject.getJSONObject(CipherUtil.CIPHER_INFO_TAG).toString());
            this.mSecretKey = RsaDigitalEnvelopeUtil.getDecryptKey(Base64Utils.decodeFromString(jSONObject.getString("protectedKey")), this.mReceiverPrivateKey);
            if (EncryptEnum.AES == this.mCipherMode.getKeyType()) {
                return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(this.mCipherMode.getAlgorithm()).setCryptoText(cipherContainerUnwrap.getCipher()).setKey(this.mSecretKey).setIV(cipherContainerUnwrap.getIv()).setAad(bArr).build());
            }
            throw new IllegalArgumentException(this.mCipherMode.getKeyType().name());
        } catch (InvalidArgumentException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public String encrypt(byte[] bArr, byte[] bArr2) throws EncryptException {
        try {
            this.mSecretKey = RsaDigitalEnvelopeUtil.generateEncryptKey(this.mCipherMode.getKeyType(), this.mCipherMode.getKeyLen() * 8);
            if (EncryptEnum.AES != this.mCipherMode.getKeyType()) {
                throw new IllegalArgumentException(this.mCipherMode.getKeyType().name());
            }
            CipherContainer cipherContainerEncrypt = AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(this.mCipherMode.getAlgorithm()).setCryptoText(bArr2).setKey(this.mSecretKey).setAad(bArr).build());
            byte[] bArrGenerateProtectedKey = RsaDigitalEnvelopeUtil.generateProtectedKey(this.mSecretKey, this.mReceiverPublicKey);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("protectedKey", Base64Utils.encodeToString(bArrGenerateProtectedKey));
            jSONObject.put(CipherUtil.CIPHER_INFO_TAG, new JSONObject(CipherUtil.wrap(cipherContainerEncrypt)));
            return jSONObject.toString();
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
