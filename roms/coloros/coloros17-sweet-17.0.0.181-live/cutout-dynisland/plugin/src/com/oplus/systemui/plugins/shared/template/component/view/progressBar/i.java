package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public final float a;
    public final float b;
    public final float c;
    public final Paint.Align d;
    public final int e;

    public i(float f, float f2, float f3, Paint.Align textAlign, int i) {
        Intrinsics.checkNotNullParameter(textAlign, "textAlign");
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = textAlign;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.a, iVar.a) == 0 && Float.compare(this.b, iVar.b) == 0 && Float.compare(this.c, iVar.c) == 0 && this.d == iVar.d && this.e == iVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((this.d.hashCode() + com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelBounds(startX=");
        sb.append(this.a);
        sb.append(", endX=");
        sb.append(this.b);
        sb.append(", textX=");
        sb.append(this.c);
        sb.append(", textAlign=");
        sb.append(this.d);
        sb.append(", gravity=");
        return com.heytap.log.a.i(sb, this.e, ")");
    }
}
