package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0745zn {
    public static final ThreadLocal a = new ThreadLocal();

    public static U9 a() {
        ThreadLocal threadLocal = a;
        U9 u9 = (U9) threadLocal.get();
        if (u9 != null) {
            return u9;
        }
        C0306k3 c0306k3 = new C0306k3(Thread.currentThread());
        threadLocal.set(c0306k3);
        return c0306k3;
    }
}
