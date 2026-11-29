package com.allawn.cryptography.teesdk;

import android.text.TextUtils;
import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.allawn.cryptography.util.LogUtil;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MethodBuffer {
    private static final int BUFFER_SIZE = 10000;
    private static final String TAG = "MethodBuffer";
    private final CryptoEngCmdType mMethodType;
    private int mParamNum = 0;
    private byte[] mBuffer = null;

    public MethodBuffer(CryptoEngCmdType cryptoEngCmdType) {
        this.mMethodType = cryptoEngCmdType;
    }

    private MethodBuffer appendBytes(byte[] bArr) {
        if (Util.isArrayEmpty(bArr)) {
            LogUtil.w(TAG, "appendBytes bytes is empty");
        } else {
            byte[] bArr2 = this.mBuffer;
            if (bArr2 == null) {
                this.mBuffer = bArr;
            } else {
                this.mBuffer = concat(bArr2, bArr);
            }
            this.mParamNum++;
        }
        return this;
    }

    private static byte[] concat(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bArr2.length);
        System.arraycopy(bArr2, 0, bArrCopyOf, bArr.length, bArr2.length);
        return bArrCopyOf;
    }

    private static byte[] getParamBuffer(CeMemType ceMemType, byte[] bArr) {
        if (ceMemType != null) {
            try {
                if (!Util.isArrayEmpty(bArr)) {
                    byte[] bArrIntToByteArray = Util.intToByteArray(ceMemType.getCode());
                    byte[] bArrIntToByteArray2 = Util.intToByteArray(bArr.length);
                    if (!Util.isArrayEmpty(bArrIntToByteArray) && !Util.isArrayEmpty(bArr) && !Util.isArrayEmpty(bArrIntToByteArray2)) {
                        return concat(bArrIntToByteArray, bArrIntToByteArray2, bArr);
                    }
                    LogUtil.w(TAG, "getParamBuffer at least one array is empty");
                    return null;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                return null;
            }
        }
        StringBuilder sb2 = new StringBuilder("getParamBuffer methodParamType = ");
        sb2.append(ceMemType);
        sb2.append(", paramBuffer = ");
        sb2.append(bArr == null ? null : new String(bArr, StandardCharsets.UTF_8));
        LogUtil.w(TAG, sb2.toString());
        return null;
    }

    public MethodBuffer appendBooleanParam(CeMemType ceMemType, boolean z10) {
        appendBytes(getParamBuffer(ceMemType, Util.booleanToByteArray(z10)));
        return this;
    }

    public MethodBuffer appendBytesParam(CeMemType ceMemType, byte[] bArr) {
        appendBytes(getParamBuffer(ceMemType, bArr));
        return this;
    }

    public MethodBuffer appendIntParam(CeMemType ceMemType, int i9) {
        appendBytes(getParamBuffer(ceMemType, Util.intToByteArray(i9)));
        return this;
    }

    public MethodBuffer appendStringParam(CeMemType ceMemType, String str) {
        if (ceMemType != null && !TextUtils.isEmpty(str)) {
            appendBytes(getParamBuffer(ceMemType, Util.getUTF8Bytes(str)));
        }
        return this;
    }

    public byte[] buildBuffer() {
        CryptoEngCmdType cryptoEngCmdType = this.mMethodType;
        if (cryptoEngCmdType != null) {
            return concat(concat(Util.intToByteArray(cryptoEngCmdType.getCode()), Util.intToByteArray(10000)), Util.intToByteArray(this.mParamNum), this.mBuffer);
        }
        return null;
    }

    public int getParamNum() {
        return this.mParamNum;
    }

    private static byte[] concat(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return concat(concat(bArr, bArr2), bArr3);
    }
}
