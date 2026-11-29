package com.allawn.cryptography.util;

import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CipherInfo;
import com.allawn.cryptography.entity.TransportContainer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CipherUtil {
    private static final String AAD = "aad";
    private static final String AUTH_TAG = "auth_tag";
    private static final String CIPHER_INFO = "cipher_info";
    public static final String CIPHER_INFO_TAG = "cipherInfo";
    public static final String CIPHER_TAG = "cipher";
    private static final String INFO = "info";
    public static final String IV_TAG = "iv";
    private static final String OKM_LEN = "okm_len";
    private static final String SALT = "salt";
    private static final String T_PUB = "t_pub";

    private static CipherInfo cipherInfoFromJson(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(CIPHER_TAG);
        String string2 = jSONObject.getString("iv");
        String string3 = jSONObject.getString(AUTH_TAG);
        String strOptString = jSONObject.optString(AAD);
        return new CipherInfo(Base64Utils.decodeFromString(string2), Base64Utils.decodeFromString(string), Base64Utils.decodeFromString(string3), !strOptString.isEmpty() ? Base64Utils.decodeFromString(strOptString) : null);
    }

    public static CipherContainer unwrap(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return new CipherContainer(Base64Utils.decodeFromString(jSONObject.getString(CIPHER_TAG)), Base64Utils.decodeFromString(jSONObject.getString("iv")));
    }

    public static TransportContainer unwrapToTransportContainer(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(T_PUB);
        String string2 = jSONObject.getString("salt");
        String string3 = jSONObject.getString("info");
        return new TransportContainer(Base64Utils.decodeFromString(string), Base64Utils.decodeFromString(string2), Base64Utils.decodeFromString(string3), jSONObject.getInt(OKM_LEN), cipherInfoFromJson(jSONObject.getString(CIPHER_INFO)));
    }

    public static String wrap(CipherContainer cipherContainer) throws JSONException {
        return wrap(cipherContainer.getCipher(), cipherContainer.getIv());
    }

    public static String wrap(byte[] bArr, byte[] bArr2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CIPHER_TAG, Base64Utils.encodeToString(bArr));
        jSONObject.put("iv", Base64Utils.encodeToString(bArr2));
        return jSONObject.toString();
    }

    public static String wrap(TransportContainer transportContainer) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(T_PUB, Base64Utils.encodeToString(transportContainer.getTmpPublicKey()));
        jSONObject.put("salt", Base64Utils.encodeToString(transportContainer.getSalt()));
        jSONObject.put("info", Base64Utils.encodeToString(transportContainer.getInfo()));
        jSONObject.put(OKM_LEN, transportContainer.getKeyLen());
        CipherInfo cipherInfo = transportContainer.getCipherInfo();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(CIPHER_TAG, Base64Utils.encodeToString(cipherInfo.getCipherText()));
        jSONObject2.put("iv", Base64Utils.encodeToString(cipherInfo.getIv()));
        jSONObject2.put(AUTH_TAG, Base64Utils.encodeToString(cipherInfo.getAuthTag()));
        if (cipherInfo.getAad() != null) {
            jSONObject2.put(AAD, Base64Utils.encodeToString(cipherInfo.getAad()));
        }
        jSONObject.put(CIPHER_INFO, jSONObject2.toString());
        return jSONObject.toString();
    }
}
