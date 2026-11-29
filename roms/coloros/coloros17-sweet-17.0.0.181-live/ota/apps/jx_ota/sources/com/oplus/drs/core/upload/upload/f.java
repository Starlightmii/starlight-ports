package com.oplus.drs.core.upload.upload;

import android.content.Context;
import android.os.PowerManager;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f7637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChannelType f7638b;
    public final /* synthetic */ ChannelTaskRunner$TaskSubmitMode c;
    public final /* synthetic */ k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f7639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f7640f;

    public f(h hVar, e eVar, ChannelType channelType, ChannelTaskRunner$TaskSubmitMode channelTaskRunner$TaskSubmitMode, k kVar, b bVar) {
        this.f7640f = hVar;
        this.f7637a = eVar;
        this.f7638b = channelType;
        this.c = channelTaskRunner$TaskSubmitMode;
        this.d = kVar;
        this.f7639e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (q.f7672a) {
            int i9 = q.c + 1;
            q.c = i9;
            if (i9 == 1) {
                try {
                    Context context = q8.a.f12647a;
                    if (context == null) {
                        v8.d.k("UploadWakeLock", "acquire: DrsRuntime.context() is null, skip");
                    } else {
                        PowerManager powerManager = (PowerManager) context.getSystemService("power");
                        if (powerManager == null) {
                            v8.d.k("UploadWakeLock", "acquire: PowerManager is null, skip");
                        } else {
                            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "drs:upload");
                            q.f7673b = wakeLockNewWakeLock;
                            wakeLockNewWakeLock.setReferenceCounted(false);
                            q.f7673b.acquire(30000L);
                            v8.d.j("UploadWakeLock", "WakeLock acquired, timeout=30000ms");
                        }
                    }
                } catch (Throwable th) {
                    v8.d.k("UploadWakeLock", "acquire failed: " + th.getMessage());
                    q.f7673b = null;
                }
            } else {
                PowerManager.WakeLock wakeLock = q.f7673b;
                if (wakeLock != null && wakeLock.isHeld()) {
                    try {
                        q.f7673b.acquire(30000L);
                    } catch (Throwable unused) {
                    }
                }
                v8.d.e("UploadWakeLock", "WakeLock refCount=" + q.c);
            }
        }
        try {
            if (!this.f7637a.d) {
                com.oplus.drs.core.upload.gate.h hVarC = this.f7640f.d.c(this.f7638b);
                if (!hVarC.f7597a) {
                    v8.d.j("ChannelTaskRunner", this.f7638b + " STOPPED by gate: " + hVarC.c + ", request=" + this.f7637a);
                    if (this.c == ChannelTaskRunner$TaskSubmitMode.YIELDED_CONTINUATION) {
                        h.b(this.f7640f, this.f7637a, this.d, this.f7639e, hVarC);
                        return;
                    }
                    e eVar = this.f7637a;
                    if (!eVar.f7636e) {
                        this.f7639e.a();
                        return;
                    }
                    this.f7640f.getClass();
                    c cVar = new c(eVar.f7634a, eVar);
                    FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = hVarC.f7597a ? FailureScenarioClassifier$FailureScenario.UNKNOWN : FailureScenarioClassifier$FailureScenario.PRECHECK_GATE_BLOCKED;
                    if (!cVar.c) {
                        cVar.c = true;
                        cVar.d = failureScenarioClassifier$FailureScenario;
                    }
                    cVar.f7626i = ChannelTaskStopReason.ENV_ERROR;
                    d dVar = new d(cVar);
                    this.f7639e.a();
                    this.f7640f.f7645f.f(this.d, dVar);
                    return;
                }
            }
            h.a(this.f7640f, this.f7637a, this.d, this.c);
        } finally {
            q.a();
        }
    }
}
