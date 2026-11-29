package com.oplus.systemui.plugins.shared.data.media.model;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Bitmap a;
    public final C0844a b;

    public b(Bitmap processedBitmap, C0844a colors) {
        Intrinsics.checkNotNullParameter(processedBitmap, "processedBitmap");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.a = processedBitmap;
        this.b = colors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.areEqual(this.b, bVar.b)) {
            return Intrinsics.areEqual(this.a, bVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ArtworkProcessResult(processedBitmap=" + this.a + ", colors=" + this.b + ")";
    }
}
