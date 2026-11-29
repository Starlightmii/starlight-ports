package com.oplus.systemui.plugins.shared.template.section.model.media;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {
    public final Drawable a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public c(Drawable drawable, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a = drawable;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.model.media.a
    public final Drawable a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.a, cVar.a) && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + com.heytap.log.a.c(this.e, com.heytap.log.a.c(this.d, com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlowLight(drawable=");
        sb.append(this.a);
        sb.append(", flowColor1=");
        sb.append(this.b);
        sb.append(", flowColor2=");
        sb.append(this.c);
        sb.append(", flowColor3=");
        sb.append(this.d);
        sb.append(", flowColor4=");
        sb.append(this.e);
        sb.append(", bgColor=");
        return com.heytap.log.a.i(sb, this.f, ")");
    }
}
