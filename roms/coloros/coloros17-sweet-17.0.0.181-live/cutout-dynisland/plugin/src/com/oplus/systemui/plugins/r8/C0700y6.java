package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.y6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0700y6 {
    public final int a;
    public final Method b;

    public C0700y6(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0700y6)) {
            return false;
        }
        C0700y6 c0700y6 = (C0700y6) obj;
        return this.a == c0700y6.a && this.b.getName().equals(c0700y6.b.getName());
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.a * 31);
    }
}
