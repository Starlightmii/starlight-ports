package com.oplus.ota.opex;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8051a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8052b = "";
    public String c = "";
    public String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8053e = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return j.b(this.f8051a, dVar.f8051a) && j.b(this.f8052b, dVar.f8052b) && j.b(this.c, dVar.c) && j.b(this.d, dVar.d) && j.b(this.f8053e, dVar.f8053e);
    }

    public final int hashCode() {
        return this.f8053e.hashCode() + dc.a.b(dc.a.b(dc.a.b(this.f8051a.hashCode() * 31, 31, this.f8052b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String str = this.f8051a;
        String str2 = this.f8052b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.f8053e;
        StringBuilder sbL = dc.a.l("CopyResult(businessCode=", str, ", versionCode=", str2, ", packageSizes=");
        dc.a.s(sbL, str3, ", packageResults=", str4, ", packageCopyConsumeTimes=");
        return androidx.view.e.p(sbL, str5, ")");
    }
}
