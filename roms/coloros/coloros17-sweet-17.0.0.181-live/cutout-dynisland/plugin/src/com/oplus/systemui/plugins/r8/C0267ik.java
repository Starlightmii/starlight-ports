package com.oplus.systemui.plugins.r8;

import java.util.Iterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0267ik extends AbstractC0351lk implements Iterator {
    public C0295jk b;
    public C0295jk c;
    public final /* synthetic */ int d;

    public C0267ik(C0295jk c0295jk, C0295jk c0295jk2, int i) {
        this.d = i;
        this.b = c0295jk2;
        this.c = c0295jk;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0351lk
    public final void a(C0295jk c0295jk) {
        C0295jk c0295jk2;
        C0295jk c0295jkB = null;
        if (this.b == c0295jk && c0295jk == this.c) {
            this.c = null;
            this.b = null;
        }
        C0295jk c0295jk3 = this.b;
        if (c0295jk3 == c0295jk) {
            switch (this.d) {
                case 0:
                    c0295jk2 = c0295jk3.e;
                    break;
                default:
                    c0295jk2 = c0295jk3.d;
                    break;
            }
            this.b = c0295jk2;
        }
        C0295jk c0295jk4 = this.c;
        if (c0295jk4 == c0295jk) {
            C0295jk c0295jk5 = this.b;
            if (c0295jk4 != c0295jk5 && c0295jk5 != null) {
                c0295jkB = b(c0295jk4);
            }
            this.c = c0295jkB;
        }
    }

    public final C0295jk b(C0295jk c0295jk) {
        switch (this.d) {
            case 0:
                return c0295jk.d;
            default:
                return c0295jk.e;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0295jk c0295jk = this.c;
        C0295jk c0295jk2 = this.b;
        this.c = (c0295jk == c0295jk2 || c0295jk2 == null) ? null : b(c0295jk);
        return c0295jk;
    }
}
