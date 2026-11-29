package org.apache.commons.compress.archivers.tar;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
final class TarArchiveSparseZeroInputStream extends InputStream {
    @Override // java.io.InputStream
    public int read() {
        return 0;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return j;
    }
}
