package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0050ap extends AbstractC0133dp {
    public final /* synthetic */ Method b;
    public final /* synthetic */ int c;

    public C0050ap(int i, Method method) {
        this.b = method;
        this.c = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0133dp
    public final Object a(Class cls) {
        String strE = C0667x1.e(cls);
        if (strE != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strE));
        }
        return this.b.invoke(null, cls, Integer.valueOf(this.c));
    }
}
