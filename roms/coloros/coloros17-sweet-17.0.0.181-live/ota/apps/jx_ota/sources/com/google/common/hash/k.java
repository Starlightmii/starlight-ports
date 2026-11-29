package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
public interface k {
    j hashBytes(byte[] bArr);

    j hashObject(Object obj, Funnel funnel);

    l newHasher();
}
