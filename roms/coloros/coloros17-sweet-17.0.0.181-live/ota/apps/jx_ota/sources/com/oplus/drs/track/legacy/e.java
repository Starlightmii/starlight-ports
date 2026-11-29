package com.oplus.drs.track.legacy;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import v8.i;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f7860b;

    public e(g gVar, long j2) {
        this.f7860b = gVar;
        this.f7859a = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar;
        try {
            try {
                this.f7860b.c.e(this.f7859a);
            } catch (Throwable th) {
                try {
                    com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "drainOnce: unexpected error", th, new Object[0]);
                    gVar = this.f7860b;
                } finally {
                    this.f7860b.f7870k.set(false);
                }
            }
        } catch (Throwable th2) {
            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainManager", "cleanupExpiredAll error", th2, new Object[0]);
        }
        g gVar2 = this.f7860b;
        if (!gVar2.b(((sc.c) gVar2.c.f10402a).u(100, "event_real_time"), LegacyDrainManager$TableType.REALTIME, this.f7859a, false)) {
            this.f7860b.f7870k.set(false);
            return;
        }
        g gVar3 = this.f7860b;
        if (!gVar3.b(((sc.c) gVar3.c.f10402a).u(100, "event_all_net"), LegacyDrainManager$TableType.TIMING_ALL_NET, this.f7859a, false)) {
            this.f7860b.f7870k.set(false);
            return;
        }
        g gVar4 = this.f7860b;
        long j2 = this.f7859a;
        gVar4.getClass();
        if (!(!i.f() ? true : gVar4.b(((sc.c) gVar4.c.f10402a).u(100, "event_wifi"), LegacyDrainManager$TableType.TIMING_WIFI, j2, true))) {
            this.f7860b.f7870k.set(false);
            return;
        }
        g gVar5 = this.f7860b;
        if (!gVar5.b(((sc.c) gVar5.c.f10402a).u(100, "event_hash_all_net"), LegacyDrainManager$TableType.HASH_ALL_NET_AS_NR, this.f7859a, false)) {
            this.f7860b.f7870k.set(false);
            return;
        }
        g gVar6 = this.f7860b;
        long j3 = this.f7859a;
        gVar6.getClass();
        if (i.f()) {
            gVar6.b(((sc.c) gVar6.c.f10402a).u(100, "event_hash_wifi"), LegacyDrainManager$TableType.HASH_WIFI_AS_NR, j3, true);
        }
        j8.c cVar = this.f7860b.c;
        if (cVar != null && !cVar.m()) {
            g gVar7 = this.f7860b;
            if (!gVar7.f7867h) {
                gVar7.f7867h = true;
                try {
                    ScheduledFuture scheduledFuture = gVar7.f7868i;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                } catch (Throwable unused) {
                }
                com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainManager", "stopSelf: finished legacy drain, reason=%s, appId=%s", "all_tables_empty", gVar7.f7862a);
            }
        }
        gVar = this.f7860b;
        AtomicBoolean atomicBoolean = gVar.f7870k;
    }
}
