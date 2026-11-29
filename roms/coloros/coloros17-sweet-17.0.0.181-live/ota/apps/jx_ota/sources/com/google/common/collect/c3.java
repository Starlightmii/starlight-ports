package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c3 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h9 f6290a;

    public c3(h9 h9Var) {
        this.f6290a = h9Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6290a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.f6290a.next()).getKey();
    }
}
