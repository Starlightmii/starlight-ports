package com.google.gson.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class n extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f7082b;
    public final /* synthetic */ int c;

    public n(Method method, int i9) {
        this.f7082b = method;
        this.c = i9;
    }

    @Override // com.google.gson.internal.q
    public final Object a(Class cls) {
        String strA = a5.g.a(cls);
        if (strA != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strA));
        }
        return this.f7082b.invoke(null, cls, Integer.valueOf(this.c));
    }
}
