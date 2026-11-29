package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.oplus.anim.EffectiveAnimationView;
import com.support.appcompat.R$attr;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICompProgressIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EffectiveAnimationView f4381b;
    public TextView c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4387j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4388p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4389r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4390s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4391t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4392u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4393v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f4394w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4395y;

    public COUICompProgressIndicator(Context context) {
        this(context, null);
    }

    public final void a(boolean z10) {
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(this.f4380a);
        this.f4381b = effectiveAnimationView;
        effectiveAnimationView.setRepeatCount(this.f4386i);
        LinearLayout.LayoutParams layoutParams = z10 ? new LinearLayout.LayoutParams(this.f4389r, this.f4391t) : new LinearLayout.LayoutParams(this.f4390s, this.f4392u);
        layoutParams.gravity = 17;
        this.f4381b.setLayoutParams(layoutParams);
        String str = this.f4384g;
        if (!TextUtils.isEmpty(str)) {
            this.f4381b.setAnimation(str);
        }
        int i9 = this.f4385h;
        if (i9 != -1) {
            this.f4381b.setAnimation(i9);
        }
        addView(this.f4381b);
        if (this.f4387j) {
            this.f4381b.d();
        }
    }

    public final void b(boolean z10) {
        TextView textView = new TextView(new ContextThemeWrapper(this.f4380a, z10 ? R$style.Widget_COUI_COUICompProgressIndicator_TipsTextView_Vertical : R$style.Widget_COUI_COUICompProgressIndicator_TipsTextView));
        this.c = textView;
        textView.setText(this.f4382e);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i9 = this.d;
        if (i9 != 2) {
            int i10 = this.f4395y;
            if (i9 == 3) {
                layoutParams.setMargins(0, this.f4394w, 0, i10);
            } else if (i9 == 4) {
                layoutParams.setMargins(0, this.x, 0, i10);
            }
        } else {
            layoutParams.setMarginStart(this.f4393v);
        }
        if (this.f4383f) {
            this.c.setTextSize(1, 12.0f);
        }
        addView(this.c, layoutParams);
    }

    public EffectiveAnimationView getAnimationView() {
        return this.f4381b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4381b == null) {
            int i9 = this.d;
            if (i9 == 0) {
                a(true);
            } else if (i9 == 1) {
                a(false);
            } else if (i9 == 2) {
                setOrientation(0);
                a(false);
                b(false);
            } else if (i9 == 3) {
                a(true);
                b(true);
            } else if (i9 == 4) {
                a(false);
                b(true);
            }
        }
        EffectiveAnimationView effectiveAnimationView = this.f4381b;
        if (effectiveAnimationView == null || !this.f4388p) {
            return;
        }
        effectiveAnimationView.e();
        this.f4388p = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.f4381b;
        if (effectiveAnimationView == null || !effectiveAnimationView.f7221j.i()) {
            return;
        }
        this.f4388p = true;
        EffectiveAnimationView effectiveAnimationView2 = this.f4381b;
        effectiveAnimationView2.f7225t = false;
        effectiveAnimationView2.f7221j.j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        EffectiveAnimationView effectiveAnimationView = this.f4381b;
        if (effectiveAnimationView != null) {
            if (i9 == 0) {
                if (this.f4388p) {
                    effectiveAnimationView.e();
                    this.f4388p = false;
                    return;
                }
                return;
            }
            if (effectiveAnimationView.f7221j.i()) {
                this.f4388p = true;
                EffectiveAnimationView effectiveAnimationView2 = this.f4381b;
                effectiveAnimationView2.f7225t = false;
                effectiveAnimationView2.f7221j.j();
            }
        }
    }

    public void setLoadingTips(String str) {
        this.f4382e = str;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        } else {
            Log.e("COUICompProgressIndicator", "This method only takes effect when mCouiLoadingType is SMALL_ANIMATION_WITH_TEXT_HORIZONTAL 、LARGE_ANIMATION_WITH_TEXT_VERTICAL、SMALL_ANIMATION_WITH_TEXT_VERTICAL");
        }
    }

    public void setLoadingType(int i9) {
        this.d = i9;
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.f4383f = false;
        this.f4385h = -1;
        this.f4386i = -1;
        this.f4387j = true;
        this.f4388p = false;
        this.f4380a = context;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_loading_max_large_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_loading_max_large_height);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompProgressIndicator, i9, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(R$styleable.COUICompProgressIndicator_couiLoadingType, 0);
        this.f4382e = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_loadingTips);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_couiLottieLoadingJsonName);
        this.f4384g = string;
        this.f4385h = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUICompProgressIndicator_couiLottieLoadingRawRes, -1);
        this.f4386i = typedArrayObtainStyledAttributes.getInt(R$styleable.COUICompProgressIndicator_couiRepeatCount, -1);
        this.f4387j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICompProgressIndicator_couiAutoPlay, true);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_loading_large_width));
        this.f4389r = dimensionPixelSize3;
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_loading_large_height));
        this.f4391t = dimensionPixelSize4;
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiSmallLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_loading_small_width));
        this.f4390s = dimensionPixelSize5;
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiSmallLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_loading_small_height));
        this.f4392u = dimensionPixelSize6;
        if (dimensionPixelSize3 > dimensionPixelSize) {
            this.f4389r = dimensionPixelSize;
            e2.a.e("couiLottieLoadingViewWidth Cannot be larger than 40 dp");
        }
        if (dimensionPixelSize4 > dimensionPixelSize2) {
            this.f4391t = dimensionPixelSize2;
            e2.a.e("couiLottieLoadingViewHeight Cannot be larger than 40 dp");
        }
        if (dimensionPixelSize5 > dimensionPixelSize) {
            this.f4390s = dimensionPixelSize;
            e2.a.e("couiSmallLottieLoadingViewWidth Cannot be larger than 40 dp");
        }
        if (dimensionPixelSize6 > dimensionPixelSize2) {
            this.f4392u = dimensionPixelSize2;
            e2.a.e("couiSmallLottieLoadingViewHeight Cannot be larger than 40 dp");
        }
        if (TextUtils.isEmpty(string)) {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{R$attr.couiRotatingSpinnerJsonName});
            String string2 = typedArrayObtainStyledAttributes2.getString(0);
            typedArrayObtainStyledAttributes2.recycle();
            this.f4384g = string2;
        }
        this.f4383f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICompProgressIndicator_couiTextFix, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f4393v = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_left_margin);
        this.f4394w = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_top_margin);
        this.x = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_top_margin_small);
        this.f4395y = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_bottom_margin);
        setGravity(17);
        setOrientation(1);
    }

    public void setLoadingTips(int i9) {
        setLoadingTips(this.f4380a.getString(i9));
    }
}
