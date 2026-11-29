package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class w8 extends b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z8 f6526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TreeMultiset f6527b;

    public w8(TreeMultiset treeMultiset, z8 z8Var) {
        this.f6526a = z8Var;
        this.f6527b = treeMultiset;
    }

    @Override // com.google.common.collect.z6
    public final int getCount() {
        z8 z8Var = this.f6526a;
        int i9 = z8Var.f6568b;
        if (i9 != 0) {
            return i9;
        }
        return this.f6527b.count(z8Var.f6567a);
    }

    @Override // com.google.common.collect.z6
    public final Object getElement() {
        return this.f6526a.f6567a;
    }
}
