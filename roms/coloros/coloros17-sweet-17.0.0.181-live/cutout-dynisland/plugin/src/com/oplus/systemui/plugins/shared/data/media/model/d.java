package com.oplus.systemui.plugins.shared.data.media.model;

import android.app.PendingIntent;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final String a;
    public final z b;
    public final f c;
    public final e d;
    public final String e;
    public final String f;
    public final PendingIntent g;
    public final Bundle h;

    public d(String str, z zVar, f fVar, e eVar, String str2, String str3, PendingIntent pendingIntent, Bundle bundle) {
        this.a = str;
        this.b = zVar;
        this.c = fVar;
        this.d = eVar;
        this.e = str2;
        this.f = str3;
        this.g = pendingIntent;
        this.h = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.a, dVar.a) && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && Intrinsics.areEqual(this.e, dVar.e) && Intrinsics.areEqual(this.f, dVar.f) && Intrinsics.areEqual(this.g, dVar.g) && Intrinsics.areEqual(this.h, dVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        z zVar = this.b;
        int iHashCode2 = (iHashCode + (zVar == null ? 0 : zVar.hashCode())) * 31;
        f fVar = this.c;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        e eVar = this.d;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PendingIntent pendingIntent = this.g;
        int iHashCode7 = (iHashCode6 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        Bundle bundle = this.h;
        return iHashCode7 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "CardBundle(uniqueId=" + this.a + ", primaryData=" + this.b + ", extraData=" + this.c + ", extensionData=" + this.d + ", desc=" + this.e + ", background=" + this.f + ", intent=" + this.g + ", extra=" + this.h + ")";
    }
}
