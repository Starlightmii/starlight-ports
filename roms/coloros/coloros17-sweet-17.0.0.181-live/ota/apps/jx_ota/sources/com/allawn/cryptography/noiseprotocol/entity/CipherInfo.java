package com.allawn.cryptography.noiseprotocol.entity;

import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.cbor.CborByteString;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborHelper;
import com.allawn.cryptography.util.cbor.CborMap;
import com.allawn.cryptography.util.cbor.CborUnsignedInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CipherInfo implements NoiseMessage {
    private static final String CIPHER_TEXT = "cipher";
    private static final String IV = "iv";
    private static final String NONCE = "nonce";
    private static final String TIME = "time";
    private int mNonce = -1;
    private byte[] mIv = null;
    private long mTime = -1;
    private byte[] mCipherText = null;

    public static CipherInfo createFromCborByteArray(byte[] bArr) throws CborException {
        CipherInfo cipherInfo = new CipherInfo();
        CborMap cborMapCreateCborMapFromCborByteArray = CborHelper.createCborMapFromCborByteArray(bArr);
        if (cborMapCreateCborMapFromCborByteArray.containsKey(NONCE)) {
            cipherInfo.setNonce(((Integer) ((CborUnsignedInteger) cborMapCreateCborMapFromCborByteArray.get(NONCE)).toJavaObject()).intValue());
        }
        if (cborMapCreateCborMapFromCborByteArray.containsKey("iv")) {
            cipherInfo.setIv(((CborByteString) cborMapCreateCborMapFromCborByteArray.get("iv")).toJavaObject());
        }
        if (cborMapCreateCborMapFromCborByteArray.containsKey(TIME)) {
            cipherInfo.setTime(((Long) ((CborUnsignedInteger) cborMapCreateCborMapFromCborByteArray.get(TIME)).toJavaObject()).longValue());
        }
        if (cborMapCreateCborMapFromCborByteArray.containsKey("cipher")) {
            cipherInfo.setCipherText(((CborByteString) cborMapCreateCborMapFromCborByteArray.get("cipher")).toJavaObject());
        }
        return cipherInfo;
    }

    public static CipherInfo createFromJsonString(String str) throws JSONException {
        CipherInfo cipherInfo = new CipherInfo();
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt(NONCE, -1);
        String strOptString = jSONObject.optString("iv");
        long jOptLong = jSONObject.optLong(TIME, -1L);
        String strOptString2 = jSONObject.optString("cipher");
        if (iOptInt != -1) {
            cipherInfo.setNonce(iOptInt);
        }
        if (!strOptString.isEmpty()) {
            cipherInfo.setIv(Base64Utils.decodeFromString(strOptString));
        }
        if (jOptLong != -1) {
            cipherInfo.setTime(jOptLong);
        }
        if (!strOptString2.isEmpty()) {
            cipherInfo.setCipherText(Base64Utils.decodeFromString(strOptString2));
        }
        return cipherInfo;
    }

    public byte[] getCipherText() {
        return this.mCipherText;
    }

    public byte[] getIv() {
        return this.mIv;
    }

    public int getNonce() {
        return this.mNonce;
    }

    public long getTime() {
        return this.mTime;
    }

    public void setCipherText(byte[] bArr) {
        this.mCipherText = bArr;
    }

    public void setIv(byte[] bArr) {
        this.mIv = bArr;
    }

    public void setNonce(int i9) {
        this.mNonce = i9;
    }

    public void setTime(long j2) {
        this.mTime = j2;
    }

    @Override // com.allawn.cryptography.noiseprotocol.entity.NoiseMessage
    public byte[] toCborByteArray() throws CborException {
        CborMap cborMap = new CborMap();
        int i9 = this.mNonce;
        if (i9 != -1) {
            cborMap.put(NONCE, new CborUnsignedInteger(i9));
        }
        byte[] bArr = this.mIv;
        if (bArr != null) {
            cborMap.put("iv", new CborByteString(bArr));
        }
        long j2 = this.mTime;
        if (j2 != -1) {
            cborMap.put(TIME, new CborUnsignedInteger(j2));
        }
        byte[] bArr2 = this.mCipherText;
        if (bArr2 != null) {
            cborMap.put("cipher", new CborByteString(bArr2));
        }
        return cborMap.toCborByteArray();
    }

    @Override // com.allawn.cryptography.noiseprotocol.entity.NoiseMessage
    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i9 = this.mNonce;
        if (i9 != -1) {
            jSONObject.put(NONCE, i9);
        }
        byte[] bArr = this.mIv;
        if (bArr != null) {
            jSONObject.put("iv", Base64Utils.encodeToString(bArr));
        }
        long j2 = this.mTime;
        if (j2 != -1) {
            jSONObject.put(TIME, j2);
        }
        byte[] bArr2 = this.mCipherText;
        if (bArr2 != null) {
            jSONObject.put("cipher", Base64Utils.encodeToString(bArr2));
        }
        return jSONObject.toString();
    }
}
