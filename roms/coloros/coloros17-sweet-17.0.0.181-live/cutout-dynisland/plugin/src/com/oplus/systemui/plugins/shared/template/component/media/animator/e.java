package com.oplus.systemui.plugins.shared.template.component.media.animator;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0383mo;
import com.oplus.systemui.plugins.r8.AbstractC0495qo;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.N2;
import com.oplus.systemui.plugins.r8.ViewTreeObserverOnPreDrawListenerC0627vh;
import com.oplus.systemui.plugins.shared.template.component.media.view.LiveAlertTextView;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import com.oplus.systemui.plugins.shared.template.component.media.view.r;
import com.oplus.systemui.plugins.shared.template.section.media.R0;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final PathInterpolator n = new PathInterpolator(0.26f, 0.26f, 0.0f, 1.0f);
    public final View a;
    public final r b;
    public final r c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final ViewGroup f;
    public final RotatableImageView g;
    public final View h;
    public final OplusLottieAnimationView i;
    public final OplusLottieAnimationView j;
    public final ImageView k;
    public View l;
    public ValueAnimator m;

    public e(View rootView, r titleTextSwitcher, r contentTextSwitcher) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(titleTextSwitcher, "titleTextSwitcher");
        Intrinsics.checkNotNullParameter(contentTextSwitcher, "contentTextSwitcher");
        this.a = rootView;
        this.b = titleTextSwitcher;
        this.c = contentTextSwitcher;
        View viewFindViewById = rootView.findViewById(R.id.text_info_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.title_text_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.content_text_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.img_album_art);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.g = (RotatableImageView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.seekbar_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.h = viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.img_top_right_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.i = (OplusLottieAnimationView) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.img_top_right_Immersive_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.j = (OplusLottieAnimationView) viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.img_content_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.k = (ImageView) viewFindViewById8;
    }

    public static void g(r rVar, boolean z) {
        int i = z ? 17 : 8388627;
        h(i, rVar.b);
        h(i, rVar.c);
    }

    public static void h(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.gravity != i) {
                layoutParams2.gravity = i;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
            if (layoutParams3.gravity != i) {
                layoutParams3.gravity = i;
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public static void i(e eVar, View view, Integer num, Integer num2, Integer num3, Integer num4, int i) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) != 0) {
            num4 = null;
        }
        eVar.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (num != null) {
            layoutParams.width = num.intValue();
        }
        if (num2 != null) {
            layoutParams.height = num2.intValue();
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (num3 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(num3.intValue());
            }
            if (num4 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(num4.intValue());
            }
        }
        boolean z = layoutParams instanceof FrameLayout.LayoutParams;
        view.setLayoutParams(layoutParams);
    }

    public final void a(boolean z, boolean z2, R0 r0, R0 r1) {
        int iE = z2 ? e(R.dimen.media_card_title_margin_end_with_top_right_immersive) : e(R.dimen.media_card_title_gone_margin_start);
        if (z) {
            c(true);
            N2 n2D = d(true, r0, r1);
            View view = this.a;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            AbstractC0495qo.a((ViewGroup) view, n2D);
        }
        i(this, this.g, 0, 0, 0, null, 48);
        i(this, this.i, 0, 0, null, 0, 40);
        if (this.k.getVisibility() == 0) {
            i(this, this.k, 0, 0, 0, 0, 32);
        }
        i(this, this.d, null, null, Integer.valueOf(iE), Integer.valueOf(iE), 38);
        i(this, this.h, null, null, Integer.valueOf(e(R.dimen.media_card_title_gone_margin_end)), null, 54);
        g(this.b, true);
        g(this.c, true);
        if (z || r1 == null) {
            return;
        }
        r1.invoke();
    }

    public final void b(boolean z, Function0 function0, Function0 function1) {
        int iE = e(R.dimen.media_card_album_art_size);
        int iE2 = e(R.dimen.media_card_top_right_icon_size);
        int iE3 = e(R.dimen.media_card_content_label_size);
        if (z) {
            c(false);
            N2 n2D = d(false, function0, function1);
            View view = this.a;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            AbstractC0495qo.a((ViewGroup) view, n2D);
        }
        i(this, this.g, Integer.valueOf(iE), Integer.valueOf(iE), Integer.valueOf(e(R.dimen.media_card_album_art_margin_start)), null, 48);
        i(this, this.i, Integer.valueOf(iE2), Integer.valueOf(iE2), null, Integer.valueOf(e(R.dimen.media_card_top_right_icon_margin_end)), 40);
        if (this.k.getVisibility() == 0) {
            i(this, this.k, Integer.valueOf(iE3), Integer.valueOf(iE3), 0, Integer.valueOf(e(R.dimen.media_card_content_margin_start_with_label)), 32);
        }
        i(this, this.d, null, null, Integer.valueOf(e(R.dimen.media_card_title_margin_start)), Integer.valueOf(e(R.dimen.media_card_title_margin_end)), 38);
        i(this, this.h, null, null, Integer.valueOf(e(R.dimen.media_card_seekbar_container_margin_start)), null, 54);
        g(this.b, false);
        g(this.c, false);
        if (z || function1 == null) {
            return;
        }
        function1.invoke();
    }

    public final void c(boolean z) {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        r rVar = this.b;
        LiveAlertTextView liveAlertTextView = rVar.b;
        r rVar2 = this.c;
        List listS = H6.S(this.d, this.e, this.f, liveAlertTextView, rVar.c, rVar2.b, rVar2.c);
        int iH = kotlin.collections.a.H(I6.W(listS));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        for (Object obj : listS) {
            View view = (View) obj;
            linkedHashMap.put(obj, new a(((view instanceof TextView) && view.getLayoutDirection() == 1) ? view.getRight() : view.getLeft()));
        }
        View view2 = this.a;
        ViewTreeObserverOnPreDrawListenerC0627vh.a(view2, new b(view2, listS, this, linkedHashMap, z));
    }

    public final N2 d(boolean z, Function0 function0, Function0 function1) {
        N2 n2 = new N2();
        n2.B(z ? 400L : 320L);
        n2.D(n);
        n2.i = AbstractC0383mo.n(n2.i, this.h);
        n2.m(this.d);
        n2.m(this.e);
        n2.m(this.f);
        r rVar = this.b;
        n2.m(rVar.b);
        n2.m(rVar.c);
        r rVar2 = this.c;
        n2.m(rVar2.b);
        n2.m(rVar2.c);
        n2.J(new d(z, function0, function1));
        return n2;
    }

    public final int e(int i) {
        return this.a.getResources().getDimensionPixelSize(i);
    }

    public final void f(float f) {
        OplusLottieAnimationView oplusLottieAnimationView = this.i;
        oplusLottieAnimationView.setAlpha(f);
        oplusLottieAnimationView.setScaleX(f);
        oplusLottieAnimationView.setScaleY(f);
        float f2 = 1 - f;
        OplusLottieAnimationView oplusLottieAnimationView2 = this.j;
        oplusLottieAnimationView2.setAlpha(f2);
        oplusLottieAnimationView2.setScaleX(f2);
        oplusLottieAnimationView2.setScaleY(f2);
        ImageView imageView = this.k;
        if (imageView.getVisibility() == 0) {
            imageView.setScaleX(f);
            imageView.setScaleY(f);
            imageView.setAlpha(f);
        }
    }
}
