package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends t8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6436b;
    public final /* synthetic */ ArrayTable c;

    public o0(ArrayTable arrayTable, int i9) {
        this.c = arrayTable;
        this.f6435a = i9 / arrayTable.columnList.size();
        this.f6436b = i9 % arrayTable.columnList.size();
    }

    @Override // com.google.common.collect.m8
    public final Object getColumnKey() {
        return this.c.columnList.get(this.f6436b);
    }

    @Override // com.google.common.collect.m8
    public final Object getRowKey() {
        return this.c.rowList.get(this.f6435a);
    }

    @Override // com.google.common.collect.m8
    public final Object getValue() {
        return this.c.at(this.f6435a, this.f6436b);
    }
}
