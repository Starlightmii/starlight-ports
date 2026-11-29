package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0077bo {
    public long a;
    public C0258ia b;

    public final void a(com.heytap.log.core.bean.c cVar) {
        long j = this.a;
        C0258ia c0258ia = new C0258ia();
        c0258ia.a = j;
        this.b = c0258ia;
        if (C0202ga.g == null) {
            synchronized (C0202ga.class) {
                try {
                    if (C0202ga.g == null) {
                        C0202ga.g = new C0202ga();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0202ga c0202ga = C0202ga.g;
        synchronized (c0202ga) {
            c0202ga.c.add(this);
        }
    }
}
