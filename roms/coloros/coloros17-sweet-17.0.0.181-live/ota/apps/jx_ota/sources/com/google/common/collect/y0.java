package com.google.common.collect;

import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6543a;

    public /* synthetic */ y0(int i9) {
        this.f6543a = i9;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6543a) {
            case 0:
                return ((t2) obj).d();
            case 1:
                return ((t3) obj).a();
            case 2:
                return ((a3) obj).b();
            case 3:
                return ((u3) obj).b();
            case 4:
                return ImmutableListMultimap.copyOf((t6) obj);
            case 5:
                return ImmutableMultiset.copyFromEntries(((a7) obj).entrySet());
            case 6:
                return ImmutableSetMultimap.copyOf((t6) obj);
            case 7:
                return ImmutableSortedMap.copyOfSorted((TreeMap) obj);
            case 8:
                return ((q3) obj).a();
            case 9:
                return ((e3) obj).d();
            case 10:
                return ((a4) obj).b();
            case 11:
                return ((b3) obj).f();
            case 12:
                return ((v3) obj).f();
            case 13:
                return ImmutableMap.copyOf((Map) obj);
            case 14:
                return ((y3) obj).d();
            case 15:
                return ImmutableTable.copyOf(((r8) obj).f6481a);
            default:
                return ((b4) obj).a();
        }
    }
}
