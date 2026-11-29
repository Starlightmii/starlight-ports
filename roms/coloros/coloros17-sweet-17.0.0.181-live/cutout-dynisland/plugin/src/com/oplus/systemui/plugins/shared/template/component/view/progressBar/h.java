package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final int f;
    public final float g;
    public final int h;
    public final float i;
    public final int j;
    public final int k;
    public final int l;
    public final ArrayList m;
    public final ArrayList n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public final float s;
    public final List t;
    public final ArrayList u;
    public final float v;
    public final boolean w;
    public final boolean x;
    public final int y;

    public h(int i, int i2, int i3, float f, float f2, int i4, float f3, int i5, float f4, int i6, int i7, int i8, ArrayList progressPoints, ArrayList progressSegments, int i9, boolean z, boolean z2, int i10, float f5, List finalDrawableParts, ArrayList progressDrawableParts, float f6, boolean z3, boolean z4, int i11) {
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
        Intrinsics.checkNotNullParameter(finalDrawableParts, "finalDrawableParts");
        Intrinsics.checkNotNullParameter(progressDrawableParts, "progressDrawableParts");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = f2;
        this.f = i4;
        this.g = f3;
        this.h = i5;
        this.i = f4;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = progressPoints;
        this.n = progressSegments;
        this.o = i9;
        this.p = z;
        this.q = z2;
        this.r = i10;
        this.s = f5;
        this.t = finalDrawableParts;
        this.u = progressDrawableParts;
        this.v = f6;
        this.w = z3;
        this.x = z4;
        this.y = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b && this.c == hVar.c && Float.compare(this.d, hVar.d) == 0 && Float.compare(this.e, hVar.e) == 0 && this.f == hVar.f && Float.compare(this.g, hVar.g) == 0 && this.h == hVar.h && Float.compare(this.i, hVar.i) == 0 && this.j == hVar.j && this.k == hVar.k && this.l == hVar.l && Intrinsics.areEqual(this.m, hVar.m) && Intrinsics.areEqual(this.n, hVar.n) && this.o == hVar.o && this.p == hVar.p && this.q == hVar.q && this.r == hVar.r && Float.compare(this.s, hVar.s) == 0 && Intrinsics.areEqual(this.t, hVar.t) && Intrinsics.areEqual(this.u, hVar.u) && Float.compare(this.v, hVar.v) == 0 && this.w == hVar.w && this.x == hVar.x && this.y == hVar.y;
    }

    public final int hashCode() {
        return Integer.hashCode(this.y) + com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.b(this.v, (this.u.hashCode() + ((this.t.hashCode() + com.heytap.log.a.b(this.s, com.heytap.log.a.c(this.r, com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.c(this.o, (this.n.hashCode() + ((this.m.hashCode() + com.heytap.log.a.c(this.l, com.heytap.log.a.c(this.k, com.heytap.log.a.c(this.j, com.heytap.log.a.b(this.i, com.heytap.log.a.c(this.h, com.heytap.log.a.b(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31, 31), 31, this.p), 31, this.q), 31), 31)) * 31)) * 31, 31), 31, this.w), 31, this.x);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarDrawState(measuredWidth=");
        sb.append(this.a);
        sb.append(", measuredHeight=");
        sb.append(this.b);
        sb.append(", layoutDirection=");
        sb.append(this.c);
        sb.append(", drawStartX=");
        sb.append(this.d);
        sb.append(", drawEndX=");
        sb.append(this.e);
        sb.append(", drawWidth=");
        sb.append(this.f);
        sb.append(", bandTopOffset=");
        sb.append(this.g);
        sb.append(", bandHeight=");
        sb.append(this.h);
        sb.append(", bandCenterY=");
        sb.append(this.i);
        sb.append(", segmentHeight=");
        sb.append(this.j);
        sb.append(", progress=");
        sb.append(this.k);
        sb.append(", progressMax=");
        sb.append(this.l);
        sb.append(", progressPoints=");
        sb.append(this.m);
        sb.append(", progressSegments=");
        sb.append(this.n);
        sb.append(", segSpace=");
        sb.append(this.o);
        sb.append(", hasNodes=");
        sb.append(this.p);
        sb.append(", isStyleByProgress=");
        sb.append(this.q);
        sb.append(", indeterminateColor=");
        sb.append(this.r);
        sb.append(", gxValue=");
        sb.append(this.s);
        sb.append(", finalDrawableParts=");
        sb.append(this.t);
        sb.append(", progressDrawableParts=");
        sb.append(this.u);
        sb.append(", middleNodeFillFraction=");
        sb.append(this.v);
        sb.append(", middleNodeFillComplete=");
        sb.append(this.w);
        sb.append(", middleNodeFillIsEndNode=");
        sb.append(this.x);
        sb.append(", middleNodeFillTargetPosition=");
        return com.heytap.log.a.i(sb, this.y, ")");
    }
}
