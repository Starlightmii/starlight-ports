package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class i4 extends e {
    public static final i4 d = new i4(new Object[0]);
    public final Object[] c;

    public i4(Object[] objArr) {
        super(objArr.length, 0);
        this.c = objArr;
    }

    @Override // com.google.common.collect.e
    public final Object a(int i9) {
        return this.c[i9];
    }
}
