package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h9 f6362a;

    public g3(h9 h9Var) {
        this.f6362a = h9Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6362a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return new f3((Map.Entry) this.f6362a.next());
    }
}
