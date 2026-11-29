package com.allawn.cryptography.groupkey;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.algorithm.MACUtil;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.groupkey.entity.GukCipherData;
import com.allawn.cryptography.groupkey.entity.GukConfig;
import com.allawn.cryptography.groupkey.entity.GukSignatureData;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.teesdk.type.HmacAlg;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GukManager {
    private static final String TAG = "GukManager";
    private final CryptoParameters.AlgorithmEnum mCipherMode = CryptoParameters.AlgorithmEnum.AES_CTR_NOPADDING;
    private GukConfig mConfig;
    private String mKeyLabel;
    private String mKeyVersion;

    public GukManager() {
        GukConfig gukConfig = new GukConfig();
        this.mConfig = gukConfig;
        this.mKeyLabel = gukConfig.getKeyLabel();
        this.mKeyVersion = null;
    }

    private static String getGukVersion(String str) throws TAInterfaceException, JSONException {
        return CryptoEngCmd.pkiHkdf1(str);
    }

    private static String hkdfGuk(String str, GukConfig gukConfig) throws TAInterfaceException, JSONException, InvalidAlgorithmException {
        return CryptoEngCmd.pkiHkdf0(str, gukConfig.getSalt(), gukConfig.getInfo(), gukConfig.getKeyLen(), HmacAlg.get(gukConfig.getHash()));
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(hkdfGuk(this.mKeyLabel, this.mConfig));
            String string = jSONObject.getString("okm");
            String string2 = jSONObject.getString(BRPluginConfig.VERSION);
            if (this.mConfig.getKeyVersion() == null || this.mConfig.getKeyVersion().equals(string2)) {
                return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(this.mCipherMode).setCryptoText(bArr).setIV(bArr2).setKey(KeyUtil.bytesToSecretKey(Base64Utils.decodeFromString(string), KeyUtil.AES)).build());
            }
            LogUtil.d(TAG, "decrypt: key version does not match key label, the actual key version is " + string2);
            return null;
        } catch (InvalidAlgorithmException | InvalidArgumentException | TAInterfaceException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public GukCipherData encrypt(byte[] bArr) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(hkdfGuk(this.mKeyLabel, this.mConfig));
            String string = jSONObject.getString("okm");
            this.mKeyVersion = jSONObject.getString(BRPluginConfig.VERSION);
            CipherContainer cipherContainerEncrypt = AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(this.mCipherMode).setCryptoText(bArr).setKey(KeyUtil.bytesToSecretKey(Base64Utils.decodeFromString(string), KeyUtil.AES)).build());
            GukCipherData gukCipherData = new GukCipherData();
            gukCipherData.setCipher(cipherContainerEncrypt.getCipher());
            gukCipherData.setIv(cipherContainerEncrypt.getIv());
            gukCipherData.setKeyLabel(this.mKeyLabel);
            gukCipherData.setKeyVersion(this.mKeyVersion);
            gukCipherData.setInfo(this.mConfig.getInfo());
            gukCipherData.setSalt(this.mConfig.getSalt());
            gukCipherData.setKeyLen(this.mConfig.getKeyLen());
            gukCipherData.setHash(this.mConfig.getHash());
            return gukCipherData;
        } catch (InvalidAlgorithmException | InvalidArgumentException | TAInterfaceException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public String getKeyLabel() {
        return this.mKeyLabel;
    }

    public String getKeyVersion() throws EncryptException {
        if (this.mKeyVersion == null) {
            try {
                this.mKeyVersion = getGukVersion(this.mKeyLabel);
            } catch (TAInterfaceException | JSONException e3) {
                throw new EncryptException(e3);
            }
        }
        return this.mKeyVersion;
    }

    public void setConfig(GukConfig gukConfig) {
        if (gukConfig != null) {
            this.mConfig = gukConfig;
            this.mKeyLabel = gukConfig.getKeyLabel();
            this.mKeyVersion = null;
        }
    }

    public GukSignatureData sign(byte[] bArr) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(hkdfGuk(this.mKeyLabel, this.mConfig));
            String string = jSONObject.getString("okm");
            this.mKeyVersion = jSONObject.getString(BRPluginConfig.VERSION);
            byte[] bArrSha256 = HashUtil.sha256(bArr);
            byte[] bArrHmacSha256 = MACUtil.hmacSha256(bArrSha256, Base64Utils.decodeFromString(string));
            GukSignatureData gukSignatureData = new GukSignatureData();
            gukSignatureData.setSignature(bArrHmacSha256);
            gukSignatureData.setDigest(bArrSha256);
            gukSignatureData.setKeyLabel(this.mKeyLabel);
            gukSignatureData.setKeyVersion(this.mKeyVersion);
            gukSignatureData.setInfo(this.mConfig.getInfo());
            gukSignatureData.setSalt(this.mConfig.getSalt());
            gukSignatureData.setKeyLen(this.mConfig.getKeyLen());
            gukSignatureData.setHash(this.mConfig.getHash());
            return gukSignatureData;
        } catch (InvalidAlgorithmException | TAInterfaceException | NoSuchAlgorithmException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(hkdfGuk(this.mKeyLabel, this.mConfig));
            String string = jSONObject.getString("okm");
            String string2 = jSONObject.getString(BRPluginConfig.VERSION);
            if (this.mConfig.getKeyVersion() == null || this.mConfig.getKeyVersion().equals(string2)) {
                if (Arrays.equals(bArr2, MACUtil.hmacSha256(bArr3, Base64Utils.decodeFromString(string)))) {
                    return Arrays.equals(bArr3, HashUtil.sha256(bArr));
                }
                return false;
            }
            LogUtil.d(TAG, "verify: key version does not match key label, the actual key version is " + string2);
            return false;
        } catch (InvalidAlgorithmException | TAInterfaceException | NoSuchAlgorithmException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
