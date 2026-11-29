package com.google.gson.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class m extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f7081b;
    public final /* synthetic */ Object c;

    public m(Method method, Object obj) {
        this.f7081b = method;
        this.c = obj;
    }

    @Override // com.google.gson.internal.q
    public final Object a(Class cls) {
        String strA = a5.g.a(cls);
        if (strA != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strA));
        }
        return this.f7081b.invoke(this.c, cls);
    }
}
