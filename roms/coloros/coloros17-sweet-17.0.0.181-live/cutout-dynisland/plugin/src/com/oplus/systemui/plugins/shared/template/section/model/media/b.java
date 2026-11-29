package com.oplus.systemui.plugins.shared.template.section.model.media;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public final Drawable a;
    public final Bitmap b;
    public final int c;

    public b(Drawable drawable, Bitmap artBp, int i) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(artBp, "artBp");
        this.a = drawable;
        this.b = artBp;
        this.c = i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.model.media.a
    public final Drawable a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtFullScreen(drawable=");
        sb.append(this.a);
        sb.append(", artBp=");
        sb.append(this.b);
        sb.append(", maskColor=");
        return com.heytap.log.a.i(sb, this.c, ")");
    }
}
