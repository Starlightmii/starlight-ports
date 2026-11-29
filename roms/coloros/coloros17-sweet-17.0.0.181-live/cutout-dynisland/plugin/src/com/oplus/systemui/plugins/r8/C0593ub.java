package com.oplus.systemui.plugins.r8;

import android.content.Context;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0593ub implements InterfaceC0076bn {
    public final Context b;
    public final String c;
    public final C0555t1 d;
    public final Object e = new Object();
    public C0565tb f;
    public boolean g;

    public C0593ub(Context context, String str, C0555t1 c0555t1) {
        this.b = context;
        this.c = str;
        this.d = c0555t1;
    }

    public final C0565tb a() {
        C0565tb c0565tb;
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    C0565tb c0565tb2 = new C0565tb(this.b, this.c, new C0509rb[1], this.d);
                    this.f = c0565tb2;
                    c0565tb2.setWriteAheadLoggingEnabled(this.g);
                }
                c0565tb = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0565tb;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a().close();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0076bn
    public final void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.e) {
            C0565tb c0565tb = this.f;
            if (c0565tb != null) {
                c0565tb.setWriteAheadLoggingEnabled(z);
            }
            this.g = z;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0076bn
    public final InterfaceC0048an x() {
        return a().b();
    }
}
