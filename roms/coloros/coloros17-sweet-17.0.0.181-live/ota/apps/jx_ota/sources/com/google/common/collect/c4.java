package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c4 extends b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6291b;
    public final /* synthetic */ Iterable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c4(Iterable iterable, Object obj, int i9) {
        this.f6291b = i9;
        this.c = iterable;
        this.d = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6291b) {
            case 0:
                Iterator it = this.c.iterator();
                it.getClass();
                com.google.common.base.w wVar = (com.google.common.base.w) this.d;
                wVar.getClass();
                return new g4(it, wVar);
            default:
                return new h4(this.c.iterator(), (com.google.common.base.o) this.d, 0);
        }
    }
}
