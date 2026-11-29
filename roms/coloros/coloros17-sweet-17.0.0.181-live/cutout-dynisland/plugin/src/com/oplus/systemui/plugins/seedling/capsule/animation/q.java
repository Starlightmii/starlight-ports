package com.oplus.systemui.plugins.seedling.capsule.animation;

import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public q(float f, float f2, float f3, float f4, int i, int i2, int i3, int i4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static q b(q qVar, int i, int i2, int i3, int i4, int i5) {
        float f = qVar.a;
        float f2 = qVar.b;
        float f3 = qVar.c;
        float f4 = qVar.d;
        if ((i5 & 16) != 0) {
            i = qVar.e;
        }
        int i6 = i;
        if ((i5 & 32) != 0) {
            i2 = qVar.f;
        }
        int i7 = i2;
        if ((i5 & 64) != 0) {
            i3 = qVar.g;
        }
        int i8 = i3;
        if ((i5 & 128) != 0) {
            i4 = qVar.h;
        }
        return new q(f, f2, f3, f4, i6, i7, i8, i4);
    }

    public final void a(CapsuleView capsuleView) {
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        capsuleView.setAlpha(this.a);
        float f = this.b;
        capsuleView.setScaleX(f);
        capsuleView.setScaleY(f);
        capsuleView.setTranslationX(this.c);
        capsuleView.setTranslationY(this.d);
        capsuleView.setLeftTopRightBottom(this.e, this.f, this.g, this.h);
    }

    public final int c() {
        return this.h - this.f;
    }

    public final int d() {
        return this.g - this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.a, qVar.a) == 0 && Float.compare(this.b, qVar.b) == 0 && Float.compare(this.c, qVar.c) == 0 && Float.compare(this.d, qVar.d) == 0 && this.e == qVar.e && this.f == qVar.f && this.g == qVar.g && this.h == qVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.c(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapsuleViewState(alpha=");
        sb.append(this.a);
        sb.append(", scale=");
        sb.append(this.b);
        sb.append(", translationX=");
        sb.append(this.c);
        sb.append(", translationY=");
        sb.append(this.d);
        sb.append(", left=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", right=");
        sb.append(this.g);
        sb.append(", bottom=");
        return com.heytap.log.a.i(sb, this.h, ")");
    }
}
