package com.oplus.drs.core.upload.upload;

import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import java.util.EnumMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelType f7661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f7662b = new AtomicInteger(0);
    public final EnumMap c = new EnumMap(FailureScenarioClassifier$FailureScenario.class);
    public volatile long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ScheduledFuture f7663e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f7664f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7665g = new Object();

    public o(ChannelType channelType) {
        this.f7661a = channelType;
    }

    public final void a() {
        synchronized (this.f7665g) {
            try {
                if (this.f7663e != null && !this.f7663e.isDone()) {
                    this.f7663e.cancel(false);
                    v8.d.e("UploadSchedulingCoordinator", this.f7661a + " cancelScheduledRun: cancelled");
                }
                this.f7663e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
