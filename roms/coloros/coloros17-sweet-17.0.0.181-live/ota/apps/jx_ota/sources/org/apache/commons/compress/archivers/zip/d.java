package org.apache.commons.compress.archivers.zip;

import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f12289a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f12289a = concurrentHashMap;
        concurrentHashMap.put(b.f12284e, new com.google.common.math.i(3));
        concurrentHashMap.put(X5455_ExtendedTimestamp.HEADER_ID, new com.google.common.math.i(12));
        concurrentHashMap.put(X7875_NewUnix.HEADER_ID, new com.google.common.math.i(13));
        concurrentHashMap.put(e.f12290a, new com.google.common.math.i(14));
        concurrentHashMap.put(i.f12295a, new com.google.common.math.i(15));
        concurrentHashMap.put(h.f12294a, new com.google.common.math.i(16));
        concurrentHashMap.put(r.f12304a, new com.google.common.math.i(4));
        concurrentHashMap.put(l.d, new com.google.common.math.i(5));
        concurrentHashMap.put(m.c, new com.google.common.math.i(6));
        concurrentHashMap.put(n.c, new com.google.common.math.i(7));
        concurrentHashMap.put(o.c, new com.google.common.math.i(8));
        concurrentHashMap.put(p.d, new com.google.common.math.i(9));
        concurrentHashMap.put(q.c, new com.google.common.math.i(10));
        concurrentHashMap.put(g.f12293a, new com.google.common.math.i(11));
    }

    public static void a(u uVar, byte[] bArr, int i9, int i10, boolean z10) throws ZipException {
        try {
            if (z10) {
                uVar.parseFromLocalFileData(bArr, i9, i10);
            } else {
                uVar.parseFromCentralDirectoryData(bArr, i9, i10);
            }
        } catch (ArrayIndexOutOfBoundsException e3) {
            String str = "Failed to parse corrupt ZIP extra field of type " + Integer.toHexString(uVar.getHeaderId().getValue());
            int i11 = w.f12305a;
            throw ((ZipException) new ZipException(str).initCause(e3));
        }
    }
}
