package com.google.android.datatransport.runtime.dagger.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f4938b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4939a;

    public c() {
        this.f4939a = new Object();
        new Handler(Looper.getMainLooper(), new j6.b(this));
    }

    @Override // lf.a
    public Object get() {
        return this.f4939a;
    }

    public c(Object obj) {
        this.f4939a = obj;
    }
}
