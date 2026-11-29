package com.oplus.drs.core.upload.upload;

import android.content.Context;
import com.oplus.drs.base.ChannelMode;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static volatile l d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelMode f7655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f7656b;
    public final com.oplus.drs.core.upload.gate.n c;

    public l(Context context) {
        Context applicationContext = context.getApplicationContext();
        ChannelMode channelMode = q8.a.c;
        this.f7655a = channelMode;
        cb.a aVar = new cb.a(2);
        com.oplus.drs.core.upload.gate.n nVarD = com.oplus.drs.core.upload.gate.n.d(applicationContext);
        this.c = nVarD;
        this.f7656b = new p(applicationContext, aVar, nVarD);
        androidx.core.view.h hVar = new androidx.core.view.h(this);
        x8.b.f13587g.f11895b = hVar;
        w.x(q8.a.f12648b).f7477h = hVar;
        nVarD.a(new com.oplus.drs.core.upload.gate.l(this, 1));
        v8.d.j("UploadPipelineV2", "UploadPipelineV2 initialized (V7), channelMode=" + channelMode);
    }

    public static l e(Context context) {
        if (d == null) {
            synchronized (l.class) {
                try {
                    if (d == null) {
                        d = new l(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static boolean f() {
        return !x8.b.f13588h.e("__GLOBAL__", 1L).c();
    }

    public final void a() {
        v8.d.j("UploadPipelineV2", "debugForceNonRealtimeUpload");
        ChannelType channelType = ChannelType.NON_REALTIME;
        p pVar = this.f7656b;
        pVar.getClass();
        pVar.f7671h.j(new e(channelType, ChannelTaskTriggerReason.DEBUG_TRIGGER, System.currentTimeMillis(), true, false), pVar.d(channelType), ChannelTaskRunner$TaskSubmitMode.NEW_TASK);
    }

    public final void b() {
        v8.d.j("UploadPipelineV2", "debugForceRealtimeUpload");
        ChannelType channelType = ChannelType.REALTIME;
        p pVar = this.f7656b;
        pVar.getClass();
        pVar.f7671h.j(new e(channelType, ChannelTaskTriggerReason.DEBUG_TRIGGER, System.currentTimeMillis(), true, false), pVar.d(channelType), ChannelTaskRunner$TaskSubmitMode.NEW_TASK);
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder("ChannelStates (V7) {\n");
        p pVar = this.f7656b;
        sb2.append("  Realtime: " + pVar.c.f7653a.c() + "\n  Pseudo: " + pVar.d.f7653a.c() + "\n  NonRealtime: " + pVar.f7668e.f7653a.c() + "\n");
        sb2.append("  GateFacade: ");
        sb2.append(this.c.e());
        sb2.append("\n  Scheduling: ");
        p pVar2 = this.f7656b;
        StringBuilder sb3 = new StringBuilder("UploadSchedulingCoordinator{");
        boolean z10 = true;
        for (o oVar : pVar2.f7670g.values()) {
            if (!z10) {
                sb3.append(", ");
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(oVar.f7661a);
            sb4.append("{retryCount=");
            sb4.append(oVar.f7662b.get());
            sb4.append(", scenarioCounts=");
            sb4.append(oVar.c);
            sb4.append(", backoffRemainMs=");
            sb4.append(Math.max(0L, oVar.d - System.currentTimeMillis()));
            sb4.append(", hasScheduledRun=");
            sb4.append((oVar.f7663e == null || oVar.f7663e.isDone()) ? false : true);
            sb4.append(", waitingForRecovery=");
            sb4.append(oVar.f7664f);
            sb4.append("}");
            sb3.append(sb4.toString());
            z10 = false;
        }
        sb3.append("}");
        sb2.append(sb3.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public final void d() {
        v8.d.k("UploadPipelineV2", "debugResetAllPending: FORCE RESETTING all channel pending states!");
        p pVar = this.f7656b;
        pVar.c.f7653a.a();
        pVar.d.f7653a.a();
        pVar.f7668e.f7653a.a();
        v8.d.j("UploadPipelineV2", "debugResetAllPending: All pending states released.");
    }

    public final void g() {
        if (this.f7655a != ChannelMode.STANDALONE) {
            return;
        }
        if (f()) {
            v8.d.j("UploadPipelineV2", "onHostAppBackgrounded SKIPPED by global upload quota");
            return;
        }
        com.oplus.drs.core.upload.gate.h hVarC = this.c.c(ChannelType.REALTIME);
        if (!hVarC.f7597a) {
            v8.d.j("UploadPipelineV2", "onHostAppBackgrounded ignored: " + hVarC.c);
            return;
        }
        v8.d.j("UploadPipelineV2", "onHostAppBackgrounded: BACKGROUND_FLUSH");
        p pVar = this.f7656b;
        for (o oVar : pVar.f7670g.values()) {
            oVar.d = 0L;
            oVar.a();
            oVar.f7662b.set(0);
            oVar.c.clear();
            oVar.f7664f = false;
        }
        v8.d.j("UploadSchedulingCoordinator", "clearAllSchedulingState");
        ChannelType channelType = ChannelType.REALTIME;
        ChannelTaskTriggerReason channelTaskTriggerReason = ChannelTaskTriggerReason.BACKGROUND_FLUSH;
        pVar.h(channelType, channelTaskTriggerReason);
        pVar.h(ChannelType.PSEUDO, channelTaskTriggerReason);
        pVar.h(ChannelType.NON_REALTIME, channelTaskTriggerReason);
    }

    public final void h() {
        v8.d.j("UploadPipelineV2", "onRealtimeIngested");
        if (f()) {
            v8.d.j("UploadPipelineV2", "onRealtimeIngested() SKIPPED by global upload quota");
            return;
        }
        p pVar = this.f7656b;
        pVar.c.d.incrementAndGet();
        ChannelType channelType = ChannelType.REALTIME;
        pVar.f7667b.n(channelType);
        pVar.c(channelType);
        pVar.h(channelType, ChannelTaskTriggerReason.REALTIME_INGEST);
    }

    public final void i() {
        v8.d.j("UploadPipelineV2", "triggerNr() called, channelMode=" + this.f7655a + ", gate=" + this.c.e());
        if (f()) {
            v8.d.j("UploadPipelineV2", "triggerNr() SKIPPED by global upload quota");
            return;
        }
        ChannelType channelType = ChannelType.NON_REALTIME;
        ChannelTaskTriggerReason channelTaskTriggerReason = ChannelTaskTriggerReason.NR_PERIODIC;
        p pVar = this.f7656b;
        pVar.f7667b.n(channelType);
        pVar.c(channelType);
        pVar.h(channelType, channelTaskTriggerReason);
    }

    public final void j() {
        v8.d.j("UploadPipelineV2", "triggerPseudo() called, gate=" + this.c.e());
        b9.e eVar = x8.b.c;
        if (eVar != null) {
            eVar.d();
        }
        if (f()) {
            v8.d.j("UploadPipelineV2", "triggerPseudo() SKIPPED by global upload quota");
            return;
        }
        ChannelType channelType = ChannelType.PSEUDO;
        ChannelTaskTriggerReason channelTaskTriggerReason = ChannelTaskTriggerReason.PSEUDO_PERIODIC;
        p pVar = this.f7656b;
        pVar.f7667b.n(channelType);
        pVar.c(channelType);
        pVar.h(channelType, channelTaskTriggerReason);
    }
}
