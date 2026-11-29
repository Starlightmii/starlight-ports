package com.google.common.collect;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6282a = new ArrayList();

    public final ImmutableTable a() {
        ArrayList arrayList = this.f6282a;
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? RegularImmutableTable.forCells(arrayList, null, null) : new SingletonImmutableTable((m8) u6.C(arrayList));
        }
        return ImmutableTable.of();
    }
}
