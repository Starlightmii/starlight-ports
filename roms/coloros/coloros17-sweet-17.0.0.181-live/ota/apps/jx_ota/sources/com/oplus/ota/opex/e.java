package com.oplus.ota.opex;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8055b;
    public boolean c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8056e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return j.b(this.f8054a, eVar.f8054a) && j.b(this.f8055b, eVar.f8055b) && this.c == eVar.c && this.d == eVar.d && j.b(this.f8056e, eVar.f8056e);
    }

    public final int hashCode() {
        return this.f8056e.hashCode() + dc.a.a(this.d, (Boolean.hashCode(this.c) + dc.a.b(this.f8054a.hashCode() * 31, 31, this.f8055b)) * 31, 31);
    }

    public final String toString() {
        String str = this.f8054a;
        String str2 = this.f8055b;
        boolean z10 = this.c;
        int i9 = this.d;
        String str3 = this.f8056e;
        StringBuilder sbL = dc.a.l("MountResult(businessCode=", str, ", versionCode=", str2, ", isSuccess=");
        sbL.append(z10);
        sbL.append(", failedType=");
        sbL.append(i9);
        sbL.append(", failedMsg=");
        return androidx.view.e.p(sbL, str3, ")");
    }
}
