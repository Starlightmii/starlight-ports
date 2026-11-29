package com.oplus.systemui.plugins.shared.template.component.model;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements v {
    public final DividerType a;
    public final Drawable b;
    public final Integer c;
    public final Integer d;
    public final O e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final Float j;
    public final float k;
    public final float l;
    public final String m;
    public final ListBuilder n;
    public final DividerLabelsLayout o;

    public t(DividerType type, Drawable drawable, Integer num, Integer num2, O o, float f, Float f2, String desc, ListBuilder labels, DividerLabelsLayout labelsArr) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(labelsArr, "labelsArr");
        this.a = type;
        this.b = drawable;
        this.c = num;
        this.d = num2;
        this.e = o;
        this.f = f;
        this.g = 1.0f;
        this.h = 4.0f;
        this.i = 2.0f;
        this.j = f2;
        this.k = 8.0f;
        this.l = 1.0f;
        this.m = desc;
        this.n = labels;
        this.o = labelsArr;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.a == tVar.a && Intrinsics.areEqual(this.b, tVar.b) && Intrinsics.areEqual(this.c, tVar.c) && Intrinsics.areEqual(this.d, tVar.d) && Intrinsics.areEqual(this.e, tVar.e) && Float.compare(this.f, tVar.f) == 0 && Float.compare(this.g, tVar.g) == 0 && Float.compare(this.h, tVar.h) == 0 && Float.compare(this.i, tVar.i) == 0 && Intrinsics.areEqual((Object) this.j, (Object) tVar.j) && Float.compare(this.k, tVar.k) == 0 && Float.compare(this.l, tVar.l) == 0 && Intrinsics.areEqual(this.m, tVar.m) && Intrinsics.areEqual(this.n, tVar.n) && this.o == tVar.o;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Drawable drawable = this.b;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        O o = this.e;
        int iB = com.heytap.log.a.b(this.i, com.heytap.log.a.b(this.h, com.heytap.log.a.b(this.g, com.heytap.log.a.b(this.f, (iHashCode4 + (o == null ? 0 : o.hashCode())) * 31, 31), 31), 31), 31);
        Float f = this.j;
        return this.o.hashCode() + ((this.n.hashCode() + AbstractC0517rj.b(com.heytap.log.a.b(this.l, com.heytap.log.a.b(this.k, (iB + (f != null ? f.hashCode() : 0)) * 31, 31), 31), 31, this.m)) * 31);
    }

    public final String toString() {
        return "DividerModel(type=" + this.a + ", res=" + this.b + ", dividerColorRes=" + this.c + ", bgColorRes=" + this.d + ", progressBar=" + this.e + ", sizeDp=" + this.f + ", heightDp=" + this.g + ", dashWidthDp=" + this.h + ", dashGapDp=" + this.i + ", dotDiameterDp=" + this.j + ", picMarginDp=" + this.k + ", sideLineHeightDp=" + this.l + ", desc=" + this.m + ", labels=" + this.n + ", labelsArr=" + this.o + ")";
    }
}
