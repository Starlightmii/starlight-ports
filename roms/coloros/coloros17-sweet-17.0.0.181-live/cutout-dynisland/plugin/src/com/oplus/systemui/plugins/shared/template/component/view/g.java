package com.oplus.systemui.plugins.shared.template.component.view;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final ArrayList h;
    public final ArrayList i;

    public g(ArrayList parts, int i, int i2, int i3, boolean z, int i4, int i5, ArrayList progressSegments, ArrayList progressPoints) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        this.a = parts;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = i4;
        this.g = i5;
        this.h = progressSegments;
        this.i = progressPoints;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.a, gVar.a) && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.e == gVar.e && this.f == gVar.f && this.g == gVar.g && Intrinsics.areEqual(this.h, gVar.h) && Intrinsics.areEqual(this.i, gVar.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.d(com.heytap.log.a.c(this.d, com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e), 31), 31)) * 31);
    }

    public final String toString() {
        return "NotificationProgressBarViewData(parts=" + this.a + ", progress=" + this.b + ", progressMax=" + this.c + ", trackerDrawWidth=" + this.d + ", isStyleByProgress=" + this.e + ", indeterminateColor=" + this.f + ", segmentsFallbackColor=" + this.g + ", progressSegments=" + this.h + ", progressPoints=" + this.i + ")";
    }
}
