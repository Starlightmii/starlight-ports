package com.allawn.cryptography.filecipher;

import com.allawn.cryptography.util.PackUtil;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherUtil {
    public static void ivAdd(byte[] bArr, long j2) {
        byte[] unsignedByteArray = PackUtil.toUnsignedByteArray(new BigInteger(1, bArr).add(BigInteger.valueOf(j2)));
        Arrays.fill(bArr, (byte) 0);
        int length = unsignedByteArray.length - bArr.length;
        System.arraycopy(unsignedByteArray, Math.max(length, 0), bArr, Math.max(-length, 0), length > 0 ? bArr.length : unsignedByteArray.length);
    }
}
