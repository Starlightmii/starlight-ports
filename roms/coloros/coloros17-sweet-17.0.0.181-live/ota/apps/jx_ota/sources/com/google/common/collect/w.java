package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class w extends x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultiset f6516g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(AbstractMapBasedMultiset abstractMapBasedMultiset, int i9) {
        super(abstractMapBasedMultiset);
        this.f6515f = i9;
        this.f6516g = abstractMapBasedMultiset;
    }

    @Override // com.google.common.collect.x
    public final Object c(int i9) {
        switch (this.f6515f) {
            case 0:
                f7 f7Var = this.f6516g.backingMap;
                com.google.common.base.y.k(i9, f7Var.c);
                return f7Var.f6347a[i9];
            default:
                f7 f7Var2 = this.f6516g.backingMap;
                com.google.common.base.y.k(i9, f7Var2.c);
                return new e7(f7Var2, i9);
        }
    }
}
