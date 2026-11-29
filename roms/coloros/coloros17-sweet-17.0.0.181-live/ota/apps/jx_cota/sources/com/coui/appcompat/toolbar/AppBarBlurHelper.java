package com.coui.appcompat.toolbar;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.google.android.material.appbar.COUIFloatingScrollingViewBehavior;
import com.oplus.graphics.OplusRenderEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class AppBarBlurHelper {
    private static final int ALPHA_MAX = 255;
    private static final int ALPHA_MIN = 0;
    private static final float FULL_ALPHA_FLOAT = 255.0f;
    public static final AppBarBlurHelper INSTANCE = new AppBarBlurHelper();
    private static final float POSITION_DARK = 0.4f;
    private static final String TAG = "AppBarBlurHelper";
    private static volatile Integer gradientBlurBgColor;

    private AppBarBlurHelper() {
    }

    private final void applyGradientBackgroundFade(View view, float f2) {
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        int iD = z7.d.d((int) (f2 * FULL_ALPHA_FLOAT), ALPHA_MAX);
        Drawable drawableMutate = background.mutate();
        ka.i.d(drawableMutate, "mutate(...)");
        drawableMutate.setAlpha(iD);
        if (drawableMutate != background) {
            view.setBackground(drawableMutate);
        }
    }

    private final void applyGradientBlur(View view) {
        if (!shouldEnableBlur()) {
            if (w4.a.f10032b || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Blur effect skipped: lowAnim or blur settings off");
                return;
            }
            return;
        }
        AppBarBlurParams appBarBlurParamsParams = params();
        OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(OplusRenderEffect.createGradientBlurEffect(appBarBlurParamsParams.getStartBlurRadius(), appBarBlurParamsParams.getEndBlurRadius(), true, appBarBlurParamsParams.getGradientBlurSpeed(), 0, 0, 0), view);
        if (w4.a.f10032b || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Gradient blur applied to ".concat(view.getClass().getSimpleName()));
        }
    }

    public static final void clearGradientBlur(View view) {
        ka.i.e(view, "view");
        OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, view);
        if (w4.a.f10032b || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Gradient blur cleared on ".concat(view.getClass().getSimpleName()));
        }
    }

    public static final void clearGradientBlurForAppBar(COUIAppBarLayout cOUIAppBarLayout) {
        ka.i.e(cOUIAppBarLayout, "appBarLayout");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = appBarBlurHelper.findFloatingBehavior(cOUIAppBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(false);
        }
        AppBarBlurOverlayView appBarBlurOverlayViewFindOverlayInParent = appBarBlurHelper.findOverlayInParent(cOUIAppBarLayout);
        View view = cOUIAppBarLayout;
        if (appBarBlurOverlayViewFindOverlayInParent != null) {
            view = appBarBlurOverlayViewFindOverlayInParent;
        }
        clearGradientBlur(view);
    }

    private final Drawable createGradientBackground(View view, AppBarBlurParams appBarBlurParams) {
        float[] fArr;
        float[] fArr2;
        int iResolveGradientBlurBaseColor = resolveGradientBlurBaseColor(view);
        Context context = view.getContext();
        ka.i.b(context);
        if (isNightMode(context)) {
            fArr2 = new float[]{appBarBlurParams.getGradientPos0(), appBarBlurParams.getGradientPos2()};
            fArr = new float[]{appBarBlurParams.getGradientAlpha0(), POSITION_DARK};
        } else {
            float[] fArr3 = {appBarBlurParams.getGradientPos0(), appBarBlurParams.getGradientPos1(), appBarBlurParams.getGradientPos2()};
            fArr = new float[]{appBarBlurParams.getGradientAlpha0(), appBarBlurParams.getGradientAlpha1(), appBarBlurParams.getGradientAlpha2()};
            fArr2 = fArr3;
        }
        return new GradientBackgroundDrawable(iResolveGradientBlurBaseColor, fArr2, fArr);
    }

    private final COUIFloatingScrollingViewBehavior findFloatingBehavior(COUIAppBarLayout cOUIAppBarLayout) {
        ViewParent parent = cOUIAppBarLayout.getParent();
        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
        if (coordinatorLayout == null) {
            return null;
        }
        int childCount = coordinatorLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = coordinatorLayout.getChildAt(i7);
            if (childAt != cOUIAppBarLayout) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                v.e eVar = layoutParams instanceof v.e ? (v.e) layoutParams : null;
                if (eVar == null) {
                    continue;
                } else {
                    v.b bVar = eVar.f9690a;
                    if (bVar instanceof COUIFloatingScrollingViewBehavior) {
                        return (COUIFloatingScrollingViewBehavior) bVar;
                    }
                }
            }
        }
        return null;
    }

    private final AppBarBlurOverlayView findOverlayInParent(COUIAppBarLayout cOUIAppBarLayout) {
        ViewParent parent = cOUIAppBarLayout.getParent();
        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
        if (coordinatorLayout == null) {
            return null;
        }
        return findOverlayView(coordinatorLayout);
    }

    private final AppBarBlurOverlayView findOverlayView(CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = coordinatorLayout.getChildAt(i7);
            if (childAt instanceof AppBarBlurOverlayView) {
                return (AppBarBlurOverlayView) childAt;
            }
        }
        return null;
    }

    private final AppBarBlurParams getMParams() {
        return AppBarBlurParamsExtKt.get(AppBarBlurParams.Companion);
    }

    private final boolean isNightMode(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    private final AppBarBlurParams params() {
        return getMParams();
    }

    private final int resolveGradientBlurBaseColor(View view) {
        Integer num = gradientBlurBgColor;
        if (num != null) {
            int iIntValue = num.intValue();
            if (Color.alpha(iIntValue) != 0) {
                return iIntValue;
            }
        }
        return resolveSolidBackgroundColorOrPageFallback(view);
    }

    private final int resolvePageFallbackBackgroundColor(Context context) {
        Integer numWindowBackgroundOpaqueColor = windowBackgroundOpaqueColor(context);
        return numWindowBackgroundOpaqueColor != null ? numWindowBackgroundOpaqueColor.intValue() : x1.j.d(context, R$attr.couiColorBackgroundWithCard);
    }

    private final int resolveSolidBackgroundColorOrPageFallback(View view) {
        Integer numValueOf;
        ColorStateList colorStateList;
        Drawable background = view.getBackground();
        if (background == null) {
            Context context = view.getContext();
            ka.i.d(context, "getContext(...)");
            return resolvePageFallbackBackgroundColor(context);
        }
        if (background instanceof ColorDrawable) {
            numValueOf = Integer.valueOf(((ColorDrawable) background).getColor());
        } else {
            numValueOf = (!(background instanceof w6.h) || (colorStateList = ((w6.h) background).f10065a.f10050c) == null) ? null : Integer.valueOf(colorStateList.getDefaultColor());
        }
        Integer numTakeIfOpaque = takeIfOpaque(numValueOf);
        if (numTakeIfOpaque != null) {
            return numTakeIfOpaque.intValue();
        }
        Context context2 = view.getContext();
        ka.i.d(context2, "getContext(...)");
        return resolvePageFallbackBackgroundColor(context2);
    }

    public static final void setGradientBlurBgColor(int i7) {
        gradientBlurBgColor = Integer.valueOf(i7);
    }

    public static final void setUpGradientBlurBackground(COUIAppBarLayout cOUIAppBarLayout) {
        ka.i.e(cOUIAppBarLayout, "appBarLayout");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        if (!appBarBlurHelper.shouldEnableBlur()) {
            COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior = appBarBlurHelper.findFloatingBehavior(cOUIAppBarLayout);
            if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior != null) {
                cOUIFloatingScrollingViewBehaviorFindFloatingBehavior.setTransparentBg(false);
                return;
            }
            return;
        }
        COUIFloatingScrollingViewBehavior cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2 = appBarBlurHelper.findFloatingBehavior(cOUIAppBarLayout);
        if (cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2 != null) {
            cOUIFloatingScrollingViewBehaviorFindFloatingBehavior2.setTransparentBg(true);
        }
        View viewFindOverlayInParent = appBarBlurHelper.findOverlayInParent(cOUIAppBarLayout);
        if (viewFindOverlayInParent == null) {
            viewFindOverlayInParent = cOUIAppBarLayout;
        }
        viewFindOverlayInParent.setBackground(appBarBlurHelper.createGradientBackground(cOUIAppBarLayout, appBarBlurHelper.params()));
        appBarBlurHelper.applyGradientBlur(viewFindOverlayInParent);
    }

    private final boolean shouldEnableBlur() {
        boolean z10 = u3.f.f9588a;
        boolean z11 = u3.f.f9600o;
        if (!z11 && (w4.a.f10032b || Log.isLoggable(TAG, 3))) {
            Log.d(TAG, "Material blur disabled for lowAnim or blur settings off");
        }
        return z11;
    }

    private final Integer takeIfOpaque(Integer num) {
        if (num == null || Color.alpha(num.intValue()) == 0) {
            return null;
        }
        return num;
    }

    public static final void updateGradientBlurFraction(View view, float f2) {
        ka.i.e(view, "view");
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f10 = 1.0f - f2;
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        appBarBlurHelper.applyGradientBackgroundFade(view, f10);
        if (appBarBlurHelper.shouldEnableBlur()) {
            AppBarBlurParams appBarBlurParamsParams = appBarBlurHelper.params();
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(OplusRenderEffect.createGradientBlurEffect(appBarBlurParamsParams.getStartBlurRadius() * f10, appBarBlurParamsParams.getEndBlurRadius() * f10, true, appBarBlurParamsParams.getGradientBlurSpeed(), 0, 0, 0), view);
            if (w4.a.f10032b || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Gradient blur updated: fraction=" + f2 + ", blurFactor=" + f10);
            }
        }
    }

    private final Integer windowBackgroundOpaqueColor(Context context) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true)) {
            return null;
        }
        int i7 = typedValue.type;
        if (28 <= i7 && i7 < 32) {
            return takeIfOpaque(Integer.valueOf(typedValue.data));
        }
        int i10 = typedValue.resourceId;
        if (i10 != 0) {
            try {
                Drawable drawableN = pa.e.n(context, i10);
                if (drawableN instanceof ColorDrawable) {
                    return takeIfOpaque(Integer.valueOf(((ColorDrawable) drawableN).getColor()));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final void setUpGradientBlurBackground(View view) {
        ka.i.e(view, "view");
        AppBarBlurHelper appBarBlurHelper = INSTANCE;
        if (!appBarBlurHelper.shouldEnableBlur()) {
            if (w4.a.f10032b || Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Blur effect skipped: lowAnim or blur settings off");
                return;
            }
            return;
        }
        view.setBackground(appBarBlurHelper.createGradientBackground(view, appBarBlurHelper.params()));
        appBarBlurHelper.applyGradientBlur(view);
    }
}
