package com.oplus.systemui.plugins.shared.template.component.light;

import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final int a;
    public final int b;
    public final PositionEnum c;
    public final float d;
    public final float e;

    public c(int i, int i2, PositionEnum pos, float f, float f2) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.a = i;
        this.b = i2;
        this.c = pos;
        this.d = f;
        this.e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && Float.compare(this.d, cVar.d) == 0 && Float.compare(this.e, cVar.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + com.heytap.log.a.b(this.d, (this.c.hashCode() + com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "CircleAnimConfig(repeat=" + this.a + ", color=" + this.b + ", pos=" + this.c + ", posX=" + this.d + ", posY=" + this.e + ")";
    }
}
