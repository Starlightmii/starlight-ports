package org.apache.commons.compress.utils;

import defpackage.k4;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class BoundedInputStream extends k4 {
    public BoundedInputStream(InputStream inputStream, long j) {
        super(inputStream, j);
        setPropagateClose(false);
    }

    public long getBytesRemaining() {
        return getMaxLength() - getCount();
    }
}
