package com.oplus.drs.core.upload.upload;

import androidx.appcompat.widget.b0;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelType f7620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7621b;
    public boolean c;
    public FailureScenarioClassifier$FailureScenario d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7623f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7625h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f7622e = new LinkedHashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f7624g = new LinkedHashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ChannelTaskStopReason f7626i = ChannelTaskStopReason.TASK_COMPLETED;

    public c(ChannelType channelType, e eVar) {
        this.f7620a = channelType;
    }

    public final void a(b0 b0Var) {
        String str;
        if (b0Var.c && (str = (String) b0Var.f701f) != null) {
            this.f7621b = true;
            this.f7622e.add(str);
            return;
        }
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = (FailureScenarioClassifier$FailureScenario) b0Var.f698a;
        if (failureScenarioClassifier$FailureScenario == null || this.c) {
            return;
        }
        this.c = true;
        this.d = failureScenarioClassifier$FailureScenario;
    }
}
