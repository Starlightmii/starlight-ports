package org.apache.commons.compress.compressors.deflate;

import okio.a;

/* JADX INFO: loaded from: classes.dex */
public class DeflateParameters {
    static final int MAX_LEVEL = 9;
    static final int MIN_LEVEL = 0;
    private boolean zlibHeader = true;
    private int compressionLevel = -1;

    public int getCompressionLevel() {
        return this.compressionLevel;
    }

    public void setCompressionLevel(int i7) {
        if (i7 < 0 || i7 > 9) {
            throw new IllegalArgumentException(a.f(i7, "Invalid Deflate compression level: "));
        }
        this.compressionLevel = i7;
    }

    public void setWithZlibHeader(boolean z10) {
        this.zlibHeader = z10;
    }

    public boolean withZlibHeader() {
        return this.zlibHeader;
    }
}
