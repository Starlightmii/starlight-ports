package org.apache.commons.compress.parallel;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface ScatterGatherBackingStore extends Closeable {
    void closeForWriting();

    InputStream getInputStream();

    void writeOut(byte[] bArr, int i, int i2);
}
