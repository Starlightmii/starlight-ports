package okio;

import java.lang.invoke.VarHandle;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
final class SegmentPool {
    public static Segment a;
    public static long b;

    public static void a(Segment segment) {
        if (segment.f != null || segment.g != null) {
            throw new IllegalArgumentException();
        }
        if (segment.d) {
            return;
        }
        synchronized (SegmentPool.class) {
            try {
                long j = b + 8192;
                if (j > 65536) {
                    return;
                }
                b = j;
                segment.f = a;
                segment.c = 0;
                segment.b = 0;
                a = segment;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Segment b() {
        synchronized (SegmentPool.class) {
            try {
                Segment segment = a;
                if (segment != null) {
                    a = segment.f;
                    segment.f = null;
                    b -= 8192;
                    return segment;
                }
                Segment segment2 = new Segment();
                segment2.a = new byte[CpioConstants.C_ISCHR];
                segment2.e = true;
                segment2.d = false;
                VarHandle.storeStoreFence();
                return segment2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
