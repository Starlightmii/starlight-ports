package com.allawn.cryptography.cpace;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.KDFUtil;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.teesdk.type.HmacAlg;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.ThreadUtil;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CPaceSession {
    private static final String BIZ = "bizId";
    private static final String CI = "clientIdentifier";
    private static final String DEFAULT_GUK_KEY_LABEL = "SMYijOgbT1JfVMug";
    private static final String DEVICE = "deviceId";
    private static final String ENC_INFO = "cpace_encryption_subisk";
    private static final String GUK_LABEL = "label";
    private static final String HANDSHAKE_PATH = "/crypto/keysuit/negotiation/cpace";
    private static final String MAC_INFO = "cpace_mac_subisk";
    private static final String MESSAGE = "message";
    private static final String NEGOTIATION_VERSION = "negotiationVersion";
    private static final String NONCE = "nonce";
    private static final String PRS_INFO = "cpace_prs";
    private static final int PSK_KEY_LEN = 32;
    private static final String PSK_VERSION = "pskVersion";
    private static final String SCENE = "scene";
    private static final String SID = "sid";
    private static final String TAG = "CPaceSession";
    private String mBiz;
    private String mCI;
    private final CPace mCPace = new CPace();
    private String mDevice;
    private String mHostname;
    private byte[] mISK;
    private long mNegotiationVersion;
    private String mScene;
    private String mSid;

    private String generatePsk(final byte[] bArr) throws ExecutionException, InterruptedException, TimeoutException {
        return (String) ThreadUtil.postOnBackgroundThread(new Callable<String>() { // from class: com.allawn.cryptography.cpace.CPaceSession.1
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                return CryptoEngCmd.pkiHkdf0(CPaceSession.DEFAULT_GUK_KEY_LABEL, bArr, CPaceSession.PRS_INFO.getBytes(StandardCharsets.UTF_8), 32, HmacAlg.HMAC_SHA256);
            }
        }).get(1L, TimeUnit.SECONDS);
    }

    public SecretKey generateEncryptSecretKey(int i9) throws EncryptException {
        return generateSecretKey(ENC_INFO.getBytes(StandardCharsets.UTF_8), i9);
    }

    public SecretKey generateMacSecretKey(int i9) throws EncryptException {
        return generateSecretKey((MAC_INFO + this.mDevice).getBytes(StandardCharsets.UTF_8), i9);
    }

    public SecretKey generateSecretKey(byte[] bArr, int i9) throws EncryptException {
        byte[] bArr2 = this.mISK;
        if (bArr2 == null) {
            return null;
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException("Key len must be greater than 0");
        }
        if (bArr != null) {
            return KeyUtil.bytesToSecretKey(KDFUtil.hkdfWithSha256(bArr2, new byte[32], bArr, i9), KeyUtil.AES);
        }
        throw new IllegalArgumentException("the kdf info parameter must be non-null");
    }

    public void handshake() throws ExecutionException, EncryptException, JSONException, InterruptedException, TimeoutException, IOException {
        try {
            this.mCPace.clear();
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            JSONObject jSONObject = new JSONObject(generatePsk(bArr));
            String string = jSONObject.getString("okm");
            String string2 = jSONObject.getString(BRPluginConfig.VERSION);
            this.mCPace.setPrs(Base64Utils.decodeFromString(string));
            byte[] msg1 = this.mCPace.getMsg1();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BIZ, this.mBiz);
            jSONObject2.put(CI, this.mCI);
            jSONObject2.put(DEVICE, this.mDevice);
            jSONObject2.put(SCENE, this.mScene);
            jSONObject2.put("message", Base64Utils.encodeToString(msg1));
            jSONObject2.put(NONCE, Base64Utils.encodeToString(bArr));
            jSONObject2.put(SID, this.mSid);
            jSONObject2.put(GUK_LABEL, DEFAULT_GUK_KEY_LABEL);
            jSONObject2.put(PSK_VERSION, string2);
            jSONObject2.put(NEGOTIATION_VERSION, this.mNegotiationVersion);
            HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject2.toString(), HttpUtil.organizeURL(this.mHostname, HANDSHAKE_PATH));
            if (!httpResponsePost.isSuccess()) {
                throw new IOException("CPace post error: " + httpResponsePost.getBody());
            }
            this.mCPace.readMsg2(Base64Utils.decodeFromString(httpResponsePost.getData()));
            this.mISK = this.mCPace.getISK();
        } catch (EncryptException | IOException | InterruptedException | ExecutionException | TimeoutException | JSONException e3) {
            LogUtil.e(TAG, "handshake error. " + e3.getMessage());
            throw e3;
        }
    }

    public void setADChecker(CPace.ADChecker aDChecker) {
        this.mCPace.setADChecker(aDChecker);
    }

    public void setAd(byte[] bArr) {
        this.mCPace.setAd(bArr);
    }

    public void setBiz(String str) {
        this.mBiz = str;
    }

    public void setCI(String str) {
        if (str != null) {
            this.mCPace.setCI(str.getBytes(StandardCharsets.UTF_8));
            this.mCI = str;
        }
    }

    public void setDevice(String str) {
        this.mDevice = str;
    }

    public void setHostname(String str) {
        this.mHostname = str;
    }

    public void setNegotiationVersion(long j2) {
        this.mNegotiationVersion = j2;
    }

    public void setOrderOrNot(boolean z10) {
        this.mCPace.setOrderOrNot(z10);
    }

    public void setScene(String str) {
        this.mScene = str;
    }

    public void setSid(byte[] bArr) {
        if (bArr != null) {
            this.mCPace.setSid(bArr);
            this.mSid = Base64Utils.encodeToString(bArr);
        }
    }
}
