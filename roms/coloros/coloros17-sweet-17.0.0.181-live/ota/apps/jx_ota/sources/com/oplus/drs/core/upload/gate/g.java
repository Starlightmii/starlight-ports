package com.oplus.drs.core.upload.gate;

import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final boolean d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f7590g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7588e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EnvRecoveryDetector$State f7589f = EnvRecoveryDetector$State.IDLE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7591h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7592i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ScheduledFuture f7593j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile k9.a f7594k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile te.a f7595l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile l f7596m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7586a = Math.max(0L, 3000L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7587b = Math.min(Math.max(0L, 5000L), 2000L);
    public final long c = Math.max(0L, 5000L);

    public g(boolean z10) {
        this.d = z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f7590g = new AtomicReference(new e(false, false, false, jUptimeMillis, jUptimeMillis, jUptimeMillis));
    }

    public final boolean a(e eVar, boolean z10, long j2) {
        boolean z11 = eVar.f7580a && j2 - eVar.d >= (z10 ? this.f7587b : this.c);
        if (this.d) {
            return z11;
        }
        long j3 = this.f7586a;
        return z11 && (!z10 ? !(!eVar.f7581b || ((j2 - eVar.f7582e) > j3 ? 1 : ((j2 - eVar.f7582e) == j3 ? 0 : -1)) < 0) : !(!eVar.c || ((j2 - eVar.f7583f) > j3 ? 1 : ((j2 - eVar.f7583f) == j3 ? 0 : -1)) < 0));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public final long b(e eVar, boolean z10, long j2) {
        long jMax;
        long j3 = z10 ? this.f7587b : this.c;
        if (eVar.f7580a) {
            long j4 = j3 - (j2 - eVar.d);
            if (j4 > 0) {
                jMax = Math.max(0L, j4);
            } else {
                jMax = 0;
            }
        } else {
            jMax = 0;
        }
        if (this.d) {
            return jMax;
        }
        long j10 = this.f7586a;
        if (z10) {
            if (!eVar.c) {
                return jMax;
            }
            long j11 = j10 - (j2 - eVar.f7583f);
            return j11 > 0 ? Math.max(jMax, j11) : jMax;
        }
        if (!eVar.f7581b) {
            return jMax;
        }
        long j12 = j10 - (j2 - eVar.f7582e);
        return j12 > 0 ? Math.max(jMax, j12) : jMax;
    }

    public final void c(EnvRecoveryDetector$SignalType envRecoveryDetector$SignalType) {
        k9.a aVar = this.f7594k;
        te.a aVar2 = this.f7595l;
        l lVar = this.f7596m;
        if (aVar == null || aVar2 == null || lVar == null) {
            throw new IllegalStateException("EnvRecoveryDetector not configured. Call configure() first.");
        }
        if (envRecoveryDetector$SignalType == EnvRecoveryDetector$SignalType.RESTRICTION && this.d) {
            v8.d.e("EnvRecoveryDetector", "onSignal[RESTRICTION]: ignored in Standalone mode");
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this.f7588e) {
            try {
                e(envRecoveryDetector$SignalType, aVar, aVar2, jUptimeMillis);
                int i9 = d.f7578a[this.f7589f.ordinal()];
                if (i9 == 1) {
                    this.f7589f = EnvRecoveryDetector$State.WAITING_STABLE;
                    boolean z10 = this.d;
                    long jMin = this.f7587b;
                    if (!z10) {
                        jMin = Math.min(jMin, this.f7586a);
                    }
                    ScheduledFuture scheduledFuture = this.f7593j;
                    if (scheduledFuture != null && !scheduledFuture.isDone()) {
                        this.f7593j.cancel(false);
                    }
                    this.f7593j = null;
                    this.f7593j = ((ScheduledThreadPoolExecutor) r8.e.h()).schedule(new c(this, aVar, aVar2, lVar), Math.max(0L, jMin), TimeUnit.MILLISECONDS);
                    v8.d.e("EnvRecoveryDetector", "onSignal[" + envRecoveryDetector$SignalType + "]: IDLE -> WAITING_STABLE");
                } else if (i9 == 2) {
                    v8.d.e("EnvRecoveryDetector", "onSignal[" + envRecoveryDetector$SignalType + "]: WAITING_STABLE, snapshot updated");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(k9.a aVar, te.a aVar2, long j2) {
        AtomicReference atomicReference = this.f7590g;
        e eVar = (e) atomicReference.get();
        aVar.getClass();
        boolean zE = v8.i.e();
        aVar2.getClass();
        h hVarK = te.a.k(false);
        h hVarK2 = te.a.k(true);
        boolean z10 = eVar.f7580a;
        boolean z11 = hVarK.f7597a;
        boolean z12 = hVarK2.f7597a;
        boolean z13 = eVar.c;
        boolean z14 = eVar.f7581b;
        if (zE == z10 && z11 == z14 && z12 == z13) {
            return;
        }
        long j3 = zE != z10 ? j2 : eVar.d;
        if (z11 == z14 && z12 == z13) {
            j2 = eVar.f7582e;
        }
        long j4 = j2;
        atomicReference.set(new e(zE, z11, z12, j3, j4, j4));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0097  */
    public final void e(EnvRecoveryDetector$SignalType envRecoveryDetector$SignalType, k9.a aVar, te.a aVar2, long j2) {
        e eVar;
        AtomicReference atomicReference = this.f7590g;
        e eVar2 = (e) atomicReference.get();
        int i9 = d.f7579b[envRecoveryDetector$SignalType.ordinal()];
        if (i9 == 1) {
            aVar.getClass();
            boolean zE = v8.i.e();
            if (zE != eVar2.f7580a) {
                v8.d.e("EnvRecoveryDetector", "updateSnapshot: NET " + eVar2.f7580a + " -> " + zE);
                eVar = new e(zE, eVar2.f7581b, eVar2.c, j2, eVar2.f7582e, eVar2.f7583f);
            } else {
                eVar = null;
            }
        } else if (i9 != 2) {
            eVar = null;
        } else {
            aVar2.getClass();
            h hVarK = te.a.k(false);
            h hVarK2 = te.a.k(true);
            boolean z10 = eVar2.f7581b;
            boolean z11 = hVarK.f7597a;
            boolean z12 = hVarK2.f7597a;
            if (z11 == z10 && z12 == eVar2.c) {
                eVar = null;
            } else {
                v8.d.e("EnvRecoveryDetector", "updateSnapshot: RESTRICT normal=" + z11 + ", rt=" + z12);
                eVar = new e(eVar2.f7580a, z11, z12, eVar2.d, j2, j2);
            }
        }
        if (eVar != null) {
            atomicReference.set(eVar);
        }
    }
}
