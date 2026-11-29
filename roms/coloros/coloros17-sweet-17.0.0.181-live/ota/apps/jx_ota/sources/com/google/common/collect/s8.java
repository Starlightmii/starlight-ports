package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class s8 extends t8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6493b;
    public Object c;

    public s8(Object obj, Object obj2, Object obj3) {
        com.google.common.base.y.l(obj, "row");
        this.f6492a = obj;
        com.google.common.base.y.l(obj2, "column");
        this.f6493b = obj2;
        com.google.common.base.y.l(obj3, "value");
        this.c = obj3;
    }

    @Override // com.google.common.collect.m8
    public final Object getColumnKey() {
        return this.f6493b;
    }

    @Override // com.google.common.collect.m8
    public final Object getRowKey() {
        return this.f6492a;
    }

    @Override // com.google.common.collect.m8
    public final Object getValue() {
        return this.c;
    }
}
