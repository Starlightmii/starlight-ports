package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6269b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(Iterable iterable, Iterable iterable2) {
        super(iterable);
        this.c = iterable2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6269b) {
            case 0:
                return ((Iterable) this.c).iterator();
            default:
                Iterable[] iterableArr = (Iterable[]) this.c;
                q0 q0Var = new q0(iterableArr.length, iterableArr);
                j4 j4Var = new j4();
                j4Var.f6401b = i4.d;
                j4Var.c = q0Var;
                return j4Var;
        }
    }

    public a2(Iterable[] iterableArr) {
        this.c = iterableArr;
    }
}
