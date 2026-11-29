package com.google.common.collect;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e4 extends b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6322b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ Collection d;

    public e4(Collection collection, int i9) {
        this.d = collection;
        this.c = i9;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6322b) {
            case 0:
                Collection collection = this.d;
                boolean z10 = collection instanceof List;
                int i9 = this.c;
                if (z10) {
                    List list = (List) collection;
                    return list.subList(Math.min(list.size(), i9), list.size()).iterator();
                }
                Iterator it = collection.iterator();
                it.getClass();
                com.google.common.base.y.f("numberToAdvance must be nonnegative", i9 >= 0);
                for (int i10 = 0; i10 < i9 && it.hasNext(); i10++) {
                    it.next();
                }
                return new d4(it);
            default:
                Iterator it2 = ((ArrayList) this.d).iterator();
                it2.getClass();
                int i11 = this.c;
                com.google.common.base.y.f("limit is negative", i11 >= 0);
                return new com.google.android.gms.internal.auth.m(it2, i11);
        }
    }

    public e4(ArrayList arrayList, int i9) {
        this.d = arrayList;
        this.c = i9;
    }
}
