package com.google.android.gms.internal.amapi;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
class zzaub {
    public static final int zza(String str, byte[] bArr, int i9, int i10) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (length - i9 > i10) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i9, length);
        return i9 + length;
    }
}
