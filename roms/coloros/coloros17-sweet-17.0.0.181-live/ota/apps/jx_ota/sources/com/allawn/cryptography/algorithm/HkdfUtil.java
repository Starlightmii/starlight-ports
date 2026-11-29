package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class HkdfUtil {
    @Deprecated
    public static byte[] hkdfWithSha1(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return KDFUtil.hkdfWithSha1(bArr, bArr2, bArr3, i9);
    }

    @Deprecated
    public static byte[] hkdfWithSha224(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return KDFUtil.hkdfWithSha224(bArr, bArr2, bArr3, i9);
    }

    @Deprecated
    public static byte[] hkdfWithSha256(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return KDFUtil.hkdfWithSha256(bArr, bArr2, bArr3, i9);
    }

    @Deprecated
    public static byte[] hkdfWithSha384(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return KDFUtil.hkdfWithSha384(bArr, bArr2, bArr3, i9);
    }

    @Deprecated
    public static byte[] hkdfWithSha512(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return KDFUtil.hkdfWithSha512(bArr, bArr2, bArr3, i9);
    }
}
