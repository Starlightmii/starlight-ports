package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.view.animation.BaseInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0793b {
    public final BaseInterpolator a;
    public final long b;
    public final long c;

    public C0793b(BaseInterpolator interpolator, long j, long j2) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.a = interpolator;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0793b)) {
            return false;
        }
        C0793b c0793b = (C0793b) obj;
        return Intrinsics.areEqual(this.a, c0793b.a) && this.b == c0793b.b && this.c == c0793b.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0517rj.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnimatorProperties(interpolator=" + this.a + ", duration=" + this.b + ", delay=" + this.c + ")";
    }
}
