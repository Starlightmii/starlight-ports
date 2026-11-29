package com.oplus.anim;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f5210b;

    public l(Object obj) {
        this.f5209a = obj;
        this.f5210b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        Object obj2 = this.f5209a;
        if (obj2 != null && obj2.equals(lVar.f5209a)) {
            return true;
        }
        Throwable th = this.f5210b;
        if (th == null || lVar.f5210b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5209a, this.f5210b});
    }

    public l(Throwable th) {
        this.f5210b = th;
        this.f5209a = null;
    }
}
