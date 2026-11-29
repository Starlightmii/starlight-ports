package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0078bp extends AbstractC0133dp {
    public final /* synthetic */ Method b;

    public C0078bp(Method method) {
        this.b = method;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0133dp
    public final Object a(Class cls) {
        String strE = C0667x1.e(cls);
        if (strE != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strE));
        }
        return this.b.invoke(null, cls, Object.class);
    }
}
