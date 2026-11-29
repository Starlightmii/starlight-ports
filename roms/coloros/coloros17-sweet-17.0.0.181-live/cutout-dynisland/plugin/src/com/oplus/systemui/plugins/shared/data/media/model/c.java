package com.oplus.systemui.plugins.shared.data.media.model;

import android.app.PendingIntent;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final z a;
    public final f b;
    public final String c;
    public final String d;
    public final PendingIntent e;
    public final Bundle f;

    public c(z zVar, f fVar, String str, String str2, PendingIntent pendingIntent, Bundle bundle) {
        this.a = zVar;
        this.b = fVar;
        this.c = str;
        this.d = str2;
        this.e = pendingIntent;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.a, cVar.a) && Intrinsics.areEqual(this.b, cVar.b) && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d) && Intrinsics.areEqual(this.e, cVar.e) && Intrinsics.areEqual(this.f, cVar.f);
    }

    public final int hashCode() {
        z zVar = this.a;
        int iHashCode = (zVar == null ? 0 : zVar.hashCode()) * 31;
        f fVar = this.b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PendingIntent pendingIntent = this.e;
        int iHashCode5 = (iHashCode4 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        Bundle bundle = this.f;
        return iHashCode5 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "CapsuleBundle(primaryData=" + this.a + ", extraData=" + this.b + ", desc=" + this.c + ", background=" + this.d + ", intent=" + this.e + ", extra=" + this.f + ")";
    }
}
