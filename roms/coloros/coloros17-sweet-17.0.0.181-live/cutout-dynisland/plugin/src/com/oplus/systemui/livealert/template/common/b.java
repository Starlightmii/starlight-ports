package com.oplus.systemui.livealert.template.common;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final void a() {
        if (c.b == null) {
            synchronized (this) {
                if (c.b == null) {
                    c.b = new c();
                }
            }
        }
    }
}
