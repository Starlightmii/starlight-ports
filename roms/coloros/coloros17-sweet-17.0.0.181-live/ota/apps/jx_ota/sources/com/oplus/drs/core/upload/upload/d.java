package com.oplus.drs.core.upload.upload;

import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelType f7627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7628b;
    public final boolean c;
    public final FailureScenarioClassifier$FailureScenario d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f7629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f7631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ChannelTaskStopReason f7633i;

    public d(c cVar) {
        this.f7627a = cVar.f7620a;
        this.f7628b = cVar.f7621b;
        this.c = cVar.c;
        this.d = cVar.d;
        this.f7629e = new LinkedHashSet(cVar.f7622e);
        this.f7630f = cVar.f7623f;
        this.f7631g = new LinkedHashSet(cVar.f7624g);
        this.f7632h = cVar.f7625h;
        this.f7633i = cVar.f7626i;
    }
}
