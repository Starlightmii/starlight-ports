package com.oplus.systemui.plugins.shared.template.component.module;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.shared.template.component.model.ProgressModel$TrackPosition;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class s {
    public final List a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final boolean e;
    public final int f;
    public final List g;
    public final List h;
    public final ProgressModel$TrackPosition i;
    public final int j;
    public final int k;
    public final boolean l;
    public final List m;
    public final boolean n;
    public final int o;
    public final boolean p;
    public final com.oplus.systemui.plugins.shared.template.component.model.r q;

    public s(List parts, int i, int i2, Drawable drawable, boolean z, int i3, List progressSegments, List progressPoints, ProgressModel$TrackPosition trackerIconPosition, int i4, int i5, boolean z2, List multiLightModel, boolean z3, int i6, boolean z4, com.oplus.systemui.plugins.shared.template.component.model.r rVar) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        Intrinsics.checkNotNullParameter(trackerIconPosition, "trackerIconPosition");
        Intrinsics.checkNotNullParameter(multiLightModel, "multiLightModel");
        this.a = parts;
        this.b = i;
        this.c = i2;
        this.d = drawable;
        this.e = z;
        this.f = i3;
        this.g = progressSegments;
        this.h = progressPoints;
        this.i = trackerIconPosition;
        this.j = i4;
        this.k = i5;
        this.l = z2;
        this.m = multiLightModel;
        this.n = z3;
        this.o = i6;
        this.p = z4;
        this.q = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.areEqual(this.a, sVar.a) && this.b == sVar.b && this.c == sVar.c && Intrinsics.areEqual(this.d, sVar.d) && this.e == sVar.e && this.f == sVar.f && Intrinsics.areEqual(this.g, sVar.g) && Intrinsics.areEqual(this.h, sVar.h) && this.i == sVar.i && this.j == sVar.j && this.k == sVar.k && this.l == sVar.l && Intrinsics.areEqual(this.m, sVar.m) && this.n == sVar.n && this.o == sVar.o && this.p == sVar.p && Intrinsics.areEqual(this.q, sVar.q);
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31);
        Drawable drawable = this.d;
        int iD = com.heytap.log.a.d(com.heytap.log.a.c(this.o, com.heytap.log.a.d((this.m.hashCode() + com.heytap.log.a.d(com.heytap.log.a.c(this.k, com.heytap.log.a.c(this.j, (this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + com.heytap.log.a.c(this.f, com.heytap.log.a.d((iC + (drawable == null ? 0 : drawable.hashCode())) * 31, 31, this.e), 31)) * 31)) * 31)) * 31, 31), 31), 31, this.l)) * 31, 31, this.n), 31), 31, this.p);
        com.oplus.systemui.plugins.shared.template.component.model.r rVar = this.q;
        return iD + (rVar != null ? rVar.hashCode() : 0);
    }

    public final String toString() {
        return "ProgressBarDataModel(parts=" + this.a + ", progress=" + this.b + ", progressMax=" + this.c + ", trackerIcon=" + this.d + ", isStyleByProgress=" + this.e + ", indeterminateColor=" + this.f + ", progressSegments=" + this.g + ", progressPoints=" + this.h + ", trackerIconPosition=" + this.i + ", progressSize=" + this.j + ", segSpace=" + this.k + ", hasNodes=" + this.l + ", multiLightModel=" + this.m + ", conicLightEnabled=" + this.n + ", progressLightColor=" + this.o + ", useCardProgressLayout=" + this.p + ", progressLabelText=" + this.q + ")";
    }
}
