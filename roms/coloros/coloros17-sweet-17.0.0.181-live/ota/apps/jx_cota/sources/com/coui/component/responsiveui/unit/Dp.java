package com.coui.component.responsiveui.unit;

import android.content.Context;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class Dp {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4174a;

    public static final class Companion {
        public Companion(f fVar) {
        }

        public final Dp pixel2Dp(Context context, int i7) {
            i.e(context, "context");
            return DpKt.pixel2Dp(i7, context);
        }
    }

    public Dp(float f2) {
        this.f4174a = f2;
    }

    public final int compareTo(Dp dp) {
        i.e(dp, "other");
        return Float.compare(this.f4174a, dp.f4174a);
    }

    public final Dp div(Dp dp) {
        i.e(dp, "other");
        return new Dp(this.f4174a / dp.f4174a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Dp.class == obj.getClass() && Float.compare(this.f4174a, ((Dp) obj).f4174a) == 0;
    }

    public final float getValue() {
        return this.f4174a;
    }

    public int hashCode() {
        return Float.hashCode(this.f4174a);
    }

    public final Dp minus(Dp dp) {
        i.e(dp, "other");
        return new Dp(this.f4174a - dp.f4174a);
    }

    public final Dp plus(Dp dp) {
        i.e(dp, "other");
        return new Dp(this.f4174a + dp.f4174a);
    }

    public final float toPixel(Context context) {
        i.e(context, "context");
        return this.f4174a * context.getResources().getDisplayMetrics().density;
    }

    public String toString() {
        return this.f4174a + " dp";
    }
}
