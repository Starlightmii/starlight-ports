package com.oplus.systemui.plugins.shared.data.media.model;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {
    public final Bitmap a;
    public final Integer b;

    public h(Bitmap bitmap, Integer num) {
        this.a = bitmap;
        this.b = num;
    }

    @Override // com.oplus.systemui.plugins.shared.data.media.model.i
    public final Bitmap a() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.shared.data.media.model.i
    public final Integer b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!Intrinsics.areEqual(this.b, hVar.b)) {
            return false;
        }
        return Intrinsics.areEqual(this.a, hVar.a);
    }

    public final int hashCode() {
        Integer num = this.b;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Bitmap bitmap = this.a;
        return iIntValue + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        return "NormalIcon(icon=" + this.a + ", primaryColor=" + this.b + ")";
    }
}
