package com.coui.appcompat.dialog.widget;

import a8.l;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.v1;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$drawable;
import com.support.dialog.R$id;
import com.support.dialog.R$styleable;
import h5.a;
import h5.b;
import h5.c;
import pa.d;
import ra.i;
import v5.f;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUIAlertDialogMaxLinearLayout extends LinearLayout {
    public View A;
    public View B;
    public View C;
    public final int D;
    public final int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public final int K;
    public final int L;
    public final int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public int R;
    public View S;
    public int T;
    public int U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3166a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ViewGroup.LayoutParams f3167a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3168b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public COUIMaxHeightNestedScrollView f3169b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3170c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3171c0;
    public int d;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3172e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f3173e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3174f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3175f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3176g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3177g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3178h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f3179h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3180i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f3181i0;
    public int j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3182j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3183k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3184k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3185l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3186l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3187m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public a f3188m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3189n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f3190n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3191o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewGroup f3192p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f3193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FrameLayout f3194r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FrameLayout f3195s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ViewGroup f3196t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public COUIMaxHeightNestedScrollView f3197u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public COUIMaxHeightScrollView f3198v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public COUIDialogTitle f3199w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public COUIButtonBarLayout f3200x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public COUIAlertDialogMessageView f3201y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public LinearLayout f3202z;

    public COUIAlertDialogMaxLinearLayout(Context context) {
        super(context);
        this.f3166a = new Rect();
        this.f3174f = -1;
        this.f3176g = -1;
        this.f3189n = true;
        this.E = 5;
        this.J = -1;
        this.O = false;
        this.Q = -1;
        this.R = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.d0 = false;
        this.f3173e0 = false;
        this.f3175f0 = false;
        this.f3177g0 = false;
        this.f3181i0 = false;
    }

    private int getEffectiveBottomMargin() {
        int i7 = this.f3184k0;
        if (i7 > 0) {
            return i7;
        }
        int i10 = this.f3182j0;
        return i10 > 0 ? i10 : this.f3183k;
    }

    private int getNavigationBarHeight() {
        View decorView;
        WindowInsets rootWindowInsets;
        Insets insets;
        Activity activityD = f.d(getContext());
        int i7 = -1;
        if (activityD != null && (decorView = activityD.getWindow().getDecorView()) != null && (rootWindowInsets = decorView.getRootWindowInsets()) != null && (insets = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars())) != null) {
            i7 = insets.bottom;
        }
        if (i7 >= 0) {
            return i7;
        }
        Context context = getContext();
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier <= 0) {
                return 0;
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(identifier);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
                float f2 = displayMetrics2.density;
                float f10 = displayMetrics.density;
                if (f2 != f10) {
                    return (int) ((dimensionPixelSize * (f2 / f10)) + 0.5f);
                }
            }
            return dimensionPixelSize;
        } catch (Exception e10) {
            w4.a.b("UIUtil", "Failed to get navigation bar height from resources: " + e10.getMessage());
            return 0;
        }
    }

    private void setOnApplyWindowInsetsListener(boolean z10) {
        Activity activityD = f.d(getContext());
        if (activityD == null) {
            return;
        }
        View decorView = activityD.getWindow().getDecorView();
        if (z10) {
            decorView.setOnApplyWindowInsetsListener(new l(this, 2));
        } else {
            decorView.setOnApplyWindowInsetsListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutLineProviderInternal(Outline outline) {
        int measuredWidth;
        int i7;
        int measuredHeight;
        int i10;
        if (this.f3175f0 || this.f3177g0) {
            measuredWidth = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            i7 = 0;
            if (this.f3177g0) {
                measuredHeight2 += this.f3171c0;
            } else if (this.f3175f0) {
                measuredHeight2 = Math.max(0, getMeasuredHeight() - this.j);
            }
            measuredHeight = measuredHeight2;
            i10 = 0;
        } else {
            int effectiveBottomMargin = this.j - getEffectiveBottomMargin();
            int measuredWidth2 = getMeasuredWidth();
            i7 = this.f3187m;
            measuredWidth = measuredWidth2 - (i7 * 2);
            i10 = effectiveBottomMargin;
            measuredHeight = getMeasuredHeight() - this.j;
        }
        boolean zM = i.m(this.d0);
        boolean z10 = this.f3173e0;
        if (zM) {
            int i11 = measuredHeight;
            if (i.b() == 0 || (this.d0 && d.l() == 37)) {
                new OplusOutline(outline).setSmoothRoundRect(i7, i10, i7 + measuredWidth, i10 + i11, this.f3171c0, j.h(getContext(), this.f3175f0 ? R$dimen.coui_round_corner_m_weight : R$dimen.coui_round_corner_xxxl_weight));
            } else if (i.b() == 1 && z10) {
                OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, i.b());
                if (d.l() > 37) {
                    oplusOutlineAdapter.setSmoothRoundRect(i7, i10, i7 + measuredWidth, i10 + i11, this.f3171c0, getContext().getResources().getFloat(R$dimen.weight_16_1_large));
                } else {
                    oplusOutlineAdapter.setSmoothRoundRect(i7, i10, i7 + measuredWidth, i10 + i11, this.f3171c0);
                }
            } else {
                outline.setRoundRect(i7, i10, i7 + measuredWidth, i10 + i11, this.f3171c0);
            }
        } else {
            outline.setRoundRect(i7, i10, i7 + measuredWidth, i10 + measuredHeight, this.f3171c0);
        }
        w4.a.c("DialogMaxLinearLayout", "getOutline: mBlurBackgroundWindow = " + this.d0 + " isSupportRoundCornerWhenBlur=" + i.i() + " mIsSupportSmoothRoundCorner=" + z10 + " mRadius=" + this.f3171c0);
    }

    public final void b() {
        if (!this.d0) {
            w4.a.c("DialogMaxLinearLayout", "mBlurBackgroundWindow is false return!");
            return;
        }
        a aVar = new a();
        this.f3188m0 = aVar;
        aVar.g(x1.d.v(getContext()));
        this.f3188m0.d(b.f6212c);
        this.f3188m0.l(c.f6213a);
        this.f3188m0.c();
        this.f3188m0.m(getContext().getResources().getFloat(R$dimen.weight_16_1_large));
        if (x1.d.v(getContext())) {
            this.f3188m0.h(0.25f);
            this.f3188m0.i();
            this.f3188m0.j(TypedValue.applyDimension(1, 6.0f, getContext().getResources().getDisplayMetrics()));
            this.f3188m0.f(1.0f);
            this.f3188m0.e(0.0f, 1.0f);
            this.f3188m0.k(BlendMode.PLUS);
            return;
        }
        this.f3188m0.h(1.0f);
        this.f3188m0.i();
        this.f3188m0.j(TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics()));
        this.f3188m0.f(1.3f);
        this.f3188m0.e(1.0f, 1.0f);
        this.f3188m0.k(BlendMode.PLUS);
    }

    public final void c() {
        int effectiveBottomMargin = getEffectiveBottomMargin();
        if (effectiveBottomMargin > 0) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            Rect rect = this.f3166a;
            insetDrawable.getPadding(rect);
            rect.bottom = effectiveBottomMargin;
            int i7 = effectiveBottomMargin - this.f3183k;
            this.f3170c = (this.f3170c - this.d) + i7;
            this.d = i7;
            w4.a.a("DialogMaxLinearLayout", "refresh paddingBottom:" + rect.top);
            setBackground(new InsetDrawable(insetDrawable.getDrawable(), rect.left, rect.top, rect.right, rect.bottom));
            this.j = rect.top + rect.bottom;
        }
    }

    public final void d() {
        Insets insets;
        Activity activityD = f.d(getContext());
        boolean zIsVisible = true;
        if (activityD != null) {
            boolean z10 = (activityD.getWindow().getDecorView().getRootWindowInsets() == null || (insets = activityD.getWindow().getDecorView().getRootWindowInsets().getInsets(1)) == null || insets.top != 0) ? false : true;
            boolean z11 = (activityD.getWindow().getAttributes().flags & 1024) == 1024;
            boolean z12 = (activityD.getWindow().getDecorView().getSystemUiVisibility() & 4) == 4;
            if (!z11 && !z12) {
                zIsVisible = z10;
            }
        } else {
            zIsVisible = getRootView().getRootWindowInsets() != null ? true ^ getRootView().getRootWindowInsets().isVisible(1) : false;
        }
        if (this.f3179h0 != zIsVisible && (getBackground() instanceof InsetDrawable)) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            Rect rect = this.f3166a;
            insetDrawable.getPadding(rect);
            if (zIsVisible) {
                int i7 = rect.bottom;
                rect.top = i7;
                this.f3170c += i7;
            } else {
                rect.top = 0;
                this.f3170c -= rect.bottom;
            }
            w4.a.a("DialogMaxLinearLayout", "refresh paddingTop:" + rect.top);
            setBackground(new InsetDrawable(insetDrawable.getDrawable(), rect.left, rect.top, rect.right, rect.bottom));
            this.j = rect.top + rect.bottom;
        }
        this.f3179h0 = zIsVisible;
    }

    public final void e() {
        if (this.f3171c0 == -1) {
            if (!this.f3173e0) {
                this.f3171c0 = j.f(getContext(), this.f3175f0 ? R$attr.couiRoundCornerM : R$attr.couiRoundCornerXXXXL);
            } else if (i.b() == 0 || (this.d0 && d.l() == 37)) {
                this.f3171c0 = j.f(getContext(), this.f3175f0 ? R$attr.couiRoundCornerMRadius : R$attr.couiRoundCornerXXXXL);
            } else if (i.b() != 1) {
                this.f3171c0 = j.f(getContext(), this.f3175f0 ? R$attr.couiRoundCornerM : R$attr.couiRoundCornerXXXXL);
            } else if (d.l() > 37) {
                this.f3171c0 = getContext().getResources().getDimensionPixelOffset(this.f3175f0 ? R$dimen.coui_round_corner_m_radius_large_16_1 : R$dimen.coui_round_corner_xxxxl_radius_large_16_1);
            } else {
                this.f3171c0 = j.f(getContext(), this.f3175f0 ? R$attr.couiRoundCornerM : R$attr.couiRoundCornerXXXXL);
            }
        }
        if (this.f3171c0 > 0) {
            setClipToOutline(true);
            setOutlineProvider(new com.coui.appcompat.progressbar.j(this, 6));
        }
    }

    public final void f() {
        Context context;
        int i7 = this.f3183k;
        if (this.f3184k0 <= 0 && (context = getContext()) != null) {
            try {
                int i10 = Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0);
                if (i10 == 2 || i10 == 3) {
                    int navigationBarHeight = getNavigationBarHeight();
                    if (navigationBarHeight <= 0) {
                        this.f3182j0 = 0;
                        return;
                    } else {
                        this.f3182j0 = Math.max(0, i7 - navigationBarHeight);
                        return;
                    }
                }
            } catch (Exception e10) {
                w4.a.b("COUIBottomAlertDialogAdjustUtil", "Failed to check gesture navigation mode: " + e10.getMessage());
            }
            int navigationBarHeight2 = getNavigationBarHeight();
            if (navigationBarHeight2 <= 0) {
                this.f3182j0 = i7;
            } else {
                this.f3182j0 = this.f3185l - navigationBarHeight2;
            }
        }
    }

    public int getMaxWidth() {
        return this.f3168b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a aVar;
        f();
        setOnApplyWindowInsetsListener(true);
        d();
        Drawable drawable = getContext().getDrawable(R$drawable.coui_alert_dialog_background);
        if (((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable)) && !this.f3177g0) {
            w4.a.d("DialogMaxLinearLayout", "Use theme background,no need to clipCorner!");
        } else {
            e();
        }
        c();
        super.onAttachedToWindow();
        if (!this.d0 || (aVar = this.f3188m0) == null) {
            return;
        }
        aVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.P = true;
        this.J = -1;
        this.Q = -1;
        this.R = -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar;
        setOnApplyWindowInsetsListener(false);
        this.O = false;
        this.Q = -1;
        this.R = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        super.onDetachedFromWindow();
        if (!this.d0 || (aVar = this.f3188m0) == null) {
            return;
        }
        aVar.setCallback(null);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        View view;
        View view2;
        int i13;
        super.onLayout(z10, i7, i10, i11, i12);
        if (!this.d0 || this.f3188m0 == null || (view = this.f3190n0) == null || view.getWidth() <= 0 || this.f3190n0.getHeight() <= 0 || (view2 = this.f3190n0) == null || this.f3188m0 == null || view2.getWidth() <= 0 || this.f3190n0.getHeight() <= 0) {
            return;
        }
        this.f3188m0.setBounds(0, 0, this.f3190n0.getWidth(), this.f3190n0.getHeight());
        if (!this.f3177g0 || (i13 = this.f3171c0) <= 0) {
            this.f3188m0.a(this.f3171c0);
        } else {
            float f2 = i13;
            this.f3188m0.b(f2, f2);
        }
        this.f3190n0.setForeground(this.f3188m0);
    }

    /* JADX WARN: Code duplicated, block: B:290:0x04ab  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        COUIMaxHeightScrollView cOUIMaxHeightScrollView;
        int lineCount;
        int lineCount2;
        View viewFindViewById;
        View view;
        int measuredHeight;
        COUIButtonBarLayout cOUIButtonBarLayout;
        COUIButtonBarLayout cOUIButtonBarLayout2;
        int i11;
        COUIAlertDialogMessageView cOUIAlertDialogMessageView;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        COUIButtonBarLayout cOUIButtonBarLayout3;
        int i12;
        boolean z10;
        COUIButtonBarLayout cOUIButtonBarLayout4;
        COUIAlertDialogMessageView cOUIAlertDialogMessageView2;
        COUIButtonBarLayout cOUIButtonBarLayout5;
        FrameLayout frameLayout2;
        ViewGroup viewGroup2;
        View childAt;
        int i13;
        COUIMaxHeightScrollView cOUIMaxHeightScrollView2;
        int i14 = this.f3168b;
        int iMakeMeasureSpec = i14 > 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), i14), View.MeasureSpec.getMode(i7)) : i7;
        int i15 = this.f3170c;
        int iMakeMeasureSpec2 = i15 > 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), i15), View.MeasureSpec.getMode(i10)) : i10;
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredHeight2 = getMeasuredHeight();
        if (this.f3198v == null) {
            try {
                this.f3190n0 = findViewById(R$id.rootView);
                this.f3193q = findViewById(R$id.topPanel);
                this.f3194r = (FrameLayout) findViewById(R$id.customPanel);
                this.f3195s = (FrameLayout) findViewById(R$id.custom);
                this.f3192p = (ViewGroup) findViewById(R$id.contentPanel);
                this.f3196t = (ViewGroup) findViewById(R$id.listPanel);
                this.f3199w = (COUIDialogTitle) findViewById(R$id.alertTitle);
                this.f3201y = (COUIAlertDialogMessageView) findViewById(R.id.message);
                this.f3197u = (COUIMaxHeightNestedScrollView) findViewById(R$id.scrollView);
                COUIMaxHeightScrollView cOUIMaxHeightScrollView3 = (COUIMaxHeightScrollView) findViewById(R$id.alert_title_scroll_view);
                this.f3198v = cOUIMaxHeightScrollView3;
                if (this.Q < 0 && cOUIMaxHeightScrollView3 != null) {
                    this.Q = cOUIMaxHeightScrollView3.getMaxHeight();
                }
                if (this.R < 0 && (cOUIMaxHeightScrollView = this.f3198v) != null) {
                    this.R = cOUIMaxHeightScrollView.getMinHeight();
                }
                this.f3200x = (COUIButtonBarLayout) findViewById(R$id.buttonPanel);
                View viewFindViewById2 = findViewById(R$id.title_template);
                this.S = viewFindViewById2;
                if (viewFindViewById2 != null && (viewFindViewById2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.S.getLayoutParams();
                    this.T = marginLayoutParams.topMargin;
                    this.U = marginLayoutParams.bottomMargin;
                    this.V = marginLayoutParams.getMarginStart();
                    this.W = marginLayoutParams.getMarginEnd();
                }
            } catch (Exception e10) {
                Log.e("DialogMaxLinearLayout", "Failed to get type conversion. message e:" + e10.getMessage());
                this.f3189n = false;
                this.P = false;
                return;
            }
        }
        COUIAlertDialogMessageView cOUIAlertDialogMessageView3 = this.f3201y;
        if (cOUIAlertDialogMessageView3 != null) {
            lineCount = cOUIAlertDialogMessageView3.getLineCount();
            lineCount2 = this.f3199w.getLineCount();
        } else {
            lineCount = 0;
            lineCount2 = 0;
        }
        Rect rect = this.f3166a;
        getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height();
        int i16 = this.j;
        int i17 = iHeight - i16;
        int i18 = measuredHeight2 - i16;
        int i19 = this.L;
        if (measuredHeight2 > 0 && i18 < (i13 = this.f3172e) && i17 >= i13) {
            int i20 = this.f3174f;
            if (i20 != -1 && (cOUIMaxHeightScrollView2 = (COUIMaxHeightScrollView) findViewById(i20)) != null) {
                int measuredHeight3 = (this.f3172e - i18) + cOUIMaxHeightScrollView2.getMeasuredHeight();
                if (cOUIMaxHeightScrollView2.getMinHeight() != measuredHeight3) {
                    cOUIMaxHeightScrollView2.setMinHeight(measuredHeight3);
                    super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            }
        } else if (this.f3176g != -1) {
            boolean z11 = lineCount2 > 1;
            boolean z12 = lineCount > 1;
            COUIButtonBarLayout cOUIButtonBarLayout6 = this.f3200x;
            boolean z13 = cOUIButtonBarLayout6 != null && cOUIButtonBarLayout6.getButtonCount() > 1 && this.f3200x.getOrientation() == 1;
            FrameLayout frameLayout3 = this.f3195s;
            boolean z14 = frameLayout3 != null && frameLayout3.getMeasuredHeight() > this.f3191o;
            ViewGroup viewGroup3 = this.f3196t;
            boolean z15 = viewGroup3 != null && viewGroup3.getChildCount() > 0;
            FrameLayout frameLayout4 = this.f3195s;
            int i21 = (z15 || (frameLayout4 != null && frameLayout4.getChildCount() > 0)) ? i19 : this.f3180i;
            if ((z11 || z12 || z13 || z14) && (viewFindViewById = findViewById(this.f3176g)) != null) {
                int paddingTop = viewFindViewById.getPaddingTop();
                int i22 = this.f3178h;
                if (paddingTop != i22) {
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), i22, viewFindViewById.getPaddingEnd(), i21);
                    super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            }
        }
        COUIAlertDialogMessageView cOUIAlertDialogMessageView4 = this.f3201y;
        boolean z16 = (cOUIAlertDialogMessageView4 == null || TextUtils.isEmpty(cOUIAlertDialogMessageView4.getText())) ? false : true;
        FrameLayout frameLayout5 = this.f3195s;
        boolean z17 = frameLayout5 != null && frameLayout5.getChildCount() > 0;
        ViewGroup viewGroup4 = this.f3196t;
        boolean z18 = viewGroup4 != null && viewGroup4.getChildCount() > 0;
        COUIButtonBarLayout cOUIButtonBarLayout7 = this.f3200x;
        boolean z19 = cOUIButtonBarLayout7 != null && cOUIButtonBarLayout7.getChildCount() > 0;
        COUIDialogTitle cOUIDialogTitle = this.f3199w;
        if (cOUIDialogTitle != null && !TextUtils.isEmpty(cOUIDialogTitle.getText()) && ((z16 || z17 || z18 || z19) && this.f3189n)) {
            View view2 = this.f3193q;
            int measuredHeight4 = view2 != null ? view2.getMeasuredHeight() : 0;
            if (z18 && this.f3196t != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                if (measuredWidth <= 0) {
                    measuredWidth = (View.MeasureSpec.getSize(iMakeMeasureSpec) - getPaddingLeft()) - getPaddingRight();
                }
                if (measuredWidth > 0) {
                    this.f3196t.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
                }
            }
            if (z16) {
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView = this.f3197u;
                if (cOUIMaxHeightNestedScrollView == null || cOUIMaxHeightNestedScrollView.getChildCount() <= 0) {
                    childAt = this.f3201y;
                    if (childAt == null) {
                        childAt = null;
                    }
                } else {
                    childAt = this.f3197u.getChildAt(0);
                }
                if (childAt != null) {
                    measuredHeight4 += childAt.getMeasuredHeight();
                }
            }
            if (z18 && (viewGroup2 = this.f3196t) != null) {
                measuredHeight4 += viewGroup2.getMeasuredHeight();
            }
            if (z17 && (frameLayout2 = this.f3195s) != null && frameLayout2.getMeasuredHeight() > 0) {
                measuredHeight4 += this.f3195s.getMeasuredHeight();
            }
            if (z19 && (cOUIButtonBarLayout5 = this.f3200x) != null && cOUIButtonBarLayout5.getMeasuredHeight() > 0) {
                measuredHeight4 += this.f3200x.getMeasuredHeight();
            }
            this.f3186l0 = measuredHeight4;
            int i23 = this.f3170c;
            boolean z20 = i23 > 0 && measuredHeight2 >= i23 - getEffectiveBottomMargin();
            boolean z21 = i17 < this.f3186l0 || z20;
            if (this.P) {
                z21 = false;
            }
            w4.a.a("DialogMaxLinearLayout", "needMerge=" + z21 + ", availableHeight=" + i17 + ", atMaxHeight=" + z20 + ", contentHeight=" + i18);
            if (this.f3202z != null && ((((cOUIAlertDialogMessageView = this.f3201y) != null && cOUIAlertDialogMessageView.getParent() == this.f3202z) || (((frameLayout = this.f3195s) != null && frameLayout.getParent() == this.f3202z) || (((viewGroup = this.f3196t) != null && viewGroup.getParent() == this.f3202z) || ((cOUIButtonBarLayout3 = this.f3200x) != null && cOUIButtonBarLayout3.getParent() == this.f3202z)))) && !z21)) {
                View view3 = this.S;
                if (view3 != null && (view3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.S.getLayoutParams();
                    int i24 = this.T;
                    if (i24 >= 0) {
                        marginLayoutParams2.topMargin = i24;
                    }
                    int i25 = this.U;
                    if (i25 >= 0) {
                        marginLayoutParams2.bottomMargin = i25;
                    }
                    int i26 = this.V;
                    if (i26 >= 0) {
                        marginLayoutParams2.setMarginStart(i26);
                    }
                    int i27 = this.W;
                    if (i27 >= 0) {
                        marginLayoutParams2.setMarginEnd(i27);
                    }
                    this.S.setLayoutParams(marginLayoutParams2);
                }
                COUIDialogTitle cOUIDialogTitle2 = this.f3199w;
                if (cOUIDialogTitle2 != null) {
                    i12 = 0;
                    cOUIDialogTitle2.setPaddingRelative(0, cOUIDialogTitle2.getPaddingTop(), 0, this.f3199w.getPaddingBottom());
                } else {
                    i12 = 0;
                }
                this.f3202z.setPadding(i12, i12, i12, i12);
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView2 = this.f3197u;
                if (cOUIMaxHeightNestedScrollView2 != null) {
                    cOUIMaxHeightNestedScrollView2.setVisibility(i12);
                }
                COUIMaxHeightScrollView cOUIMaxHeightScrollView4 = this.f3198v;
                if (cOUIMaxHeightScrollView4 != null) {
                    if (this.Q > 0) {
                        int maxHeight = cOUIMaxHeightScrollView4.getMaxHeight();
                        int i28 = this.Q;
                        if (maxHeight != i28) {
                            this.f3198v.setMaxHeight(i28);
                        }
                    }
                    if (this.R >= 0) {
                        int minHeight = this.f3198v.getMinHeight();
                        int i29 = this.R;
                        if (minHeight != i29) {
                            this.f3198v.setMinHeight(i29);
                        }
                    }
                    this.f3198v.setVisibility(0);
                }
                if (this.f3197u != null && (cOUIAlertDialogMessageView2 = this.f3201y) != null) {
                    ViewParent parent = cOUIAlertDialogMessageView2.getParent();
                    LinearLayout linearLayout = this.f3202z;
                    if (parent == linearLayout) {
                        linearLayout.removeView(this.f3201y);
                        View view4 = this.A;
                        if (view4 != null) {
                            this.f3202z.removeView(view4);
                        }
                        View view5 = this.B;
                        if (view5 != null) {
                            this.f3202z.removeView(view5);
                        }
                        this.f3197u.addView(this.f3201y);
                    }
                }
                FrameLayout frameLayout6 = this.f3195s;
                if (frameLayout6 != null) {
                    ViewParent parent2 = frameLayout6.getParent();
                    LinearLayout linearLayout2 = this.f3202z;
                    if (parent2 == linearLayout2) {
                        linearLayout2.removeView(this.f3195s);
                        View view6 = this.B;
                        if (view6 != null) {
                            this.f3202z.removeView(view6);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.G, this.H);
                        layoutParams.setMarginStart(this.F);
                        this.f3195s.setLayoutParams(layoutParams);
                        this.f3194r.addView(this.f3195s);
                    }
                }
                ViewGroup viewGroup5 = this.f3196t;
                if (viewGroup5 != null) {
                    ViewParent parent3 = viewGroup5.getParent();
                    LinearLayout linearLayout3 = this.f3202z;
                    if (parent3 == linearLayout3) {
                        linearLayout3.removeView(this.f3196t);
                        View view7 = this.C;
                        if (view7 != null) {
                            this.f3202z.removeView(view7);
                        }
                        if (this.f3196t.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f3196t.getLayoutParams();
                            marginLayoutParams3.setMarginStart(this.I);
                            this.f3196t.setLayoutParams(marginLayoutParams3);
                        }
                        this.f3192p.addView(this.f3196t);
                    }
                }
                if (this.N && (cOUIButtonBarLayout4 = this.f3200x) != null && (cOUIButtonBarLayout4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    this.f3200x.setTopMarginFlag(true);
                }
                COUIButtonBarLayout cOUIButtonBarLayout8 = this.f3200x;
                if (cOUIButtonBarLayout8 != null) {
                    ViewParent parent4 = cOUIButtonBarLayout8.getParent();
                    LinearLayout linearLayout4 = this.f3202z;
                    if (parent4 != linearLayout4 || this.f3169b0 == null) {
                        z10 = false;
                    } else {
                        linearLayout4.removeView(this.f3200x);
                        ViewGroup.LayoutParams layoutParams2 = this.f3167a0;
                        if (layoutParams2 != null) {
                            this.f3169b0.addView(this.f3200x, layoutParams2);
                        } else {
                            this.f3169b0.addView(this.f3200x);
                        }
                        z10 = false;
                        this.f3169b0.setVisibility(0);
                        this.f3169b0 = null;
                        this.f3167a0 = null;
                    }
                } else {
                    z10 = false;
                }
                this.O = z10;
            }
            if (z21 && !this.O) {
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView3 = this.f3197u;
                int paddingTop2 = cOUIMaxHeightNestedScrollView3 != null ? cOUIMaxHeightNestedScrollView3.getPaddingTop() : 0;
                int i30 = this.U;
                if (i30 < 0) {
                    i30 = 0;
                }
                int i31 = i30 + paddingTop2;
                if (this.f3202z == null) {
                    this.f3202z = new LinearLayout(getContext());
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.gravity = 48;
                    this.f3202z.setLayoutParams(layoutParams3);
                    this.f3202z.setOrientation(1);
                    this.f3198v.removeAllViews();
                    this.f3198v.addView(this.f3202z);
                    this.f3202z.addView(this.f3199w);
                    if (z16) {
                        this.A = new View(getContext());
                        this.A.setLayoutParams(new LinearLayout.LayoutParams(-1, i31));
                    }
                    if (z17) {
                        this.B = new View(getContext());
                        if (z16) {
                            i11 = i19;
                        } else {
                            i11 = this.U;
                            if (i11 < 0) {
                                i11 = 0;
                            }
                        }
                        this.B.setLayoutParams(new LinearLayout.LayoutParams(-1, i11));
                    }
                    if (z18) {
                        this.C = new View(getContext());
                        if (!z16 && (i19 = this.U) < 0) {
                            i19 = 0;
                        }
                        this.C.setLayoutParams(new LinearLayout.LayoutParams(-1, i19));
                    }
                }
                View view8 = this.S;
                if (view8 != null && (view8.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.S.getLayoutParams();
                    marginLayoutParams4.topMargin = 0;
                    marginLayoutParams4.bottomMargin = 0;
                    marginLayoutParams4.setMarginStart(0);
                    marginLayoutParams4.setMarginEnd(0);
                    this.S.setLayoutParams(marginLayoutParams4);
                }
                COUIDialogTitle cOUIDialogTitle3 = this.f3199w;
                if (cOUIDialogTitle3 != null) {
                    int i32 = this.V;
                    if (i32 < 0) {
                        i32 = 0;
                    }
                    int i33 = this.W;
                    if (i33 < 0) {
                        i33 = 0;
                    }
                    cOUIDialogTitle3.setPaddingRelative(i32, cOUIDialogTitle3.getPaddingTop(), i33, this.f3199w.getPaddingBottom());
                }
                if (!z19 || (cOUIButtonBarLayout2 = this.f3200x) == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = cOUIButtonBarLayout2.getMeasuredHeight();
                    if (cOUIButtonBarLayout2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) cOUIButtonBarLayout2.getLayoutParams();
                        measuredHeight = marginLayoutParams5.topMargin + marginLayoutParams5.bottomMargin + measuredHeight;
                    }
                }
                COUIDialogTitle cOUIDialogTitle4 = this.f3199w;
                int measuredHeight5 = cOUIDialogTitle4 != null ? cOUIDialogTitle4.getMeasuredHeight() : 0;
                StringBuilder sbR = a0.c.r("mergeButtonIntoTitle: contentH=", i18, measuredHeight, ", buttonH=", ", titleH=");
                sbR.append(measuredHeight5);
                w4.a.a("DialogMaxLinearLayout", sbR.toString());
                boolean z22 = (i18 - measuredHeight5) - measuredHeight < this.j * 2;
                int i34 = this.M;
                this.f3202z.setPadding(0, this.T, 0, (z18 || z17) ? 0 : i34);
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView4 = this.f3197u;
                if (cOUIMaxHeightNestedScrollView4 != null) {
                    cOUIMaxHeightNestedScrollView4.setVisibility(8);
                }
                if (z16 && this.f3197u != null && this.f3201y.getParent() != this.f3202z) {
                    if (this.A.getLayoutParams() != null && this.A.getLayoutParams().height != i31) {
                        this.A.getLayoutParams().height = i31;
                    }
                    this.f3197u.removeView(this.f3201y);
                    this.f3202z.addView(this.A);
                    this.f3202z.addView(this.f3201y);
                }
                if (z17 && this.f3195s.getParent() != this.f3202z) {
                    ViewGroup.LayoutParams layoutParams4 = this.f3195s.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        this.F = ((ViewGroup.MarginLayoutParams) layoutParams4).getMarginStart();
                    } else {
                        this.F = 0;
                    }
                    this.G = layoutParams4.width;
                    this.H = layoutParams4.height;
                    this.f3194r.removeView(this.f3195s);
                    int i35 = this.G;
                    if (i35 == -1) {
                        i35 = -1;
                    }
                    int i36 = this.H;
                    if (i36 == -1) {
                        i36 = -2;
                    }
                    v1 v1Var = new v1(i35, i36);
                    v1Var.setMarginStart(Math.max(0, this.F - (this.D - this.E)));
                    if (this.B.getParent() != null) {
                        this.f3202z.removeView(this.B);
                    }
                    this.f3202z.addView(this.B);
                    this.f3202z.addView(this.f3195s, v1Var);
                }
                if (z18 && this.f3196t.getParent() != this.f3202z) {
                    if (this.f3196t.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        this.I = ((ViewGroup.MarginLayoutParams) this.f3196t.getLayoutParams()).getMarginStart();
                    }
                    this.f3192p.removeView(this.f3196t);
                    v1 v1Var2 = new v1(-1, -2);
                    v1Var2.setMarginStart(0);
                    if (this.f3196t.getMeasuredHeight() > 0) {
                        ((LinearLayout.LayoutParams) v1Var2).height = this.f3196t.getMeasuredHeight();
                    }
                    if (this.C.getParent() != null) {
                        this.f3202z.removeView(this.C);
                    }
                    this.f3202z.addView(this.C);
                    this.f3202z.addView(this.f3196t, v1Var2);
                }
                if (z22 && (cOUIButtonBarLayout = this.f3200x) != null && cOUIButtonBarLayout.getParent() != this.f3202z && (this.f3200x.getParent() instanceof COUIMaxHeightNestedScrollView)) {
                    this.f3169b0 = (COUIMaxHeightNestedScrollView) this.f3200x.getParent();
                    this.f3167a0 = this.f3200x.getLayoutParams();
                    this.f3169b0.removeView(this.f3200x);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams5.topMargin = i34;
                    this.f3202z.addView(this.f3200x, layoutParams5);
                    this.f3169b0.setVisibility(8);
                    this.f3202z.setPadding(0, this.T, 0, 0);
                }
                COUIButtonBarLayout cOUIButtonBarLayout9 = this.f3200x;
                if (cOUIButtonBarLayout9 != null && (cOUIButtonBarLayout9.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.f3200x.getLayoutParams();
                    if ((z18 || z17 || marginLayoutParams6.topMargin == this.K) && marginLayoutParams6.topMargin != 0) {
                        marginLayoutParams6.topMargin = 0;
                        this.f3200x.setLayoutParams(marginLayoutParams6);
                        this.N = true;
                        this.f3200x.setTopMarginFlag(false);
                    }
                }
                int i37 = this.f3186l0;
                COUIMaxHeightScrollView cOUIMaxHeightScrollView5 = this.f3198v;
                if (cOUIMaxHeightScrollView5 != null && (z18 || z16 || z17)) {
                    if (this.J == -1) {
                        this.J = cOUIMaxHeightScrollView5.getMaxHeight();
                    }
                    int iMin = Math.min(Math.min(this.f3170c, i17) - this.j, i37);
                    COUIButtonBarLayout cOUIButtonBarLayout10 = this.f3200x;
                    int measuredHeight6 = iMin - ((cOUIButtonBarLayout10 == null || z22) ? 0 : cOUIButtonBarLayout10.getMeasuredHeight());
                    if (this.f3198v.getMaxHeight() != measuredHeight6 && measuredHeight6 > 0) {
                        this.f3198v.setMaxHeight(measuredHeight6);
                    }
                }
                this.O = true;
            }
        }
        COUIButtonBarLayout cOUIButtonBarLayout11 = this.f3200x;
        if (cOUIButtonBarLayout11 == null || this.O) {
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        } else {
            COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView5 = cOUIButtonBarLayout11.getParent() instanceof COUIMaxHeightNestedScrollView ? (COUIMaxHeightNestedScrollView) this.f3200x.getParent() : null;
            if (cOUIMaxHeightNestedScrollView5 != null && (view = this.f3193q) != null) {
                cOUIMaxHeightNestedScrollView5.setMaxHeight(i17 - view.getMeasuredHeight());
            }
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        this.P = false;
    }

    public void setBlurBackgroundWindow(boolean z10) {
        this.d0 = z10;
        if (z10 && this.f3188m0 == null) {
            b();
        }
    }

    public void setCustomDialogPaddingBottom(int i7) {
        this.f3184k0 = i7;
    }

    public void setHasLoading(boolean z10) {
        this.f3175f0 = z10;
    }

    public void setHasMessageMerge(boolean z10) {
        this.f3189n = z10;
    }

    @Deprecated
    public void setIsSupportRoundCornerWhenBlur(boolean z10) {
    }

    public void setIsTiny(boolean z10) {
        this.f3177g0 = z10;
    }

    public void setMaxHeight(int i7) {
        this.f3170c = i7;
        this.d = 0;
    }

    public void setMaxWidth(int i7) {
        this.f3168b = i7;
    }

    public void setNeedMinHeight(int i7) {
        this.f3172e = i7;
    }

    public void setNeedReMeasureLayoutId(int i7) {
        this.f3174f = i7;
    }

    public void setNeedSetPaddingLayoutId(int i7) {
        this.f3176g = i7;
    }

    public void setSupportDynamicMarginTop(boolean z10) {
        this.f3181i0 = z10;
    }

    public COUIAlertDialogMaxLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3166a = new Rect();
        this.f3174f = -1;
        this.f3176g = -1;
        this.f3189n = true;
        this.E = 5;
        this.J = -1;
        this.O = false;
        this.Q = -1;
        this.R = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.d0 = false;
        this.f3173e0 = false;
        this.f3175f0 = false;
        this.f3177g0 = false;
        this.f3181i0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogMaxLinearLayout);
        this.f3168b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxWidth, 0);
        this.f3170c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxHeight, 0);
        this.f3178h = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_top_message);
        this.f3180i = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message);
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_vertical);
        this.f3183k = dimensionPixelSize;
        this.f3185l = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_bottom_with_navigation_bar);
        this.j = dimensionPixelSize;
        this.f3187m = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_horizontal);
        getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_content_panel_layout_min_height);
        this.f3191o = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_customview_min_height);
        Resources resources = getResources();
        int i7 = com.support.dialog.R$dimen.coui_alert_dialog_message_padding_left;
        this.D = resources.getDimensionPixelSize(i7);
        getResources().getDimensionPixelSize(i7);
        this.K = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.L = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment);
        this.M = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_tallDialog);
        this.f3173e0 = i.j() && i.h();
        this.f3171c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_clip_radius_root, -1);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
