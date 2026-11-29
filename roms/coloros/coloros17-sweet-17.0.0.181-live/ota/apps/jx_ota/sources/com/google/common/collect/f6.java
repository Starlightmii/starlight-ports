package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f6 implements k6, com.google.common.base.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6346b;

    public /* synthetic */ f6(Object obj, int i9) {
        this.f6345a = i9;
        this.f6346b = obj;
    }

    @Override // com.google.common.collect.k6
    public Object a(Object obj) {
        return ((com.google.common.base.o) this.f6346b).apply(obj);
    }

    @Override // com.google.common.base.o
    public Object apply(Object obj) {
        switch (this.f6345a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                k6 k6Var = (k6) this.f6346b;
                k6Var.getClass();
                entry.getClass();
                return new i6(entry, k6Var);
            default:
                return ((b0) this.f6346b).get(obj);
        }
    }
}
