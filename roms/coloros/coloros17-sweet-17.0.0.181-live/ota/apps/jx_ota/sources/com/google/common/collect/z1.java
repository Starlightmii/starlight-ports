package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y1 f6557b;

    public z1(y1 y1Var, int i9) {
        this.f6556a = i9;
        this.f6557b = y1Var;
    }

    @Override // com.google.common.collect.z6
    public final int getCount() {
        return this.f6557b.f6546e.f6180e[this.f6556a];
    }

    @Override // com.google.common.collect.z6
    public final Object getElement() {
        return this.f6557b.f6546e.d[this.f6556a];
    }
}
