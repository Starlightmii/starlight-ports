package com.allawn.cryptography;

import android.annotation.SuppressLint;
import com.allawn.cryptography.authentication.ChallengeClient;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.entity.BizPublicKeyConfig;
import com.allawn.cryptography.entity.CryptoInitParameters;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SignatureAlgorithmEnum;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.filecipher.FileCipherSession;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Crypto {
    private static final Object mLock = new Object();
    private static final AtomicBoolean sInitialized = new AtomicBoolean(false);

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Crypto sInstance;
    private CryptoCore mCore;

    private Crypto() {
    }

    public static ChallengeClient acquireChallengeClient(String str) throws BizDataNotFoundException {
        return getInstance().mCore.acquireChallengeClient(str);
    }

    public static FileCipherSession acquireFileCipherSession(String str, String str2) {
        return getInstance().mCore.acquireFileCipherSession(str, str2);
    }

    public static Session acquireSession(String str) {
        return getInstance().mCore.acquireSession(str, null);
    }

    private void attach(CryptoInitParameters cryptoInitParameters) {
        synchronized (this) {
            try {
                if (this.mCore == null) {
                    this.mCore = new CryptoCore(cryptoInitParameters, cryptoInitParameters.getSessionExpireTime());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static boolean auth(String str, String str2, String str3) throws AuthException {
        return getInstance().mCore.auth(str, str2, str3);
    }

    public static void clearBizMemoryData(String str) {
        getInstance().mCore.clearBizMemoryData(str);
    }

    public static String getApplicationKeyAccessId(String str, boolean z10) throws EncryptException {
        return getInstance().mCore.getApplicationKeyAccessId(str, z10);
    }

    public static long getBizCertVersion(String str) throws BizDataNotFoundException {
        return getInstance().mCore.getBizCertVersion(str);
    }

    private static Crypto getInstance() {
        if (sInstance == null) {
            synchronized (mLock) {
                try {
                    if (sInstance == null) {
                        sInstance = new Crypto();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static void init(CryptoInitParameters cryptoInitParameters) {
        AtomicBoolean atomicBoolean = sInitialized;
        if (atomicBoolean.get()) {
            return;
        }
        getInstance().attach(cryptoInitParameters);
        atomicBoolean.set(true);
    }

    public static void refreshApplicationKeyPair(String str) {
        getInstance().mCore.refreshApplicationKeyPair(str);
    }

    public static boolean releaseSession(Session session) {
        return getInstance().mCore.releaseSession(session);
    }

    public static void updateAccountToken(String str, String str2) {
        getInstance().mCore.updateAccountAuthMsg(str, str2);
    }

    public static void updateBizHostname(String str, String str2) {
        getInstance().mCore.updateBizHostname(str, str2);
    }

    public static void updateBizPublicKey(String str, BizPublicKeyConfig bizPublicKeyConfig) {
        getInstance().mCore.updateBizPublicKey(str, bizPublicKeyConfig);
    }

    public static boolean verify(String str, long j2, byte[] bArr, byte[] bArr2, SignatureAlgorithmEnum signatureAlgorithmEnum) throws AuthException {
        return getInstance().mCore.verify(str, j2, bArr, bArr2, signatureAlgorithmEnum);
    }

    public static Session acquireSession(String str, Map<String, NegotiationParam> map) {
        return getInstance().mCore.acquireSession(str, map);
    }
}
