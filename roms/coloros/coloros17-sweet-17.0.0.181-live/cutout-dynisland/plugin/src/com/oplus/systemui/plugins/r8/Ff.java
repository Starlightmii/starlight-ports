package com.oplus.systemui.plugins.r8;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Ff {
    public final C0346lf a;
    public final Throwable b;

    public Ff(C0346lf c0346lf) {
        this.a = c0346lf;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ff)) {
            return false;
        }
        Ff ff = (Ff) obj;
        C0346lf c0346lf = this.a;
        if (c0346lf != null && c0346lf.equals(ff.a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || ff.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public Ff(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
