package com.oplus.systemui.plugins.seedling.base;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.oplus.systemui.livealert.classic.origin.n;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public final ViewGroup a;
    public boolean b;
    public final n c;
    public final Context d;
    public final Context e;
    public int f;
    public int g;
    public int h;
    public DisplayCutout i;
    public RectF j;
    public final Rect k;
    public final Rect l;
    public int m;
    public int n;
    public final i o;
    public final j p;
    public final h q;

    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.systemui.plugins.seedling.base.h] */
    public k(Context pluginContext, Context sysUiContext, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.c = new n(3, this);
        this.a = containerView;
        this.d = pluginContext;
        this.e = sysUiContext;
        this.f = -1;
        this.g = -1;
        this.j = new RectF();
        this.k = new Rect();
        this.l = new Rect();
        this.m = com.oplus.systemui.plugins.seedling.util.c.g(pluginContext);
        this.o = new i(this);
        this.p = new j(this);
        this.q = new View.OnApplyWindowInsetsListener() { // from class: com.oplus.systemui.plugins.seedling.base.h
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                Intrinsics.checkNotNullParameter(view, "<unused var>");
                Intrinsics.checkNotNullParameter(insets, "insets");
                k kVar = this.a;
                if (kVar.i()) {
                    kVar.a();
                }
                return insets;
            }
        };
    }

    public final void a() {
        String str;
        int i;
        Context context = this.d;
        this.m = com.oplus.systemui.plugins.seedling.util.c.g(context);
        boolean zIsEmpty = this.j.isEmpty();
        int i2 = 3;
        if (!zIsEmpty) {
            zIsEmpty = context.getResources().getConfiguration().orientation == 2 && ((i = this.g) == 1 || i == 3);
        }
        boolean z = com.oplus.systemui.plugins.seedling.util.f.a;
        Rect rect = this.l;
        Rect rect2 = this.k;
        if (z) {
            o.d("CapsuleCard", "ContainerViewController", "FeatureUtil.isDewDropScreen, holerect:" + this.j, null, 8);
            this.j.top = 0.0f;
            this.m = com.oplus.systemui.plugins.seedling.util.c.g(context);
            context.getResources().getDimensionPixelSize(R.dimen.default_hole_width);
            rect2.set(((int) Math.ceil(this.j.left)) - 15, (int) Math.ceil(this.j.top), ((int) Math.floor(this.j.right)) + 15, (int) Math.floor(this.j.bottom));
            int iC = c(this.m);
            int i3 = this.m;
            if (iC > i3) {
                iC = i3;
            }
            rect.set((this.n - rect2.width()) / 2, 0, (rect2.width() + this.n) / 2, iC);
            if (this.m < rect2.height() || this.m < rect.height()) {
                int i4 = this.m;
                int iHeight = rect2.height();
                int iHeight2 = rect.height();
                StringBuilder sbN = com.heytap.log.a.n("calculatePositionWithDewDropHole()! ", i4, iHeight, " ", " ");
                sbN.append(iHeight2);
                str = "ContainerViewController";
                o.B("CapsuleCard", str, sbN.toString(), 8);
            } else {
                str = "ContainerViewController";
            }
        } else {
            str = "ContainerViewController";
            if (zIsEmpty) {
                this.m = com.oplus.systemui.plugins.seedling.util.c.g(context);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.default_hole_width);
                int i5 = this.n;
                int i6 = this.m;
                rect2.set((i5 - dimensionPixelSize) / 2, (i6 - dimensionPixelSize) / 2, (i5 + dimensionPixelSize) / 2, (i6 + dimensionPixelSize) / 2);
                int iB = b(this.m, rect2.height());
                rect.set((this.n - rect2.width()) / 2, (this.m - iB) / 2, (rect2.width() + this.n) / 2, (this.m + iB) / 2);
                if (this.m < rect2.height() || this.m < rect.height()) {
                    int i7 = this.m;
                    int iHeight3 = rect2.height();
                    int iHeight4 = rect.height();
                    StringBuilder sbN2 = com.heytap.log.a.n("calculatePositionWithNoHole: config is error! ", i7, iHeight3, " ", " ");
                    sbN2.append(iHeight4);
                    o.B("CapsuleCard", str, sbN2.toString(), 8);
                }
            } else {
                if (this.i != null) {
                    Context context2 = this.e;
                    Display display = context2.getDisplay();
                    if (display == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    DisplayCutout cutout = display.getCutout();
                    if (cutout != null) {
                        Rect boundingRectTop = cutout.getBoundingRectTop();
                        Intrinsics.checkNotNullExpressionValue(boundingRectTop, "getBoundingRectTop(...)");
                        Point point = new Point();
                        Display display2 = context2.getDisplay();
                        if (display2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        display2.getRealSize(point);
                        if (boundingRectTop.left <= 0 || boundingRectTop.right >= point.x) {
                        }
                    }
                    this.m = com.oplus.systemui.plugins.seedling.util.c.g(context);
                    rect2.set((int) Math.ceil(this.j.left), (int) Math.ceil(this.j.top), (int) Math.floor(this.j.right), (int) Math.floor(this.j.bottom));
                    int iB2 = b(this.m, rect2.height());
                    float f = iB2 / 2.0f;
                    int iZ = AbstractC0594uc.z(rect2.centerY() - f);
                    int iZ2 = AbstractC0594uc.z(rect2.centerY() + f);
                    if (iZ < 3) {
                        iZ2 = iB2 + 3;
                    } else {
                        int i8 = this.m;
                        if (iZ2 > i8) {
                            iZ2 = i8;
                            i2 = i8 - iB2;
                        } else {
                            i2 = iZ;
                        }
                    }
                    rect.set((this.n - rect2.width()) / 2, i2, (rect2.width() + this.n) / 2, iZ2);
                    if (this.m < rect2.height() || this.m < rect.height()) {
                        int i9 = this.m;
                        int iHeight5 = rect2.height();
                        int iHeight6 = rect.height();
                        StringBuilder sbN3 = com.heytap.log.a.n("calculatePositionWithCenterHole: config is error! ", i9, iHeight5, " ", " ");
                        sbN3.append(iHeight6);
                        o.B("CapsuleCard", str, sbN3.toString(), 8);
                    }
                }
                this.m = com.oplus.systemui.plugins.seedling.util.c.g(context);
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.default_hole_width);
                int iB3 = b(this.m, dimensionPixelSize2);
                float f2 = iB3 / 2.0f;
                int iCenterY = (int) (this.j.centerY() - f2);
                int iCenterY2 = (int) (this.j.centerY() + f2);
                if (iCenterY < 3) {
                    iCenterY2 = iB3 + 3;
                } else {
                    int i10 = this.m;
                    if (iCenterY2 > i10) {
                        iCenterY2 = i10;
                        i2 = i10 - iB3;
                    } else {
                        i2 = iCenterY;
                    }
                }
                int i11 = this.n;
                rect.set((i11 - dimensionPixelSize2) / 2, i2, (i11 + dimensionPixelSize2) / 2, iCenterY2);
                int i12 = dimensionPixelSize2 / 2;
                rect2.set((this.n - dimensionPixelSize2) / 2, rect.centerY() - i12, (this.n + dimensionPixelSize2) / 2, rect.centerY() + i12);
                if (this.m < rect2.height() || this.m < rect.height()) {
                    int i13 = this.m;
                    int iHeight7 = rect2.height();
                    int iHeight8 = rect.height();
                    StringBuilder sbN4 = com.heytap.log.a.n("calculatePositionWithSideHole: config is error! ", i13, iHeight7, " ", " ");
                    sbN4.append(iHeight8);
                    o.B("CapsuleCard", str, sbN4.toString(), 8);
                }
            }
        }
        o.d("CapsuleCard", str, "calculatePosition: " + this.m + " " + rect2 + " " + rect, null, 8);
        f(this.m, rect2, rect);
    }

    public final int b(int i, int i2) {
        int dimensionPixelOffset = this.d.getResources().getDimensionPixelOffset(R.dimen.capsule_hole_safe_height_gap) + i2;
        int i3 = i - 3;
        if (i3 < dimensionPixelOffset) {
            i3 = dimensionPixelOffset;
        }
        int iC = c(i);
        if (iC >= dimensionPixelOffset) {
            dimensionPixelOffset = iC;
        }
        return dimensionPixelOffset > i3 ? i3 : dimensionPixelOffset;
    }

    public final int c(int i) {
        boolean zBooleanValue = ((Boolean) com.oplus.systemui.plugins.common.config.a.j.getValue()).booleanValue();
        Context context = this.d;
        if (zBooleanValue) {
            return context.getResources().getDimensionPixelSize(R.dimen.capsule_layout_max_height_high);
        }
        return i > context.getResources().getDimensionPixelSize(R.dimen.status_bar_height_slop) ? context.getResources().getDimensionPixelSize(R.dimen.capsule_layout_max_height) : context.getResources().getDimensionPixelSize(R.dimen.capsule_layout_max_height_small);
    }

    public final void d() {
        if (this.b) {
            return;
        }
        e();
        this.b = true;
        n nVar = this.c;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null && viewGroup.isAttachedToWindow()) {
            nVar.onViewAttachedToWindow(viewGroup);
        }
        if (viewGroup != null) {
            viewGroup.addOnAttachStateChangeListener(nVar);
        }
    }

    public void e() {
    }

    public void f(int i, Rect holeRect, Rect seedlingRect) {
        Intrinsics.checkNotNullParameter(holeRect, "holeRect");
        Intrinsics.checkNotNullParameter(seedlingRect, "seedlingRect");
    }

    public void g() {
        ((l) l.b.getValue()).addCallback(this.p);
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(this.o);
        this.a.setOnApplyWindowInsetsListener(this.q);
        if (i()) {
            a();
        }
    }

    public void h() {
        ((l) l.b.getValue()).removeCallback(this.p);
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(this.o);
        this.a.setOnApplyWindowInsetsListener(null);
    }

    public final boolean i() {
        boolean z;
        Context context = this.e;
        int i = context.getResources().getConfiguration().orientation;
        if (i != this.f) {
            this.f = i;
            z = true;
        } else {
            z = false;
        }
        int rotation = context.getDisplay().getRotation();
        if (this.g != rotation) {
            this.g = rotation;
            z = true;
        }
        ViewGroup viewGroup = this.a;
        WindowInsets rootWindowInsets = viewGroup.getRootWindowInsets();
        if (!Intrinsics.areEqual(rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null, this.i)) {
            WindowInsets rootWindowInsets2 = viewGroup.getRootWindowInsets();
            this.i = rootWindowInsets2 != null ? rootWindowInsets2.getDisplayCutout() : null;
            z = true;
        }
        int i2 = context.getResources().getConfiguration().densityDpi;
        if (i2 != this.h) {
            this.h = i2;
            z = true;
        }
        int i3 = (context.getResources().getConfiguration().screenWidthDp * this.h) / 160;
        if (i3 == this.n) {
            return z;
        }
        this.n = i3;
        return true;
    }
}
