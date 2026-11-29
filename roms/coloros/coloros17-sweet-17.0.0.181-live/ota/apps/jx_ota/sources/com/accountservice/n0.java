package com.accountservice;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3012b;
    public final String c;
    public final String d;

    public n0(String accessToken, String refreshToken, String pkgSign, String deviceId) {
        kotlin.jvm.internal.j.g(accessToken, "accessToken");
        kotlin.jvm.internal.j.g(refreshToken, "refreshToken");
        kotlin.jvm.internal.j.g(pkgSign, "pkgSign");
        kotlin.jvm.internal.j.g(deviceId, "deviceId");
        this.f3011a = accessToken;
        this.f3012b = refreshToken;
        this.c = pkgSign;
        this.d = deviceId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return kotlin.jvm.internal.j.b(this.f3011a, n0Var.f3011a) && kotlin.jvm.internal.j.b(this.f3012b, n0Var.f3012b) && kotlin.jvm.internal.j.b(this.c, n0Var.c) && kotlin.jvm.internal.j.b(this.d, n0Var.d);
    }

    public int hashCode() {
        return this.d.hashCode() + dc.a.b(dc.a.b(this.f3011a.hashCode() * 31, 31, this.f3012b), 31, this.c);
    }

    public String toString() {
        StringBuilder sbA = g.a("RefreshTraceBean(accessToken=");
        sbA.append(this.f3011a);
        sbA.append(", refreshToken=");
        sbA.append(this.f3012b);
        sbA.append(", pkgSign=");
        sbA.append(this.c);
        sbA.append(", deviceId=");
        return androidx.view.e.o(sbA, this.d, ')');
    }
}
