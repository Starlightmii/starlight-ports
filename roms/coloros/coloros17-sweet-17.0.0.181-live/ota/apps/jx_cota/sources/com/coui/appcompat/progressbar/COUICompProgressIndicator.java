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
    public final Context f3544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EffectiveAnimationView f3545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f3546c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3551i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3558q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3559r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3560s;

    public COUICompProgressIndicator(Context context) {
        this(context, null);
    }

    public final void a(boolean z10) {
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(this.f3544a);
        this.f3545b = effectiveAnimationView;
        effectiveAnimationView.setRepeatCount(this.f3551i);
        LinearLayout.LayoutParams layoutParams = z10 ? new LinearLayout.LayoutParams(this.f3553l, this.f3555n) : new LinearLayout.LayoutParams(this.f3554m, this.f3556o);
        layoutParams.gravity = 17;
        this.f3545b.setLayoutParams(layoutParams);
        String str = this.f3549g;
        if (!TextUtils.isEmpty(str)) {
            this.f3545b.setAnimation(str);
        }
        int i7 = this.f3550h;
        if (i7 != -1) {
            this.f3545b.setAnimation(i7);
        }
        addView(this.f3545b);
        if (this.j) {
            this.f3545b.e();
        }
    }

    public final void b(boolean z10) {
        TextView textView = new TextView(new ContextThemeWrapper(this.f3544a, z10 ? R$style.Widget_COUI_COUICompProgressIndicator_TipsTextView_Vertical : R$style.Widget_COUI_COUICompProgressIndicator_TipsTextView));
        this.f3546c = textView;
        textView.setText(this.f3547e);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i7 = this.d;
        if (i7 != 2) {
            int i10 = this.f3560s;
            if (i7 == 3) {
                layoutParams.setMargins(0, this.f3558q, 0, i10);
            } else if (i7 == 4) {
                layoutParams.setMargins(0, this.f3559r, 0, i10);
            }
        } else {
            layoutParams.setMarginStart(this.f3557p);
        }
        if (this.f3548f) {
            this.f3546c.setTextSize(1, 12.0f);
        }
        addView(this.f3546c, layoutParams);
    }

    public EffectiveAnimationView getAnimationView() {
        return this.f3545b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3545b == null) {
            int i7 = this.d;
            if (i7 == 0) {
                a(true);
            } else if (i7 == 1) {
                a(false);
            } else if (i7 == 2) {
                setOrientation(0);
                a(false);
                b(false);
            } else if (i7 == 3) {
                a(true);
                b(true);
            } else if (i7 == 4) {
                a(false);
                b(true);
            }
        }
        EffectiveAnimationView effectiveAnimationView = this.f3545b;
        if (effectiveAnimationView == null || !this.f3552k) {
            return;
        }
        effectiveAnimationView.f5122p.add(com.oplus.anim.q.f5222f);
        effectiveAnimationView.j.m();
        this.f3552k = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.f3545b;
        if (effectiveAnimationView == null || !effectiveAnimationView.j.i()) {
            return;
        }
        this.f3552k = true;
        EffectiveAnimationView effectiveAnimationView2 = this.f3545b;
        effectiveAnimationView2.f5120n = false;
        effectiveAnimationView2.j.j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        EffectiveAnimationView effectiveAnimationView = this.f3545b;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.j;
            if (i7 != 0) {
                if (iVar.i()) {
                    this.f3552k = true;
                    EffectiveAnimationView effectiveAnimationView2 = this.f3545b;
                    effectiveAnimationView2.f5120n = false;
                    effectiveAnimationView2.j.j();
                    return;
                }
                return;
            }
            if (this.f3552k) {
                effectiveAnimationView.f5122p.add(com.oplus.anim.q.f5222f);
                iVar.m();
                this.f3552k = false;
            }
        }
    }

    public void setLoadingTips(String str) {
        this.f3547e = str;
        TextView textView = this.f3546c;
        if (textView != null) {
            textView.setText(str);
        } else {
            Log.e("COUICompProgressIndicator", "This method only takes effect when mCouiLoadingType is SMALL_ANIMATION_WITH_TEXT_HORIZONTAL 、LARGE_ANIMATION_WITH_TEXT_VERTICAL、SMALL_ANIMATION_WITH_TEXT_VERTICAL");
        }
    }

    public void setLoadingType(int i7) {
        this.d = i7;
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f3548f = false;
        this.f3550h = -1;
        this.f3551i = -1;
        this.j = true;
        this.f3552k = false;
        this.f3544a = context;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_loading_max_large_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_loading_max_large_height);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompProgressIndicator, i7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(R$styleable.COUICompProgressIndicator_couiLoadingType, 0);
        this.f3547e = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_loadingTips);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_couiLottieLoadingJsonName);
        this.f3549g = string;
        this.f3550h = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUICompProgressIndicator_couiLottieLoadingRawRes, -1);
        this.f3551i = typedArrayObtainStyledAttributes.getInt(R$styleable.COUICompProgressIndicator_couiRepeatCount, -1);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICompProgressIndicator_couiAutoPlay, true);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_loading_large_width));
        this.f3553l = dimensionPixelSize3;
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_loading_large_height));
        this.f3555n = dimensionPixelSize4;
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiSmallLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_loading_small_width));
        this.f3554m = dimensionPixelSize5;
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiSmallLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_loading_small_height));
        this.f3556o = dimensionPixelSize6;
        if (dimensionPixelSize3 > dimensionPixelSize) {
            this.f3553l = dimensionPixelSize;
            w4.a.d("COUICompProgressIndicator", "couiLottieLoadingViewWidth Cannot be larger than 40 dp");
        }
        if (dimensionPixelSize4 > dimensionPixelSize2) {
            this.f3555n = dimensionPixelSize2;
            w4.a.d("COUICompProgressIndicator", "couiLottieLoadingViewHeight Cannot be larger than 40 dp");
        }
        if (dimensionPixelSize5 > dimensionPixelSize) {
            this.f3554m = dimensionPixelSize;
            w4.a.d("COUICompProgressIndicator", "couiSmallLottieLoadingViewWidth Cannot be larger than 40 dp");
        }
        if (dimensionPixelSize6 > dimensionPixelSize2) {
            this.f3556o = dimensionPixelSize2;
            w4.a.d("COUICompProgressIndicator", "couiSmallLottieLoadingViewHeight Cannot be larger than 40 dp");
        }
        if (TextUtils.isEmpty(string)) {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{R$attr.couiRotatingSpinnerJsonName});
            String string2 = typedArrayObtainStyledAttributes2.getString(0);
            typedArrayObtainStyledAttributes2.recycle();
            this.f3549g = string2;
        }
        this.f3548f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICompProgressIndicator_couiTextFix, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f3557p = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_left_margin);
        this.f3558q = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_top_margin);
        this.f3559r = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_top_margin_small);
        this.f3560s = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_bottom_margin);
        setGravity(17);
        setOrientation(1);
    }

    public void setLoadingTips(int i7) {
        setLoadingTips(this.f3544a.getString(i7));
    }
}
