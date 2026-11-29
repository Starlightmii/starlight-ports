package sb;

import com.oplus.drs.rom.sdk.comm.log.c;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static boolean a(List events) {
        j.g(events, "events");
        if (events.isEmpty()) {
            return true;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean z10 = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            c.e("DRS_OBUS_StandaloneEventConsumerBootstrap", "receive data from child process.", new Object[0]);
            k9.a aVarK = k9.a.k();
            com.oplus.drs.core.rt.c cVar = new com.oplus.drs.core.rt.c(atomicBoolean, 16, countDownLatch, false);
            aVarK.getClass();
            k9.a.p(events, cVar);
            try {
                if (countDownLatch.await(8000L, TimeUnit.MILLISECONDS)) {
                    z10 = atomicBoolean.get();
                } else {
                    c.c("DRS_OBUS_StandaloneEventConsumerBootstrap", "consume TIMEOUT (%sms), keep pending in SDK DB", null, 8000L);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            return z10;
        } catch (Throwable th) {
            c.c("DRS_OBUS_StandaloneEventConsumerBootstrap", "SdkDirectTrackProcessor.processEvents threw", th, new Object[0]);
            return false;
        }
    }
}
