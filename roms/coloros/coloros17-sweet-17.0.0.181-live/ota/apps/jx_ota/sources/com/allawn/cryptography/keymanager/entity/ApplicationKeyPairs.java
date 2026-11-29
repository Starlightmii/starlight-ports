package com.allawn.cryptography.keymanager.entity;

import android.content.Context;
import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.LogUtil;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public class ApplicationKeyPairs {
    private static final String KEY_FOR_ENCRYPT = "enc";
    private static final String KEY_FOR_SIGN = "sign";
    private static final String TAG = "ApplicationKeyPairs";
    private String mAccessId;
    private String mAlias4Encrypt;
    private String mAlias4Sign;
    private String mBizId;
    private final Context mContext;
    private PrivateKey mPrivateKey4Encrypt;
    private PrivateKey mPrivateKey4Sign;
    private PublicKey mPublicKey4Encrypt;
    private PublicKey mPublicKey4Sign;
    private String mVersion;
    private String mDeviceId = null;
    private String mAccountAuthMsg = null;
    private String mAccountAuthMsgHash = null;
    private long mInvalidTime = -1;
    private boolean isRegisterWithTrustRoot = false;

    public ApplicationKeyPairs(Context context) {
        this.mContext = context;
    }

    private KeyPair getKeyPair(String str) throws InvalidKeyException {
        PublicKey publicKey;
        String str2;
        if (KEY_FOR_ENCRYPT.equals(str)) {
            publicKey = this.mPublicKey4Encrypt;
            str2 = this.mAlias4Encrypt;
        } else {
            if (!KEY_FOR_SIGN.equals(str)) {
                throw new IllegalArgumentException(e.D("No key for ", str));
            }
            publicKey = this.mPublicKey4Sign;
            str2 = this.mAlias4Sign;
        }
        if (publicKey == null || str2 == null) {
            return null;
        }
        try {
            KeyPair ecKeyPair = CryptoKeyStore.getEcKeyPair(this.mContext, str2);
            if (ecKeyPair == null) {
                throw new InvalidKeyException("The application key used for " + str + " was deleted");
            }
            if (publicKey.equals(ecKeyPair.getPublic())) {
                if (KEY_FOR_ENCRYPT.equals(str)) {
                    this.mPrivateKey4Encrypt = ecKeyPair.getPrivate();
                } else {
                    this.mPrivateKey4Sign = ecKeyPair.getPrivate();
                }
                return ecKeyPair;
            }
            throw new InvalidKeyException("The application key used for " + str + " was overwritten");
        } catch (EncryptException e3) {
            throw new InvalidKeyException("The application key used for " + str + " missing. " + e3);
        }
    }

    public boolean consistencyCheck() {
        PrivateKey privateKeyForEncrypt;
        PrivateKey privateKeyForSign = null;
        try {
            privateKeyForEncrypt = getPrivateKeyForEncrypt();
            try {
                privateKeyForSign = getPrivateKeyForSign();
            } catch (InvalidKeyException e3) {
                e = e3;
                LogUtil.w(TAG, "validCheck: " + e);
            }
        } catch (InvalidKeyException e10) {
            e = e10;
            privateKeyForEncrypt = null;
        }
        return (privateKeyForEncrypt == null || privateKeyForSign == null) ? false : true;
    }

    public String getAccessId() {
        return this.mAccessId;
    }

    public String getAccountAuthMsg() {
        return this.mAccountAuthMsg;
    }

    public String getAccountAuthMsgHash() {
        return this.mAccountAuthMsgHash;
    }

    public String getAliasForEncrypt() {
        return this.mAlias4Encrypt;
    }

    public String getAliasForSign() {
        return this.mAlias4Sign;
    }

    public String getBizId() {
        return this.mBizId;
    }

    public String getDevice() {
        return this.mDeviceId;
    }

    public long getInvalidTime() {
        return this.mInvalidTime;
    }

    public PrivateKey getPrivateKeyForEncrypt() throws InvalidKeyException {
        if (this.mPrivateKey4Encrypt == null) {
            getKeyPair(KEY_FOR_ENCRYPT);
        }
        return this.mPrivateKey4Encrypt;
    }

    public PrivateKey getPrivateKeyForSign() throws InvalidKeyException {
        if (this.mPrivateKey4Sign == null) {
            getKeyPair(KEY_FOR_SIGN);
        }
        return this.mPrivateKey4Sign;
    }

    public PublicKey getPublicKeyForEncrypt() {
        return this.mPublicKey4Encrypt;
    }

    public PublicKey getPublicKeyForSign() {
        return this.mPublicKey4Sign;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public boolean isExpired() {
        return DateUtil.now() > this.mInvalidTime;
    }

    public boolean isRegisterWithTrustRoot() {
        return this.isRegisterWithTrustRoot;
    }

    public void setAccessId(String str) {
        this.mAccessId = str;
    }

    public void setAccountAuthMsg(String str) {
        this.mAccountAuthMsg = str;
        this.mAccountAuthMsgHash = HashUtil.sha256(str);
    }

    public void setAccountAuthMsgHash(String str) {
        this.mAccountAuthMsgHash = str;
    }

    public void setBizId(String str) {
        this.mBizId = str;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setInvalidTime(long j2) {
        this.mInvalidTime = j2;
    }

    public void setPublicKeyForEncrypt(PublicKey publicKey, String str) {
        this.mPublicKey4Encrypt = publicKey;
        this.mAlias4Encrypt = str;
    }

    public void setPublicKeyForSign(PublicKey publicKey, String str) {
        this.mPublicKey4Sign = publicKey;
        this.mAlias4Sign = str;
    }

    public void setRegisterWithTrustRoot(boolean z10) {
        this.isRegisterWithTrustRoot = z10;
    }

    public void setVersion(String str) {
        this.mVersion = str;
    }
}
