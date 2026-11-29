package com.oplus.drs.core.upload.gate;

import android.os.SystemClock;
import java.util.EnumSet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k9.a f7576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ te.a f7577b;
    public final /* synthetic */ l c;
    public final /* synthetic */ g d;

    public c(g gVar, k9.a aVar, te.a aVar2, l lVar) {
        this.d = gVar;
        this.f7576a = aVar;
        this.f7577b = aVar2;
        this.c = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar;
        long jMax;
        g gVar = this.d;
        k9.a aVar = this.f7576a;
        te.a aVar2 = this.f7577b;
        l lVar = this.c;
        gVar.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (gVar.f7588e) {
            try {
                gVar.d(aVar, aVar2, jUptimeMillis);
                e eVar = (e) gVar.f7590g.get();
                boolean zA = gVar.a(eVar, false, jUptimeMillis);
                boolean zA2 = gVar.a(eVar, true, jUptimeMillis);
                long jB = gVar.b(eVar, false, jUptimeMillis);
                long jB2 = gVar.b(eVar, true, jUptimeMillis);
                EnumSet enumSetNoneOf = EnumSet.noneOf(EnvRecoveryDetector$GateCheckProfile.class);
                boolean z10 = zA && !gVar.f7591h;
                boolean z11 = zA2 && !gVar.f7592i;
                v8.d.e("EnvRecoveryDetector", "evaluate: normalStable=" + zA + ", rtStable=" + zA2 + ", lastNormal=" + gVar.f7591h + ", lastRt=" + gVar.f7592i);
                gVar.f7591h = zA;
                gVar.f7592i = zA2;
                if (z10 && jB <= 0) {
                    enumSetNoneOf.add(EnvRecoveryDetector$GateCheckProfile.FULL_CHECK);
                }
                if (z11 && jB2 <= 0) {
                    enumSetNoneOf.add(EnvRecoveryDetector$GateCheckProfile.SKIP_BATTERY);
                }
                if (enumSetNoneOf.isEmpty()) {
                    fVar = null;
                } else {
                    v8.d.j("EnvRecoveryDetector", "evaluate: FIRE channels=" + enumSetNoneOf);
                    fVar = new f(enumSetNoneOf);
                }
                if (jB <= 0) {
                    jMax = Math.max(0L, jB2);
                } else {
                    jMax = jB2 <= 0 ? Math.max(0L, jB) : Math.min(jB, jB2);
                }
                if (jMax > 0) {
                    gVar.f7589f = EnvRecoveryDetector$State.WAITING_STABLE;
                    ScheduledFuture scheduledFuture = gVar.f7593j;
                    if (scheduledFuture != null && !scheduledFuture.isDone()) {
                        gVar.f7593j.cancel(false);
                    }
                    gVar.f7593j = null;
                    gVar.f7593j = ((ScheduledThreadPoolExecutor) r8.e.h()).schedule(new c(gVar, aVar, aVar2, lVar), Math.max(0L, jMax), TimeUnit.MILLISECONDS);
                    v8.d.e("EnvRecoveryDetector", "evaluate: reschedule after " + jMax + "ms, rtWaitMs=" + jB2 + ", normalWaitMs=" + jB);
                } else {
                    gVar.f7589f = EnvRecoveryDetector$State.IDLE;
                    v8.d.e("EnvRecoveryDetector", "evaluate: no pending wait, back to IDLE");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (fVar != null) {
            try {
                lVar.accept(fVar);
            } catch (Throwable th2) {
                v8.d.k("EnvRecoveryDetector", "callback error: " + th2);
            }
        }
    }
}
