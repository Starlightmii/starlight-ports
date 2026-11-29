package com.oplus.systemui.plugins.shared.data.media.model;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {
    public final Bitmap a;
    public final int b;
    public final Integer c;

    public g(Bitmap bitmap, int i, Integer num) {
        this.a = bitmap;
        this.b = i;
        this.c = num;
    }

    @Override // com.oplus.systemui.plugins.shared.data.media.model.i
    public final Bitmap a() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.shared.data.media.model.i
    public final Integer b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.b != gVar.b) {
            return false;
        }
        if (!Intrinsics.areEqual(this.c, gVar.c)) {
            return false;
        }
        return Intrinsics.areEqual(this.a, gVar.a);
    }

    public final int hashCode() {
        int i = this.b * 31;
        Integer num = this.c;
        int iIntValue = (i + (num != null ? num.intValue() : 0)) * 31;
        Bitmap bitmap = this.a;
        return iIntValue + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        return "ContrastIcon(icon=" + this.a + ", backgroundColor=" + this.b + ", primaryColor=" + this.c + ")";
    }
}
