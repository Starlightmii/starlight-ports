package com.google.common.reflect;

import com.google.common.collect.j7;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j7 f6700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f6701b;

    public p(j7 j7Var, HashMap map) {
        this.f6700a = j7Var;
        this.f6701b = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        HashMap map = this.f6701b;
        Object obj3 = map.get(obj);
        Objects.requireNonNull(obj3);
        Object obj4 = map.get(obj2);
        Objects.requireNonNull(obj4);
        return this.f6700a.compare(obj3, obj4);
    }
}
