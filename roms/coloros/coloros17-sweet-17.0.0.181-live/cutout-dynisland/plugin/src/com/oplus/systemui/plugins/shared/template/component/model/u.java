package com.oplus.systemui.plugins.shared.template.component.model;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class u {
    public final GradientModel$GradientType a;
    public final float b;
    public final ArrayList c;

    public u(GradientModel$GradientType gradientType, float f, ArrayList colors) {
        Intrinsics.checkNotNullParameter(gradientType, "gradientType");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.a = gradientType;
        this.b = f;
        this.c = colors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.a == uVar.a && Float.compare(this.b, uVar.b) == 0 && Intrinsics.areEqual(this.c, uVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + com.heytap.log.a.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GradientModel(gradientType=" + this.a + ", angle=" + this.b + ", colors=" + this.c + ")";
    }
}
