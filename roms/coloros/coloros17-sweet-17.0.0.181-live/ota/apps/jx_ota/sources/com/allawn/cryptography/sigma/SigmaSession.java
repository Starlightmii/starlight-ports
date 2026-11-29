package com.allawn.cryptography.sigma;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SigmaSession {
    private static final String ACCESS_ID = "accessId";
    private static final String BIZ = "bizId";
    private static final String CERT_VERSION = "certVersion";
    private static final String DEVICE = "deviceId";
    private static final String HANDSHAKE_ONE_PATH = "/crypto/keysuit/negotiation/sigma/prepare";
    private static final String HANDSHAKE_TWO_PATH = "/crypto/keysuit/negotiation/sigma/confirm";
    private static final String IV = "iv";
    private static final String MSG2_CIPHER_INFO = "msg2CipherInfo";
    private static final String MSG3_CIPHER_INFO = "msg3CipherInfo";
    private static final String NA = "na";
    private static final String NB = "nb";
    private static final String NEED_BIZ_RANDOM_NUM = "needBizRandomNumber";
    private static final String NEED_MSG4 = "needMsg4";
    private static final String NEGOTIATION_VERSION = "negotiationVersion";
    private static final String OTHER_DATA_FROM_TERMINAL = "otherDataFromTerminal";
    private static final String SCENE = "scene";
    private static final String TAG = "SigmaSession";
    private static final String TMP_PUBLIC_KEY = "tmpPublicKey";
    private boolean isNeedBizRandomNumber = true;
    private boolean isNeedMsg4 = true;
    private String mAccessId;
    private String mBiz;
    private String mDevice;
    private String mHostname;
    private long mNegotiationVersion;
    private String mPeerPublicKeyVersion;
    private String mScene;
    private Sigma mSigma;

    private String packParam1(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BIZ, this.mBiz);
        jSONObject.put(CERT_VERSION, this.mPeerPublicKeyVersion);
        jSONObject.put(DEVICE, this.mDevice);
        jSONObject.put(SCENE, this.mScene);
        jSONObject.put(NEED_BIZ_RANDOM_NUM, this.isNeedBizRandomNumber);
        jSONObject.put(NEGOTIATION_VERSION, this.mNegotiationVersion);
        JSONObject jSONObject2 = new JSONObject(str);
        String string = jSONObject2.getString("ePublicKey");
        String strOptString = jSONObject2.optString(NA);
        String strOptString2 = jSONObject2.optString("otherData");
        jSONObject.put("tmpPublicKey", string);
        if (!strOptString.isEmpty()) {
            jSONObject.put(NA, strOptString);
        }
        if (!strOptString2.isEmpty()) {
            jSONObject.put(OTHER_DATA_FROM_TERMINAL, strOptString2);
        }
        return jSONObject.toString();
    }

    private String packParam2(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("cipherText");
        String string2 = jSONObject.getString("iv");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(BIZ, this.mBiz);
        jSONObject2.put(ACCESS_ID, this.mAccessId);
        jSONObject2.put(DEVICE, this.mDevice);
        jSONObject2.put(SCENE, this.mScene);
        jSONObject2.put(NEED_MSG4, this.isNeedMsg4);
        jSONObject2.put(MSG3_CIPHER_INFO, string);
        jSONObject2.put("iv", string2);
        jSONObject2.put(NEGOTIATION_VERSION, this.mNegotiationVersion);
        return jSONObject2.toString();
    }

    private String parseResponse1(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("iv");
        String string2 = jSONObject.getString(MSG2_CIPHER_INFO);
        String string3 = jSONObject.getString("tmpPublicKey");
        String strOptString = jSONObject.optString(NB);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ePublicKey", string3);
        jSONObject2.put("iv", string);
        jSONObject2.put("cipherText", string2);
        if (!strOptString.isEmpty()) {
            jSONObject2.put(NB, strOptString);
        }
        return jSONObject2.toString();
    }

    public byte[] handshake() throws EncryptException, JSONException, IOException {
        try {
            this.mSigma.clear();
            HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(packParam1(this.mSigma.getMsg1()), HttpUtil.organizeURL(this.mHostname, HANDSHAKE_ONE_PATH));
            if (!httpResponsePost.isSuccess()) {
                throw new IOException("Sigma prepare post error: " + httpResponsePost.getBody());
            }
            this.mSigma.readMsg2(parseResponse1(httpResponsePost.getData()));
            HttpUtil.HttpResponse httpResponsePost2 = HttpUtil.post(packParam2(this.mSigma.getMsg3()), HttpUtil.organizeURL(this.mHostname, HANDSHAKE_TWO_PATH));
            if (httpResponsePost2.isSuccess()) {
                this.mSigma.readMsg4(httpResponsePost2.getData());
                return this.mSigma.getISK();
            }
            throw new IOException("Sigma confirm post error: " + httpResponsePost2.getBody());
        } catch (EncryptException | IOException | JSONException e3) {
            LogUtil.e(TAG, "handshake error. " + e3.getMessage());
            throw e3;
        }
    }

    public void setBiz(String str) {
        this.mBiz = str;
    }

    public void setDevice(String str) {
        this.mDevice = str;
    }

    public void setHostname(String str) {
        this.mHostname = str;
    }

    public void setKeyIds(String str, String str2) {
        this.mPeerPublicKeyVersion = str;
        this.mAccessId = str2;
    }

    public void setNeedBizRandomNumber(boolean z10) {
        this.isNeedBizRandomNumber = z10;
    }

    public void setNeedMsg4(boolean z10) {
        this.isNeedMsg4 = z10;
    }

    public void setNegotiationVersion(long j2) {
        this.mNegotiationVersion = j2;
    }

    public void setParameters(SigmaParameters sigmaParameters) {
        this.mSigma = new Sigma(sigmaParameters);
    }

    public void setScene(String str) {
        this.mScene = str;
    }
}
