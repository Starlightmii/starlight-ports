package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class HmacUtil {
    @Deprecated
    public static byte[] hmacSha256(byte[] bArr, byte[] bArr2) throws EncryptException {
        return MACUtil.hmacSha256(bArr, bArr2);
    }

    @Deprecated
    public static byte[] hmacSha384(byte[] bArr, byte[] bArr2) throws EncryptException {
        return MACUtil.hmacSha384(bArr, bArr2);
    }

    @Deprecated
    public static byte[] hmacSha512(byte[] bArr, byte[] bArr2) throws EncryptException {
        return MACUtil.hmacSha512(bArr, bArr2);
    }
}
