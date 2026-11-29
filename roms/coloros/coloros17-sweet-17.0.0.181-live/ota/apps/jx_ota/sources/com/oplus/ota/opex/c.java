package com.oplus.ota.opex;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8050b;
    public String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return j.b(this.f8049a, cVar.f8049a) && j.b(this.f8050b, cVar.f8050b) && j.b(this.c, cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + dc.a.b(this.f8049a.hashCode() * 31, 31, this.f8050b);
    }

    public final String toString() {
        String str = this.f8049a;
        String str2 = this.f8050b;
        return androidx.view.e.p(dc.a.l("CheckDownResult(businessCode=", str, ", versionCode=", str2, ", checkDownResult="), this.c, ")");
    }
}
