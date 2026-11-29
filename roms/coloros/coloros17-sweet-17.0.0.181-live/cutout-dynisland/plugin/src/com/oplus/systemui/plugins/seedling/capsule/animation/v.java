package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public float a;
    public float b;
    public float c;

    public v(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public static v b(v vVar, float f, int i) {
        return new v((i & 1) != 0 ? vVar.a : 1.0f, f, vVar.c);
    }

    public final void a(ImageView cmView) {
        Intrinsics.checkNotNullParameter(cmView, "cmView");
        cmView.setAlpha(this.a);
        cmView.setTranslationX(this.b);
        cmView.setTranslationY(this.c);
    }

    public final void c(ImageView cmView) {
        Intrinsics.checkNotNullParameter(cmView, "cmView");
        this.a = cmView.getAlpha();
        this.b = cmView.getTranslationX();
        this.c = cmView.getTranslationY();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.a, vVar.a) == 0 && Float.compare(this.b, vVar.b) == 0 && Float.compare(this.c, vVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "CmState(alpha=" + this.a + ", translationX=" + this.b + ", translationY=" + this.c + ")";
    }
}
