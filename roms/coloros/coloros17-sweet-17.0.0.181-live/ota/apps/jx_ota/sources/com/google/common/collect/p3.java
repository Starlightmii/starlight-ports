package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p3 implements com.google.common.base.o, k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6454a;

    public /* synthetic */ p3(int i9) {
        this.f6454a = i9;
    }

    @Override // com.google.common.collect.k6
    public Object a(Object obj) {
        return Collections.unmodifiableMap((Map) obj);
    }

    @Override // com.google.common.base.o
    public Object apply(Object obj) {
        switch (this.f6454a) {
            case 0:
                return ((Range) obj).upperBound();
            case 1:
                return ((Range) obj).lowerBound();
            case 2:
                return ((Range) obj).lowerBound();
            case 3:
            default:
                return ((Map) obj).keySet().iterator();
            case 4:
                return u6.a((Collection) obj);
            case 5:
                return Collections.unmodifiableMap((Map) obj);
        }
    }
}
