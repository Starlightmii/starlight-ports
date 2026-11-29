package com.google.common.math;

import java.util.WeakHashMap;
import java.util.function.Supplier;
import java.util.zip.CRC32;
import okio.Segment;
import org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp;
import org.apache.commons.compress.archivers.zip.X7875_NewUnix;
import org.apache.commons.compress.archivers.zip.ZipEightByteInteger;
import org.apache.commons.compress.archivers.zip.q;
import org.apache.commons.compress.archivers.zip.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6649a;

    public /* synthetic */ i(int i9) {
        this.f6649a = i9;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f6649a) {
            case 0:
                p pVar = new p();
                pVar.f6652a = 0L;
                pVar.f6653b = 0.0d;
                pVar.c = 0.0d;
                pVar.d = Double.NaN;
                pVar.f6654e = Double.NaN;
                return pVar;
            case 1:
                return new byte[Segment.SIZE];
            case 2:
                return new char[Segment.SIZE];
            case 3:
                org.apache.commons.compress.archivers.zip.b bVar = new org.apache.commons.compress.archivers.zip.b();
                bVar.f12286b = "";
                bVar.d = new CRC32();
                return bVar;
            case 4:
                return new r();
            case 5:
                org.apache.commons.compress.archivers.zip.l lVar = new org.apache.commons.compress.archivers.zip.l();
                ZipEightByteInteger zipEightByteInteger = ZipEightByteInteger.ZERO;
                lVar.f12302a = zipEightByteInteger;
                lVar.f12303b = zipEightByteInteger;
                lVar.c = zipEightByteInteger;
                return lVar;
            case 6:
                return new org.apache.commons.compress.archivers.zip.m(org.apache.commons.compress.archivers.zip.m.c);
            case 7:
                return new org.apache.commons.compress.archivers.zip.n(org.apache.commons.compress.archivers.zip.n.c);
            case 8:
                return new org.apache.commons.compress.archivers.zip.o(org.apache.commons.compress.archivers.zip.o.c);
            case 9:
                return new org.apache.commons.compress.archivers.zip.p(org.apache.commons.compress.archivers.zip.p.d);
            case 10:
                return new q(q.c);
            case 11:
                return new org.apache.commons.compress.archivers.zip.g();
            case 12:
                return new X5455_ExtendedTimestamp();
            case 13:
                return new X7875_NewUnix();
            case 14:
                return new org.apache.commons.compress.archivers.zip.e();
            case 15:
                return new org.apache.commons.compress.archivers.zip.i();
            case 16:
                return new org.apache.commons.compress.archivers.zip.h();
            default:
                return new WeakHashMap();
        }
    }
}
