package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
class CartesianList$1 extends ImmutableList<Object> {
    final /* synthetic */ w0 this$0;
    final /* synthetic */ int val$index;

    public CartesianList$1(w0 w0Var, int i9) {
        this.val$index = i9;
    }

    @Override // java.util.List
    public Object get(int i9) {
        com.google.common.base.y.k(i9, size());
        w0.a();
        throw null;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i9 = w0.f6517a;
        throw null;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
