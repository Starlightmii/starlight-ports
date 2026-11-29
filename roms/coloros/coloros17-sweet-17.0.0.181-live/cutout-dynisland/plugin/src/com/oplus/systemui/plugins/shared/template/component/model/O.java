package com.oplus.systemui.plugins.shared.template.component.model;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class O implements v {
    public final H a;
    public final ProgressModel$TrackPosition b;
    public final ArrayList c;
    public final ArrayList d;
    public final int e;
    public final int f;
    public final w g;
    public final boolean h;
    public final boolean i;
    public final ArrayList j;
    public final int k;
    public final String l;

    public O(H h, ProgressModel$TrackPosition trackPosition, ArrayList segments, ArrayList points, int i, int i2, w wVar, boolean z, boolean z2, ArrayList multiLightModel, int i3, String desc) {
        Intrinsics.checkNotNullParameter(trackPosition, "trackPosition");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(multiLightModel, "multiLightModel");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = h;
        this.b = trackPosition;
        this.c = segments;
        this.d = points;
        this.e = i;
        this.f = i2;
        this.g = wVar;
        this.h = z;
        this.i = z2;
        this.j = multiLightModel;
        this.k = i3;
        this.l = desc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o = (O) obj;
        return Intrinsics.areEqual(this.a, o.a) && this.b == o.b && Intrinsics.areEqual(this.c, o.c) && Intrinsics.areEqual(this.d, o.d) && this.e == o.e && this.f == o.f && Intrinsics.areEqual(this.g, o.g) && this.h == o.h && this.i == o.i && Intrinsics.areEqual(this.j, o.j) && this.k == o.k && Intrinsics.areEqual(this.l, o.l);
    }

    public final int hashCode() {
        H h = this.a;
        int iC = com.heytap.log.a.c(this.f, com.heytap.log.a.c(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((h == null ? 0 : h.hashCode()) * 31)) * 31)) * 31)) * 31, 31), 31);
        w wVar = this.g;
        return this.l.hashCode() + com.heytap.log.a.c(this.k, (this.j.hashCode() + com.heytap.log.a.d(com.heytap.log.a.d((iC + (wVar != null ? wVar.hashCode() : 0)) * 31, 31, this.h), 31, this.i)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressModel(trackerIcon=");
        sb.append(this.a);
        sb.append(", trackPosition=");
        sb.append(this.b);
        sb.append(", segments=");
        sb.append(this.c);
        sb.append(", points=");
        sb.append(this.d);
        sb.append(", progress=");
        sb.append(this.e);
        sb.append(", progressSize=");
        sb.append(this.f);
        sb.append(", labelText=");
        sb.append(this.g);
        sb.append(", isStyleByProgress=");
        sb.append(this.h);
        sb.append(", ignoredStyle=");
        sb.append(this.i);
        sb.append(", multiLightModel=");
        sb.append(this.j);
        sb.append(", segSpace=");
        sb.append(this.k);
        sb.append(", desc=");
        return com.heytap.log.a.j(sb, this.l, ")");
    }
}
