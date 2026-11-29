package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final ArrayList l;

    public d(ArrayList parts, int i, int i2, float f, float f2, int i3, int i4, int i5, boolean z, int i6, boolean z2, ArrayList progressPoints) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        this.a = parts;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = f2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = z;
        this.j = i6;
        this.k = z2;
        this.l = progressPoints;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.a, dVar.a) && this.b == dVar.b && this.c == dVar.c && Float.compare(this.d, dVar.d) == 0 && Float.compare(this.e, dVar.e) == 0 && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h && this.i == dVar.i && this.j == dVar.j && this.k == dVar.k && Intrinsics.areEqual(this.l, dVar.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + com.heytap.log.a.d(com.heytap.log.a.c(this.j, com.heytap.log.a.d(com.heytap.log.a.c(this.h, com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.i), 31), 31, this.k);
    }

    public final String toString() {
        return "PartsLayoutRequest(parts=" + this.a + ", measuredWidth=" + this.b + ", drawWidth=" + this.c + ", drawStartX=" + this.d + ", drawEndX=" + this.e + ", progress=" + this.f + ", progressMax=" + this.g + ", trackerDrawWidth=" + this.h + ", isStyleByProgress=" + this.i + ", segSpace=" + this.j + ", hasNodes=" + this.k + ", progressPoints=" + this.l + ")";
    }
}
