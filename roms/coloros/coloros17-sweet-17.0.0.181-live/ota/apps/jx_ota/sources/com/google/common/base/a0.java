package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f6015b;

    public a0(b0 b0Var, String str) {
        this.f6014a = str;
        this.f6015b = b0Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b0 b0Var = this.f6015b;
        return new z(b0Var, this.f6014a, (d) b0Var.f6017b.f2436b);
    }

    public final String toString() {
        s sVar = new s(", ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sVar.a(sb2, iterator());
        sb2.append(']');
        return sb2.toString();
    }
}
