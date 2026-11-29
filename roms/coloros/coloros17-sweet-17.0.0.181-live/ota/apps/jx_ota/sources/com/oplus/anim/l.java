package com.oplus.anim;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f7306b;

    public l(Object obj) {
        this.f7305a = obj;
        this.f7306b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        Object obj2 = this.f7305a;
        if (obj2 != null && obj2.equals(lVar.f7305a)) {
            return true;
        }
        Throwable th = this.f7306b;
        if (th == null || lVar.f7306b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7305a, this.f7306b});
    }

    public l(Throwable th) {
        this.f7306b = th;
        this.f7305a = null;
    }
}
