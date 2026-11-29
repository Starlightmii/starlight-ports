package com.oplus.systemui.plugins.r8;

import java.util.Iterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0323kk extends AbstractC0351lk implements Iterator {
    public C0295jk b;
    public boolean c = true;
    public final /* synthetic */ C0379mk d;

    public C0323kk(C0379mk c0379mk) {
        this.d = c0379mk;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0351lk
    public final void a(C0295jk c0295jk) {
        C0295jk c0295jk2 = this.b;
        if (c0295jk == c0295jk2) {
            C0295jk c0295jk3 = c0295jk2.e;
            this.b = c0295jk3;
            this.c = c0295jk3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c) {
            return this.d.b != null;
        }
        C0295jk c0295jk = this.b;
        return (c0295jk == null || c0295jk.d == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c) {
            this.c = false;
            this.b = this.d.b;
        } else {
            C0295jk c0295jk = this.b;
            this.b = c0295jk != null ? c0295jk.d : null;
        }
        return this.b;
    }
}
