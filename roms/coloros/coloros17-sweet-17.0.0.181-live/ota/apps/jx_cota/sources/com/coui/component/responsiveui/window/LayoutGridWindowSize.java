package com.coui.component.responsiveui.window;

import android.content.Context;
import com.coui.component.responsiveui.unit.Dp;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutGridWindowSize {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4178b;

    public LayoutGridWindowSize(int i7, int i10) {
        this.f4177a = i7;
        this.f4178b = i10;
    }

    public static /* synthetic */ LayoutGridWindowSize copy$default(LayoutGridWindowSize layoutGridWindowSize, int i7, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = layoutGridWindowSize.f4177a;
        }
        if ((i11 & 2) != 0) {
            i10 = layoutGridWindowSize.f4178b;
        }
        return layoutGridWindowSize.copy(i7, i10);
    }

    public final int component1() {
        return this.f4177a;
    }

    public final int component2() {
        return this.f4178b;
    }

    public final LayoutGridWindowSize copy(int i7, int i10) {
        return new LayoutGridWindowSize(i7, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LayoutGridWindowSize.class == obj.getClass()) {
            LayoutGridWindowSize layoutGridWindowSize = (LayoutGridWindowSize) obj;
            if (this.f4177a == layoutGridWindowSize.f4177a && this.f4178b == layoutGridWindowSize.f4178b) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.f4178b;
    }

    public final int getWidth() {
        return this.f4177a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f4178b) + (Integer.hashCode(this.f4177a) * 31);
    }

    public final void setHeight(int i7) {
        this.f4178b = i7;
    }

    public final void setWidth(int i7) {
        this.f4177a = i7;
    }

    public String toString() {
        return "(width = " + this.f4177a + ", height = " + this.f4178b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LayoutGridWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        this(layoutGridWindowSize.f4177a, layoutGridWindowSize.f4178b);
        i.e(layoutGridWindowSize, "windowSize");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LayoutGridWindowSize(Context context, Dp dp, Dp dp2) {
        this((int) dp.toPixel(context), (int) dp2.toPixel(context));
        i.e(context, "context");
        i.e(dp, "width");
        i.e(dp2, "height");
    }
}
