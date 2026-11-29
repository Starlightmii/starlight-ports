package com.oplus.systemui.plugins.shared.template.section.model.media;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements f {
    public final Drawable a;
    public final int b;
    public final int c;
    public final int d;

    public d(Drawable drawable, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a = drawable;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.model.media.a
    public final Drawable a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.a, dVar.a) && this.b == dVar.b && this.c == dVar.c && this.d == dVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "GradientColor(drawable=" + this.a + ", startColor=" + this.b + ", endColor=" + this.c + ", maskColor=" + this.d + ")";
    }
}
