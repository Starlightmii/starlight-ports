package org.apache.commons.compress.parallel;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public interface ScatterGatherBackingStore extends Closeable {
    void closeForWriting();

    InputStream getInputStream();

    void writeOut(byte[] bArr, int i7, int i10);
}
