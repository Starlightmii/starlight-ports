package com.oplus.systemui.plugins.r8;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0553t {
    public static final C0553t b;
    public static final C0553t c;
    public final CancellationException a;

    static {
        if (AbstractFutureC0721z.e) {
            c = null;
            b = null;
        } else {
            c = new C0553t(false, null);
            b = new C0553t(true, null);
        }
    }

    public C0553t(boolean z, CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
