package org.apache.commons.codec.binary;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class Base64OutputStream extends BaseNCodecOutputStream {
    public Base64OutputStream(OutputStream outputStream) {
        this(outputStream, true);
    }

    public Base64OutputStream(OutputStream outputStream, boolean z10) {
        super(outputStream, new Base64(false), z10);
    }

    public Base64OutputStream(OutputStream outputStream, boolean z10, int i7, byte[] bArr) {
        super(outputStream, new Base64(i7, bArr), z10);
    }
}
