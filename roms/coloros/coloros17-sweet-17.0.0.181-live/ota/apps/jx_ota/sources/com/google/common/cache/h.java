package com.google.common.cache;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f6082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f6083b;

    public h(i iVar, Executor executor) {
        this.f6082a = iVar;
        this.f6083b = executor;
    }

    @Override // com.google.common.cache.i
    public final Object load(Object obj) {
        return this.f6082a.load(obj);
    }

    @Override // com.google.common.cache.i
    public final Map loadAll(Iterable iterable) {
        return this.f6082a.loadAll(iterable);
    }

    @Override // com.google.common.cache.i
    public final com.google.common.util.concurrent.d0 reload(Object obj, Object obj2) {
        com.google.common.util.concurrent.e0 e0Var = new com.google.common.util.concurrent.e0(new com.oplus.anim.u(this.f6082a, 2, obj, obj2));
        this.f6083b.execute(e0Var);
        return e0Var;
    }
}
