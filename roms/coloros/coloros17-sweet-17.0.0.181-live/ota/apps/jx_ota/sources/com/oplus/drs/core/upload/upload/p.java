package com.oplus.drs.core.upload.upload;

import android.content.Context;
import androidx.appcompat.widget.c0;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.oplus.drs.core.upload.gate.n f7666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.drs.core.rt.c f7667b;
    public final ma.c c = new ma.c();
    public final ma.b d = new ma.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ma.a f7668e = new ma.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f7669f = i.f7649b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumMap f7670g = new EnumMap(ChannelType.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f7671h;

    public p(Context context, cb.a aVar, com.oplus.drs.core.upload.gate.n nVar) {
        this.f7666a = nVar;
        this.f7667b = new com.oplus.drs.core.rt.c(context);
        for (ChannelType channelType : ChannelType.values()) {
            this.f7670g.put(channelType, new o(channelType));
        }
        t tVarX = w.x(q8.a.f12648b);
        ea.b bVar = x8.b.f13588h;
        nd.b bVar2 = new nd.b(context);
        c0 c0Var = new c0();
        c0Var.f718e = new ThreadLocal();
        c0Var.f719f = new AtomicInteger(0);
        c0Var.f716a = tVarX;
        c0Var.f717b = bVar2;
        c0Var.c = nVar;
        c0Var.d = bVar;
        if (com.oplus.drs.core.upload.g.f7561f == null) {
            synchronized (com.oplus.drs.core.upload.g.class) {
                try {
                    if (com.oplus.drs.core.upload.g.f7561f == null) {
                        com.oplus.drs.core.upload.g.f7561f = new com.oplus.drs.core.upload.g(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f7671h = new h(aVar, c0Var, com.oplus.drs.core.upload.g.f7561f, nVar, this.f7667b, bVar2, this);
    }

    public final void a(d dVar) {
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario;
        o oVarE = e(dVar.f7627a);
        try {
            boolean z10 = dVar.c;
            EnumMap enumMap = oVarE.c;
            if (z10 && (failureScenarioClassifier$FailureScenario = dVar.d) != null) {
                Integer num = (Integer) enumMap.get(failureScenarioClassifier$FailureScenario);
                enumMap.put(failureScenarioClassifier$FailureScenario, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
            }
            LinkedHashSet<FailureScenarioClassifier$FailureScenario> linkedHashSet = dVar.f7631g;
            if (linkedHashSet != null) {
                for (FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 : linkedHashSet) {
                    if (failureScenarioClassifier$FailureScenario2 != null) {
                        if (failureScenarioClassifier$FailureScenario2 == FailureScenarioClassifier$FailureScenario.APP_RATE_LIMITED || failureScenarioClassifier$FailureScenario2 == FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF) {
                            Integer num2 = (Integer) enumMap.get(failureScenarioClassifier$FailureScenario2);
                            enumMap.put(failureScenarioClassifier$FailureScenario2, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            v8.d.k("UploadSchedulingCoordinator", "advanceScenarioCounts failed: " + th.getMessage());
        }
    }

    public final void b(k kVar, d dVar, a aVar) {
        ChannelType channelTypeB = kVar.b();
        if (!dVar.c) {
            o oVarE = e(dVar.f7627a);
            oVarE.d = 0L;
            oVarE.a();
            oVarE.f7664f = false;
            v8.d.j("UploadSchedulingCoordinator", dVar.f7627a + " transitionState: retryCount=" + oVarE.f7662b.get() + ", hasSuccess=" + dVar.f7628b);
        }
        int i9 = n.f7660b[aVar.f7616a.ordinal()];
        if (i9 == 1) {
            v8.d.j("UploadSchedulingCoordinator", channelTypeB + " applyDecision: immediate follow-up");
            h(channelTypeB, ChannelTaskTriggerReason.FOLLOW_UP);
            return;
        }
        if (i9 == 2) {
            a(dVar);
            v8.d.j("UploadSchedulingCoordinator", channelTypeB + " applyDecision: immediate retry, retryCount=" + e(channelTypeB).f7662b.incrementAndGet());
            h hVar = this.f7671h;
            hVar.getClass();
            hVar.j(new e(kVar.b(), ChannelTaskTriggerReason.SCHEDULED_RETRY, System.currentTimeMillis(), false, true), kVar, ChannelTaskRunner$TaskSubmitMode.NEW_TASK);
            return;
        }
        if (i9 == 3) {
            a(dVar);
            long j2 = aVar.f7617b;
            o oVarE2 = e(channelTypeB);
            int iIncrementAndGet = oVarE2.f7662b.incrementAndGet();
            oVarE2.d = Math.max(0L, j2) + System.currentTimeMillis();
            oVarE2.f7664f = false;
            synchronized (oVarE2.f7665g) {
                oVarE2.a();
                oVarE2.f7663e = ((ScheduledThreadPoolExecutor) r8.e.h()).schedule(new m(this, channelTypeB, j2), j2, TimeUnit.MILLISECONDS);
            }
            v8.d.j("UploadSchedulingCoordinator", channelTypeB + " scheduleDelay: retryCount=" + iIncrementAndGet + ", delayMs=" + j2);
            return;
        }
        if (i9 == 4) {
            o oVarE3 = e(channelTypeB);
            oVarE3.d = 0L;
            oVarE3.a();
            oVarE3.f7664f = true;
            v8.d.j("UploadSchedulingCoordinator", channelTypeB + " awaitRecovery");
            return;
        }
        if (i9 != 5) {
            return;
        }
        o oVarE4 = e(channelTypeB);
        oVarE4.d = 0L;
        oVarE4.a();
        oVarE4.f7664f = false;
        v8.d.j("UploadSchedulingCoordinator", channelTypeB + " stopRetry: retryCount=" + oVarE4.f7662b.get());
    }

    public final void c(ChannelType channelType) {
        o oVarE = e(channelType);
        oVarE.d = 0L;
        oVarE.a();
        oVarE.f7662b.set(0);
        oVarE.c.clear();
        oVarE.f7664f = false;
    }

    public final k d(ChannelType channelType) {
        int i9 = n.f7659a[channelType.ordinal()];
        if (i9 != 1) {
            return i9 != 2 ? this.f7668e : this.d;
        }
        return this.c;
    }

    public final o e(ChannelType channelType) {
        o oVar = (o) this.f7670g.get(channelType);
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("Unknown channel type: " + channelType);
    }

    public final void f(k kVar, d dVar) {
        try {
            a aVarG = g(dVar);
            ChannelType channelType = dVar.f7627a;
            LinkedHashSet linkedHashSet = dVar.f7631g;
            int size = linkedHashSet != null ? linkedHashSet.size() : 0;
            LinkedHashSet linkedHashSet2 = dVar.f7629e;
            v8.d.j("UploadSchedulingCoordinator", channelType + " onTaskFinished: stopReason=" + dVar.f7633i + ", envFailure=" + dVar.d + ", successApps=" + (linkedHashSet2 != null ? linkedHashSet2.size() : 0) + ", appErrors=" + size + ", retryBudget=" + e(channelType).f7662b.get() + ", scenarioCounts=" + e(channelType).c + ", decision=" + aVarG);
            b(kVar, dVar, aVarG);
        } catch (Throwable th) {
            v8.d.k("UploadSchedulingCoordinator", "onTaskFinished failed: " + th.getMessage());
        }
    }

    public final a g(d dVar) {
        boolean z10 = dVar.c;
        i iVar = this.f7669f;
        ChannelType channelType = dVar.f7627a;
        if (z10) {
            FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = dVar.d;
            Objects.requireNonNull(failureScenarioClassifier$FailureScenario, "firstFailureScenario");
            if (failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.NO_NETWORK || failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.PRECHECK_GATE_BLOCKED) {
                return new a(ChannelNextRunDecision$Action.WAIT_FOR_RECOVERY, 0L);
            }
            int i9 = e(channelType).f7662b.get();
            int length = iVar.b(channelType, failureScenarioClassifier$FailureScenario).length;
            if (i9 >= 3 || i9 >= length) {
                return new a(ChannelNextRunDecision$Action.STOP_RETRY, 0L);
            }
            Integer num = (Integer) e(channelType).c.get(failureScenarioClassifier$FailureScenario);
            long jA = this.f7669f.a(dVar.f7627a, failureScenarioClassifier$FailureScenario, num != null ? num.intValue() : 0, 0L);
            if (jA == 0) {
                return new a(ChannelNextRunDecision$Action.IMMEDIATE_RETRY, 0L);
            }
            return jA > 0 ? new a(ChannelNextRunDecision$Action.DELAY_RETRY, jA) : a.c;
        }
        if (dVar.f7632h) {
            return new a(ChannelNextRunDecision$Action.IMMEDIATE_FOLLOW_UP, 0L);
        }
        o oVarE = e(channelType);
        long jMax = 0;
        for (FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 : dVar.f7631g) {
            if (failureScenarioClassifier$FailureScenario2 == FailureScenarioClassifier$FailureScenario.APP_RATE_LIMITED || failureScenarioClassifier$FailureScenario2 == FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF) {
                Integer num2 = (Integer) oVarE.c.get(failureScenarioClassifier$FailureScenario2);
                jMax = Math.max(jMax, this.f7669f.a(dVar.f7627a, failureScenarioClassifier$FailureScenario2, num2 != null ? num2.intValue() : 0, 0L));
            }
        }
        if (jMax <= 0) {
            return a.c;
        }
        int i10 = e(channelType).f7662b.get();
        iVar.getClass();
        return i10 >= 3 ? new a(ChannelNextRunDecision$Action.STOP_RETRY, 0L) : new a(ChannelNextRunDecision$Action.DELAY_RETRY, jMax);
    }

    public final void h(ChannelType channelType, ChannelTaskTriggerReason channelTaskTriggerReason) {
        this.f7671h.j(new e(channelType, channelTaskTriggerReason, System.currentTimeMillis(), false, false), d(channelType), ChannelTaskRunner$TaskSubmitMode.NEW_TASK);
    }
}
