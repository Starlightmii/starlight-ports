package org.apache.commons.compress.utils;

import java.io.InputStream;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CRC32VerifyingInputStream extends ChecksumVerifyingInputStream {
    @Deprecated
    public CRC32VerifyingInputStream(InputStream inputStream, long j, int i) {
        this(inputStream, j, ((long) i) & 4294967295L);
    }

    public CRC32VerifyingInputStream(InputStream inputStream, long j, long j2) {
        super(new CRC32(), inputStream, j, j2);
    }
}
