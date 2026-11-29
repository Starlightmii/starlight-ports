package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.animatorscenes.x0;
import com.oplus.systemui.plugins.shared.template.section.media.BackdropBlurView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q extends FrameLayout {
    public BackdropBlurView b;
    public BackdropBlurView c;
    public MediaFullScreenContentView d;
    public View e;
    public boolean f;
    public Bitmap g;
    public X h;
    public boolean i;

    public static final void b(Bitmap bitmap, q qVar, boolean z, ArrayList arrayList, ImageView imageView) {
        Resources resources = qVar.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
        if (!z) {
            imageView.setImageDrawable(bitmapDrawable);
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        if (drawable instanceof b) {
            drawable = ((b) drawable).b;
        }
        b bVar = new b(drawable, bitmapDrawable);
        bVar.e = 3;
        arrayList.add(bVar);
        imageView.setImageDrawable(bVar);
    }

    public final void a(Bitmap bitmap, boolean z, X x) {
        if (bitmap == null) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaFullScreenView", null, new x0(z, this), 4);
        if (this.f) {
            this.g = bitmap;
            this.i = z;
            this.h = x;
            return;
        }
        this.f = true;
        ArrayList arrayList = new ArrayList();
        MediaFullScreenContentView mediaFullScreenContentView = this.d;
        b(bitmap, this, z, arrayList, mediaFullScreenContentView.getContentView());
        b(bitmap, this, z, arrayList, mediaFullScreenContentView.getTopMirror());
        b(bitmap, this, z, arrayList, mediaFullScreenContentView.getBottomMirror());
        if (z && !arrayList.isEmpty()) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
            valueAnimatorOfInt.setDuration(600L);
            valueAnimatorOfInt.setInterpolator(com.oplus.systemui.plugins.shared.template.animator.interpolator.a.a);
            valueAnimatorOfInt.addUpdateListener(new C0709yf(13, arrayList));
            valueAnimatorOfInt.addListener(new C0299jo(11, this, x));
            valueAnimatorOfInt.start();
            return;
        }
        this.f = false;
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            this.g = null;
            a(bitmap2, this.i, this.h);
            this.h = null;
        }
    }

    public final MediaFullScreenContentView getContainer() {
        return this.d;
    }

    public final View getContentMaskView() {
        return this.e;
    }

    public final void setMaskColor(int i) {
        int iArgb = Color.argb(153, Color.red(i), Color.green(i), Color.blue(i));
        int iArgb2 = Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
        this.e.setBackgroundColor(Color.argb(102, Color.red(i), Color.green(i), Color.blue(i)));
        BackdropBlurView backdropBlurView = this.b;
        backdropBlurView.b();
        BackdropBlurView backdropBlurView2 = this.c;
        backdropBlurView2.b();
        backdropBlurView.i = iArgb;
        backdropBlurView.j = iArgb2;
        GradientDrawable gradientDrawable = backdropBlurView.h;
        if (gradientDrawable == null) {
            backdropBlurView.a();
        } else {
            Intrinsics.checkNotNull(gradientDrawable);
            gradientDrawable.setColors(new int[]{iArgb, iArgb2});
            backdropBlurView.invalidate();
        }
        backdropBlurView2.i = iArgb2;
        backdropBlurView2.j = iArgb;
        GradientDrawable gradientDrawable2 = backdropBlurView2.h;
        if (gradientDrawable2 == null) {
            backdropBlurView2.a();
            return;
        }
        Intrinsics.checkNotNull(gradientDrawable2);
        gradientDrawable2.setColors(new int[]{iArgb2, iArgb});
        backdropBlurView2.invalidate();
    }
}
