package org.apache.commons.io.input;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CircularInputStream extends InputStream {
    private long byteCount;
    private int position = -1;
    private final byte[] repeatedContent;
    private final long targetByteCount;

    public CircularInputStream(byte[] bArr, long j) {
        this.repeatedContent = validate(bArr);
        if (bArr.length == 0) {
            throw new IllegalArgumentException("repeatContent is empty.");
        }
        this.targetByteCount = j;
    }

    private static byte[] validate(byte[] bArr) {
        Objects.requireNonNull(bArr, "repeatContent");
        for (byte b10 : bArr) {
            if (b10 == -1) {
                throw new IllegalArgumentException("repeatContent contains the end-of-stream marker -1");
            }
        }
        return bArr;
    }

    @Override // java.io.InputStream
    public int read() {
        long j = this.targetByteCount;
        if (j >= 0) {
            long j3 = this.byteCount;
            if (j3 == j) {
                return -1;
            }
            this.byteCount = j3 + 1;
        }
        int i7 = this.position + 1;
        byte[] bArr = this.repeatedContent;
        int length = i7 % bArr.length;
        this.position = length;
        return bArr[length] & 255;
    }
}
