package com.oplus.systemui.plugins.shared.template.component.view;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class o {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final List g;
    public final List h;
    public final int i;
    public final int j;
    public final List k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final com.oplus.systemui.plugins.shared.template.component.model.r o;

    public o(List parts, int i, int i2, int i3, boolean z, int i4, List progressSegments, List progressPoints, int i5, int i6, List multiLightModel, boolean z2, boolean z3, boolean z4, com.oplus.systemui.plugins.shared.template.component.model.r rVar) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        Intrinsics.checkNotNullParameter(multiLightModel, "multiLightModel");
        this.a = parts;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = i4;
        this.g = progressSegments;
        this.h = progressPoints;
        this.i = i5;
        this.j = i6;
        this.k = multiLightModel;
        this.l = z2;
        this.m = z3;
        this.n = z4;
        this.o = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.a, oVar.a) && this.b == oVar.b && this.c == oVar.c && this.d == oVar.d && this.e == oVar.e && this.f == oVar.f && Intrinsics.areEqual(this.g, oVar.g) && Intrinsics.areEqual(this.h, oVar.h) && this.i == oVar.i && this.j == oVar.j && Intrinsics.areEqual(this.k, oVar.k) && this.l == oVar.l && this.m == oVar.m && this.n == oVar.n && Intrinsics.areEqual(this.o, oVar.o);
    }

    public final int hashCode() {
        int iD = com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d((this.k.hashCode() + com.heytap.log.a.c(this.j, com.heytap.log.a.c(this.i, (this.h.hashCode() + ((this.g.hashCode() + com.heytap.log.a.c(this.f, com.heytap.log.a.d(com.heytap.log.a.c(this.d, com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e), 31)) * 31)) * 31, 31), 31)) * 31, 31, this.l), 31, this.m), 31, this.n);
        com.oplus.systemui.plugins.shared.template.component.model.r rVar = this.o;
        return iD + (rVar == null ? 0 : rVar.hashCode());
    }

    public final String toString() {
        return "ProgressSubViewData(parts=" + this.a + ", progress=" + this.b + ", progressMax=" + this.c + ", trackerDrawWidth=" + this.d + ", isStyleByProgress=" + this.e + ", indeterminateColor=" + this.f + ", progressSegments=" + this.g + ", progressPoints=" + this.h + ", progressSize=" + this.i + ", segSpace=" + this.j + ", multiLightModel=" + this.k + ", conicLightEnabled=" + this.l + ", hasNodes=" + this.m + ", useCardProgressLayout=" + this.n + ", progressLabelText=" + this.o + ")";
    }
}
