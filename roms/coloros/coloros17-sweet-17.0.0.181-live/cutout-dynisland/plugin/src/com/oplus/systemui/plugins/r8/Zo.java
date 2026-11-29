package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class Zo extends AbstractC0133dp {
    public final /* synthetic */ Method b;
    public final /* synthetic */ Object c;

    public Zo(Method method, Object obj) {
        this.b = method;
        this.c = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0133dp
    public final Object a(Class cls) {
        String strE = C0667x1.e(cls);
        if (strE != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strE));
        }
        return this.b.invoke(this.c, cls);
    }
}
