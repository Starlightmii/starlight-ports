package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class x6 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6539b;
    public final /* synthetic */ y6 c;

    public x6(y6 y6Var, Object obj) {
        this.f6539b = obj;
        this.c = y6Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6538a == 0 && this.c.f6551b.map.containsKey(this.f6539b);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6538a++;
        return this.c.f6551b.map.get(this.f6539b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        u6.r(this.f6538a == 1);
        this.f6538a = -1;
        this.c.f6551b.map.remove(this.f6539b);
    }
}
