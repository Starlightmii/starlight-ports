package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6305b;
    public final Object c;

    public d3(Object obj, Object obj2, Object obj3) {
        this.f6304a = obj;
        this.f6305b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb2 = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f6304a;
        sb2.append(obj);
        sb2.append("=");
        sb2.append(this.f6305b);
        sb2.append(" and ");
        sb2.append(obj);
        sb2.append("=");
        sb2.append(this.c);
        return new IllegalArgumentException(sb2.toString());
    }
}
