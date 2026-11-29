package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x3 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f6533b;

    public /* synthetic */ x3(Comparator comparator, int i9) {
        this.f6532a = i9;
        this.f6533b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        o1 o1Var;
        Comparator comparator = this.f6533b;
        switch (this.f6532a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                j7 j7Var = ImmutableSortedMap.f6213h;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                return comparator.compare(entry.getKey(), entry2.getKey());
            default:
                k4 k4Var = (k4) obj;
                k4 k4Var2 = (k4) obj2;
                int iCompare = comparator.compare(k4Var.f6407a.a(), k4Var2.f6407a.a());
                if (iCompare < 0) {
                    o1Var = o1.f6438b;
                } else {
                    o1Var = iCompare > 0 ? o1.c : o1.f6437a;
                }
                return o1Var.a(k4Var.f6408b, k4Var2.f6408b).c();
        }
    }
}
