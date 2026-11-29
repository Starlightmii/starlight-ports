package com.oplus.systemui.plugins.shared.template.component.module;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class z {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final boolean e;
    public final int f;
    public final int g;
    public final ArrayList h;
    public final ArrayList i;

    public z(ArrayList parts, int i, int i2, Drawable drawable, boolean z, int i3, int i4, ArrayList progressSegments, ArrayList progressPoints) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        this.a = parts;
        this.b = i;
        this.c = i2;
        this.d = drawable;
        this.e = z;
        this.f = i3;
        this.g = i4;
        this.h = progressSegments;
        this.i = progressPoints;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.a, zVar.a) && this.b == zVar.b && this.c == zVar.c && Intrinsics.areEqual(this.d, zVar.d) && this.e == zVar.e && this.f == zVar.f && this.g == zVar.g && Intrinsics.areEqual(this.h, zVar.h) && Intrinsics.areEqual(this.i, zVar.i);
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31);
        Drawable drawable = this.d;
        return this.i.hashCode() + ((this.h.hashCode() + com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.d((iC + (drawable == null ? 0 : drawable.hashCode())) * 31, 31, this.e), 31), 31)) * 31);
    }

    public final String toString() {
        return "ProgressNotificationDataModel(parts=" + this.a + ", progress=" + this.b + ", progressMax=" + this.c + ", trackerIcon=" + this.d + ", isStyleByProgress=" + this.e + ", indeterminateColor=" + this.f + ", segmentsFallbackColor=" + this.g + ", progressSegments=" + this.h + ", progressPoints=" + this.i + ")";
    }
}
