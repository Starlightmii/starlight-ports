package com.oplus.drs.core.ingest.step;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g c = new g(StepResult$Action.CONTINUE, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StepResult$Action f7486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7487b;

    public g(StepResult$Action stepResult$Action, String str) {
        this.f7486a = stepResult$Action;
        this.f7487b = str;
    }

    public static g a(String str) {
        return new g(StepResult$Action.COMPLETE, str);
    }
}
