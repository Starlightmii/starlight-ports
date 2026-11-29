package com.google.common.cache;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class v extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f6139a;

    public v(Callable callable) {
        this.f6139a = callable;
    }

    @Override // com.google.common.cache.i
    public final Object load(Object obj) {
        return this.f6139a.call();
    }
}
