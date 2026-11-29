package com.oplus.systemui.plugins.shared.data.model;

import android.graphics.Bitmap;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final InterfaceC0856l a;
    public final int b;
    public final int c;
    public final Bitmap d;
    public final String e;
    public final Map f;
    public final Pair g;
    public final int h;
    public final List i;

    public b(InterfaceC0856l backgroundColor, int i, int i2, Bitmap bitmap, Map sectionsTemplateData, Pair pair, ArrayList arrayList, int i3) {
        backgroundColor = (i3 & 1) != 0 ? new C0854j(0) : backgroundColor;
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        bitmap = (i3 & 8) != 0 ? null : bitmap;
        pair = (i3 & 64) != 0 ? null : pair;
        int i4 = (i3 & 128) != 0 ? 16 : 0;
        List multiLight = arrayList;
        multiLight = (i3 & 256) != 0 ? EmptyList.b : multiLight;
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter("", "contentDescription");
        Intrinsics.checkNotNullParameter(sectionsTemplateData, "sectionsTemplateData");
        Intrinsics.checkNotNullParameter(multiLight, "multiLight");
        this.a = backgroundColor;
        this.b = i;
        this.c = i2;
        this.d = bitmap;
        this.e = "";
        this.f = sectionsTemplateData;
        this.g = pair;
        this.h = i4;
        this.i = multiLight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && this.h == bVar.h && Intrinsics.areEqual(this.i, bVar.i);
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31);
        Bitmap bitmap = this.d;
        int iHashCode = (this.f.hashCode() + AbstractC0517rj.b((iC + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.e)) * 31;
        Pair pair = this.g;
        return this.i.hashCode() + com.heytap.log.a.c(this.h, (iHashCode + (pair != null ? pair.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "Item(backgroundColor=" + this.a + ", padding=" + this.b + ", primaryColor=" + this.c + ", bubbleIcon=" + this.d + ", contentDescription=" + this.e + ", sectionsTemplateData=" + this.f + ", intent=" + this.g + ", pagePadding=" + this.h + ", multiLight=" + this.i + ")";
    }
}
