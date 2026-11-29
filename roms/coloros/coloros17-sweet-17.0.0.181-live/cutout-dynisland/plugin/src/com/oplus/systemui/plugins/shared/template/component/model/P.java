package com.oplus.systemui.plugins.shared.template.component.model;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class P implements v {
    public final int a;
    public final Drawable b;
    public final Drawable c;
    public final List d;
    public final List e;
    public final Drawable f;
    public final boolean g;
    public final boolean h;

    public P(int i, Drawable drawable, Drawable drawable2, List segments, List points, Drawable drawable3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter("", "desc");
        this.a = i;
        this.b = drawable;
        this.c = drawable2;
        this.d = segments;
        this.e = points;
        this.f = drawable3;
        this.g = z;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p = (P) obj;
        return this.a == p.a && Intrinsics.areEqual(this.b, p.b) && Intrinsics.areEqual(this.c, p.c) && Intrinsics.areEqual(this.d, p.d) && Intrinsics.areEqual(this.e, p.e) && Intrinsics.areEqual(this.f, p.f) && this.g == p.g && this.h == p.h && Intrinsics.areEqual("", "");
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Drawable drawable = this.b;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.c;
        int iHashCode3 = (this.e.hashCode() + ((this.d.hashCode() + ((iHashCode2 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31)) * 31)) * 31;
        Drawable drawable3 = this.f;
        return com.heytap.log.a.d(com.heytap.log.a.d((iHashCode3 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        return "ProgressNotificationModel(progress=" + this.a + ", startIcon=" + this.b + ", endIcon=" + this.c + ", segments=" + this.d + ", points=" + this.e + ", trackerIcon=" + this.f + ", isStyleByProgress=" + this.g + ", ignoredStyle=" + this.h + ", desc=)";
    }
}
