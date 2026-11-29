package com.google.android.setupcompat.internal;

import com.google.android.setupcompat.ISetupCompatService;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SetupCompatServiceProvider$State f5941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ISetupCompatService f5942b;

    public f(SetupCompatServiceProvider$State setupCompatServiceProvider$State, ISetupCompatService iSetupCompatService) {
        this.f5941a = setupCompatServiceProvider$State;
        this.f5942b = iSetupCompatService;
        if (setupCompatServiceProvider$State == SetupCompatServiceProvider$State.CONNECTED) {
            re.c.h(iSetupCompatService, "CompatService cannot be null when state is connected");
        }
    }
}
