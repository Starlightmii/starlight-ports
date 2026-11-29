package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0806o {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;

    public C0806o(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }

    public static C0806o b(C0806o c0806o, float f, int i) {
        return new C0806o((i & 1) != 0 ? c0806o.a : 1.0f, 1.0f, f, (i & 8) != 0 ? c0806o.d : 0.0f, c0806o.e);
    }

    public final void a(View capsuleContentView) {
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        capsuleContentView.setAlpha(this.a);
        capsuleContentView.setScaleX(this.b);
        capsuleContentView.setScaleY(this.b);
        capsuleContentView.setTranslationX(this.c);
        capsuleContentView.setTranslationY(this.d);
        if (com.oplus.systemui.plugins.common.util.a.a()) {
            capsuleContentView.setTag(R.id.tag_blur_radius, Float.valueOf(this.e));
            float f = this.e;
            capsuleContentView.setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
        }
    }

    public final void c(View capsuleContentView) {
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.a = capsuleContentView.getAlpha();
        this.b = capsuleContentView.getScaleX();
        this.c = capsuleContentView.getTranslationX();
        this.d = capsuleContentView.getTranslationY();
        Object tag = capsuleContentView.getTag(R.id.tag_blur_radius);
        Float f = tag instanceof Float ? (Float) tag : null;
        this.e = f != null ? f.floatValue() : 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0806o)) {
            return false;
        }
        C0806o c0806o = (C0806o) obj;
        return Float.compare(this.a, c0806o.a) == 0 && Float.compare(this.b, c0806o.b) == 0 && Float.compare(this.c, c0806o.c) == 0 && Float.compare(this.d, c0806o.d) == 0 && Float.compare(this.e, c0806o.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        StringBuilder sb = new StringBuilder("CapsuleContentViewState(alpha=");
        sb.append(f);
        sb.append(", scale=");
        sb.append(f2);
        sb.append(", translationX=");
        com.heytap.log.a.w(sb, f3, ", translationY=", f4, ", blurRadius=");
        sb.append(f5);
        sb.append(")");
        return sb.toString();
    }
}
