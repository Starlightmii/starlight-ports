package org.apache.commons.compress.utils;

import java.io.InputStream;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public class CRC32VerifyingInputStream extends ChecksumVerifyingInputStream {
    @Deprecated
    public CRC32VerifyingInputStream(InputStream inputStream, long j, int i7) {
        this(inputStream, j, ((long) i7) & 4294967295L);
    }

    public CRC32VerifyingInputStream(InputStream inputStream, long j, long j3) {
        super(new CRC32(), inputStream, j, j3);
    }
}
