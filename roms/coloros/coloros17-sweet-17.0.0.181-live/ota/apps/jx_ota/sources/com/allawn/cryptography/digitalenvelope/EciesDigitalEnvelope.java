package com.allawn.cryptography.digitalenvelope;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesCurveEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesKDFEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationInfo;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationParam;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EciesDigitalEnvelope {
    private final DigitalEnvelopeCipherEnum mCipherMode;
    private PrivateKey mReceiverPrivateKey;
    private PublicKey mReceiverPublicKey;
    private final EciesCurveEnum mCurve = EciesCurveEnum.NIST_P;
    private final EciesKDFEnum mKdfMode = EciesKDFEnum.HKDF256;
    private SecretKey mSecretKey = null;
    private boolean useDevicePrivateKey = false;
    private EciesNegotiationParam mNegotiationParam = null;

    public EciesDigitalEnvelope(DigitalEnvelopeCipherEnum digitalEnvelopeCipherEnum) {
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

    public void isUseDevicePrivateKey(boolean z10) {
        this.useDevicePrivateKey = z10;
    }

    public void setDecryptPrivateKey(PrivateKey privateKey) {
        this.mReceiverPrivateKey = privateKey;
    }

    public void setEncryptPublicKey(PublicKey publicKey) {
        this.mReceiverPublicKey = publicKey;
    }

    public void setNegotiationParam(EciesNegotiationParam eciesNegotiationParam) {
        this.mNegotiationParam = eciesNegotiationParam;
    }

    public byte[] decrypt(byte[] bArr, String str) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            CipherContainer cipherContainer = EciesDigitalEnvelopeUtil.getCipherContainer(jSONObject);
            this.mSecretKey = EciesDigitalEnvelopeUtil.getDecryptKey(this.mCurve, this.mKdfMode, this.mReceiverPrivateKey, jSONObject, this.mCipherMode.getKeyLen(), this.useDevicePrivateKey);
            if (EncryptEnum.AES == this.mCipherMode.getKeyType()) {
                return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(this.mCipherMode.getAlgorithm()).setCryptoText(cipherContainer.getCipher()).setKey(this.mSecretKey).setIV(cipherContainer.getIv()).setAad(bArr).build());
            }
            throw new InvalidAlgorithmException(this.mCipherMode.getKeyType().name());
        } catch (InvalidAlgorithmException | InvalidArgumentException | TAInterfaceException | InvalidAlgorithmParameterException | NoSuchAlgorithmException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public String encrypt(byte[] bArr, byte[] bArr2) throws EncryptException {
        try {
            EciesNegotiationInfo eciesNegotiationInfo = new EciesNegotiationInfo();
            this.mSecretKey = EciesDigitalEnvelopeUtil.negotiateEncryptKey(this.mCurve, this.mKdfMode, this.mReceiverPublicKey, this.mNegotiationParam, this.mCipherMode.getKeyLen(), eciesNegotiationInfo);
            if (EncryptEnum.AES != this.mCipherMode.getKeyType()) {
                throw new InvalidAlgorithmException(this.mCipherMode.getKeyType().name());
            }
            return EciesDigitalEnvelopeUtil.packEciesDigitalEnvelopeCipher(this.mKdfMode, eciesNegotiationInfo, AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(this.mCipherMode.getAlgorithm()).setCryptoText(bArr2).setKey(this.mSecretKey).setAad(bArr).build()));
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
