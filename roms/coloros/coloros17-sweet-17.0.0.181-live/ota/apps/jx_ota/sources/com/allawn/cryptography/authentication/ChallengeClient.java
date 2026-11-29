package com.allawn.cryptography.authentication;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.groupkey.entity.GukConfig;
import com.allawn.cryptography.keymanager.entity.CustomSimpleAuthCallback;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ChallengeClient {
    private static final String API_KEY = "apiKey";
    private static final String AUTH_MESSAGE = "authMsg";
    private static final String AUTH_TYPE = "authType";
    private static final String BIZ = "bizId";
    private static final String CHALLENGE_PATH = "/crypto/keysuit/auth/challenge";
    private static final String COUNTER = "counter";
    private static final String DEVICE_ID = "deviceId";
    private static final int INVALID_COUNTER = 3004608;
    private static final String TAG = "ChallengeClient";
    private final String mBiz;
    private CustomSimpleAuthCallback mCustomSimpleAuthCallback;
    private final String mDeviceId;
    private final String mHostname;

    public ChallengeClient(String str, String str2, String str3) {
        this.mBiz = str;
        this.mDeviceId = str2;
        this.mHostname = str3;
    }

    private long getTimestamp() {
        long serviceTime = DateUtil.getServiceTime(this.mHostname);
        if (serviceTime != -1) {
            return serviceTime;
        }
        DateUtil.updateOpenServiceTime(this.mHostname);
        long serviceTime2 = DateUtil.getServiceTime(this.mHostname);
        return serviceTime2 == -1 ? DateUtil.now() : serviceTime2;
    }

    private long retrieveTimestamp() {
        long serviceTime = DateUtil.updateOpenServiceTime(this.mHostname) ? DateUtil.getServiceTime(this.mHostname) : -1L;
        return serviceTime == -1 ? DateUtil.now() : serviceTime;
    }

    private int sign(JSONObject jSONObject, String str) throws EncryptException, JSONException, SignatureException {
        String strSimpleSign;
        int authType;
        try {
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            GukConfig gukConfig = new GukConfig();
            gukConfig.setInfo(this.mBiz.getBytes(StandardCharsets.UTF_8));
            gukConfig.setSalt(bArr);
            strSimpleSign = AuthenticationSignatureMethod.pskSign(str, gukConfig);
            authType = 2;
        } catch (InterruptedException | ExecutionException | TimeoutException e3) {
            LogUtil.d(TAG, "sign attempt to sign with the group key, but failed. " + e3);
            strSimpleSign = null;
            authType = 0;
        }
        if (strSimpleSign == null) {
            try {
                CustomSimpleAuthCallback customSimpleAuthCallback = this.mCustomSimpleAuthCallback;
                if (customSimpleAuthCallback != null) {
                    strSimpleSign = customSimpleAuthCallback.sign(str);
                    authType = this.mCustomSimpleAuthCallback.getAuthType();
                } else {
                    strSimpleSign = AuthenticationSignatureMethod.simpleSign(str, this.mBiz);
                    authType = 3;
                }
            } catch (EncryptException e10) {
                LogUtil.e(TAG, "sign sign error using simple scheme. " + e10);
            }
        }
        if (strSimpleSign == null) {
            throw new SignatureException("Sign error, local key info sign failed");
        }
        jSONObject.put(AUTH_TYPE, authType);
        jSONObject.put(AUTH_MESSAGE, strSimpleSign);
        return authType;
    }

    public String getChallenge(String str) throws EncryptException {
        try {
            String str2 = this.mBiz;
            if (str2 == null || str2.isEmpty()) {
                throw new InvalidArgumentException("the biz name must be non-null");
            }
            String str3 = this.mDeviceId;
            if (str3 == null || str3.isEmpty()) {
                throw new IllegalArgumentException("the device must be non-null");
            }
            String str4 = this.mHostname;
            if (str4 == null || str4.isEmpty()) {
                throw new InvalidArgumentException("the hostname must be non-null");
            }
            if (str == null) {
                throw new InvalidArgumentException("the api name must be non-null");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BIZ, this.mBiz);
            jSONObject.put(API_KEY, str);
            jSONObject.put(DEVICE_ID, this.mDeviceId);
            long timestamp = getTimestamp();
            jSONObject.put(COUNTER, timestamp);
            int iSign = sign(jSONObject, PackUtil.concatWithoutSeparator(this.mBiz, str, this.mDeviceId, String.valueOf(timestamp)));
            String strOrganizeURL = HttpUtil.organizeURL(this.mHostname, CHALLENGE_PATH);
            LogUtil.d(TAG, "getChallenge start to getChallenge online, auth type is " + iSign);
            HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), strOrganizeURL);
            if (!httpResponsePost.isSuccess() && httpResponsePost.getCode() == INVALID_COUNTER) {
                long jRetrieveTimestamp = retrieveTimestamp();
                jSONObject.put(COUNTER, jRetrieveTimestamp);
                String strConcatWithoutSeparator = PackUtil.concatWithoutSeparator(this.mBiz, str, this.mDeviceId, String.valueOf(jRetrieveTimestamp));
                jSONObject.remove(AUTH_TYPE);
                jSONObject.remove(AUTH_MESSAGE);
                LogUtil.d(TAG, "getChallenge recall getChallenge online, auth type is " + sign(jSONObject, strConcatWithoutSeparator));
                httpResponsePost = HttpUtil.post(jSONObject.toString(), strOrganizeURL);
            }
            if (httpResponsePost.isSuccess()) {
                return httpResponsePost.getData();
            }
            throw new IOException("getChallenge post error: " + httpResponsePost.getBody());
        } catch (InvalidArgumentException | IOException | SignatureException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public void setCustomSimpleAuthCallback(CustomSimpleAuthCallback customSimpleAuthCallback) {
        this.mCustomSimpleAuthCallback = customSimpleAuthCallback;
    }
}
