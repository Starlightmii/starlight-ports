package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0417o2 extends AbstractC0594uc {
    public static volatile C0417o2 e;
    public static final ExecutorC0389n2 f = new ExecutorC0389n2(0);
    public final C8 d = new C8();

    public static C0417o2 L() {
        if (e != null) {
            return e;
        }
        synchronized (C0417o2.class) {
            try {
                if (e == null) {
                    e = new C0417o2();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e;
    }
}
