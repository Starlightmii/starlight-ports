package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f6452b;

    public p0(r0 r0Var, int i9) {
        this.f6451a = i9;
        this.f6452b = r0Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        r0 r0Var = this.f6452b;
        return r0Var.f6474a.keySet().asList().get(this.f6451a);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6452b.c(this.f6451a);
    }

    @Override // com.google.common.collect.y, java.util.Map.Entry
    public final Object setValue(Object obj) {
        return this.f6452b.d(this.f6451a, obj);
    }
}
