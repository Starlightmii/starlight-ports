package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f2787b;

    public b0(j jVar) {
        this.f2786a = jVar;
        this.f2787b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        j jVar = this.f2786a;
        if (jVar != null && jVar.equals(b0Var.f2786a)) {
            return true;
        }
        Throwable th = this.f2787b;
        if (th == null || b0Var.f2787b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2786a, this.f2787b});
    }

    public b0(Throwable th) {
        this.f2787b = th;
        this.f2786a = null;
    }
}
