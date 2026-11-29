package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends e {
    public final /* synthetic */ int c = 1;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, int i9) {
        super(i9, 0);
        this.d = r0Var;
    }

    @Override // com.google.common.collect.e
    public final Object a(int i9) {
        switch (this.c) {
            case 0:
                r0 r0Var = (r0) this.d;
                com.google.common.base.y.k(i9, r0Var.f6474a.size());
                return new p0(r0Var, i9);
            case 1:
                return ((Iterable[]) this.d)[i9].iterator();
            default:
                return ((ImmutableList) this.d).get(i9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(int i9, Iterable[] iterableArr) {
        super(i9, 0);
        this.d = iterableArr;
    }

    public q0(ImmutableList immutableList, int i9) {
        super(immutableList.size(), i9);
        this.d = immutableList;
    }
}
