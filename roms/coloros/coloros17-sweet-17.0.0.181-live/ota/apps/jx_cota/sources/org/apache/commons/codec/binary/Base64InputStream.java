package org.apache.commons.codec.binary;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class Base64InputStream extends BaseNCodecInputStream {
    public Base64InputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    public Base64InputStream(InputStream inputStream, boolean z10) {
        super(inputStream, new Base64(false), z10);
    }

    public Base64InputStream(InputStream inputStream, boolean z10, int i7, byte[] bArr) {
        super(inputStream, new Base64(i7, bArr), z10);
    }
}
