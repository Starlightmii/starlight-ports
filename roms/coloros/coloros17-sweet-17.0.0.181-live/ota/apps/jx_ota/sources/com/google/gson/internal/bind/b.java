package com.google.gson.internal.bind;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7015b = new a(Date.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f7016a;

    public b(Class cls) {
        this.f7016a = cls;
    }

    public final com.google.gson.m a(int i9, int i10) {
        DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter(this, i9, i10);
        com.google.gson.m mVar = m.f7042a;
        return new TypeAdapters$31(this.f7016a, defaultDateTypeAdapter);
    }

    public abstract Date b(Date date);
}
