package com.oplus.systemui.plugins.shared.data.media.model;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class A {
    public final Drawable a;
    public final Bitmap b;
    public final i c;
    public final h d;
    public final b e;

    public /* synthetic */ A(Drawable drawable, Bitmap bitmap) {
        this(drawable, bitmap, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a = (A) obj;
        if (Intrinsics.areEqual(this.c, a.c) && Intrinsics.areEqual(this.d, a.d) && Intrinsics.areEqual(this.e, a.e) && Intrinsics.areEqual(this.a, a.a)) {
            return Intrinsics.areEqual(this.b, a.b);
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.a;
        int iHashCode = (drawable != null ? drawable.hashCode() : 0) * 31;
        Bitmap bitmap = this.b;
        int iHashCode2 = (iHashCode + (bitmap != null ? bitmap.hashCode() : 0)) * 31;
        i iVar = this.c;
        int iHashCode3 = (iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        h hVar = this.d;
        int iHashCode4 = (iHashCode3 + (hVar != null ? hVar.hashCode() : 0)) * 31;
        b bVar = this.e;
        return iHashCode4 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "StaticIcon(drawable=" + this.a + ", bitmap=" + this.b + ", iconModelForMini=" + this.c + ", iconModelForCard=" + this.d + ", artResult=" + this.e + ")";
    }

    public A(Drawable drawable, Bitmap bitmap, i iVar, h hVar, b bVar) {
        this.a = drawable;
        this.b = bitmap;
        this.c = iVar;
        this.d = hVar;
        this.e = bVar;
    }
}
