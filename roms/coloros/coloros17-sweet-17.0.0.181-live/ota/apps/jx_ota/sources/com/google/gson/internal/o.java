package com.google.gson.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class o extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f7083b;

    public o(Method method) {
        this.f7083b = method;
    }

    @Override // com.google.gson.internal.q
    public final Object a(Class cls) {
        String strA = a5.g.a(cls);
        if (strA != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strA));
        }
        return this.f7083b.invoke(null, cls, Object.class);
    }
}
