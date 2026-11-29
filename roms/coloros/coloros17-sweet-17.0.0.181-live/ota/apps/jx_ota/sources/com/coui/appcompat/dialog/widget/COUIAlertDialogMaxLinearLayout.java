package com.coui.appcompat.dialog.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.v1;
import androidx.core.widget.NestedScrollView;
import b3.d;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$drawable;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import com.support.dialog.R$styleable;
import o9.e;
import okio.Segment;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIAlertDialogMaxLinearLayout extends LinearLayout {
    public COUIMaxHeightScrollView A;
    public COUIDialogTitle B;
    public COUIButtonBarLayout C;
    public COUIAlertDialogMessageView D;
    public LinearLayout E;
    public View F;
    public View G;
    public View H;
    public final int I;
    public final int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final int P;
    public final int Q;
    public final int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3475a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public View f3476a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3477b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f3478b0;
    public int c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3479c0;
    public int d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3480e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3481e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3482f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3483f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3484g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ViewGroup.LayoutParams f3485g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3486h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public COUIMaxHeightNestedScrollView f3487h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3488i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3489i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3490j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f3491j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f3492k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f3493l0;
    public boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Boolean f3494n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f3495o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3496p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f3497p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f3498q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3499r;
    public int r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3500s;
    public int s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3501t;
    public View t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewGroup f3502u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public View f3503u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f3504v;
    public Drawable v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public FrameLayout f3505w;
    public boolean w0;
    public FrameLayout x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f3506x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewGroup f3507y;
    public boolean y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public COUIMaxHeightNestedScrollView f3508z;

    public COUIAlertDialogMaxLinearLayout(Context context) {
        super(context);
        this.f3475a = new Rect();
        this.f3480e = -1;
        this.f3500s = true;
        this.J = 5;
        this.O = -1;
        this.T = false;
        this.V = -1;
        this.W = -1;
        this.f3478b0 = -1;
        this.f3479c0 = -1;
        this.d0 = -1;
        this.f3481e0 = -1;
        this.f3483f0 = -1;
        this.f3491j0 = false;
        this.f3492k0 = false;
        this.f3493l0 = false;
        this.m0 = false;
        this.f3497p0 = false;
    }

    public static int d(View view, int i9) {
        if (!(view instanceof ScrollView) && !(view instanceof NestedScrollView)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    int iD = d(viewGroup.getChildAt(i10), i9);
                    if (iD > 0) {
                        return iD;
                    }
                }
            }
            return 0;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        if (viewGroup2.getChildCount() <= 0) {
            return 0;
        }
        View childAt = viewGroup2.getChildAt(0);
        int paddingLeft = (i9 - viewGroup2.getPaddingLeft()) - viewGroup2.getPaddingRight();
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        boolean z10 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        if (z10) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            paddingLeft -= marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
        }
        if (paddingLeft > 0) {
            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        } else if (childAt.getMeasuredHeight() <= 0) {
            return 0;
        }
        int measuredHeight = childAt.getMeasuredHeight();
        if (z10) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            measuredHeight += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
        }
        return viewGroup2.getPaddingBottom() + viewGroup2.getPaddingTop() + measuredHeight;
    }

    private int getEffectiveBottomMargin() {
        if (this.m0) {
            return 0;
        }
        int i9 = this.r0;
        if (i9 > 0) {
            return i9;
        }
        int i10 = this.f3498q0;
        return i10 > 0 ? i10 : this.f3488i;
    }

    private int getStatusBarHeightForTopMargin() {
        return this.f3490j;
    }

    private void setOnApplyWindowInsetsListener(boolean z10) {
        Activity activityC = d.c(getContext());
        if (activityC == null) {
            return;
        }
        ViewGroup viewGroup = (activityC.getWindow() == null || !(activityC.getWindow().getDecorView() instanceof ViewGroup)) ? null : (ViewGroup) activityC.getWindow().getDecorView();
        if (viewGroup == null) {
            Log.e("DialogMaxLinearLayout", "setOnApplyWindowInsetsListener rootViewGroup == null");
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            Log.e("DialogMaxLinearLayout", "setOnApplyWindowInsetsListener decor == null");
        } else if (z10) {
            childAt.setOnApplyWindowInsetsListener(new a(this));
        } else {
            childAt.setOnApplyWindowInsetsListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutLineProviderInternal(Outline outline) {
        int measuredWidth;
        int measuredHeight;
        int i9;
        int effectiveBottomMargin = this.f3486h - getEffectiveBottomMargin();
        if (this.f3493l0 || this.m0) {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            i9 = 0;
            if (this.m0) {
                measuredHeight += this.f3489i0;
            } else if (this.f3493l0) {
                measuredHeight = Math.max(0, getMeasuredHeight() - this.f3486h);
            }
        } else {
            int measuredWidth2 = getMeasuredWidth();
            int i10 = this.f3499r;
            measuredWidth = measuredWidth2 - (i10 * 2);
            measuredHeight = getMeasuredHeight() - this.f3486h;
            i9 = i10;
        }
        boolean zK0 = e.k0(this.f3491j0);
        boolean z10 = this.f3492k0;
        if (!zK0) {
            outline.setRoundRect(i9, effectiveBottomMargin, i9 + measuredWidth, effectiveBottomMargin + measuredHeight, this.f3489i0);
        } else if (e.t() == 0 || (this.f3491j0 && s4.a.t() == 37)) {
            new OplusOutline(outline).setSmoothRoundRect(i9, effectiveBottomMargin, i9 + measuredWidth, effectiveBottomMargin + measuredHeight, this.f3489i0, a8.e.z(R$dimen.coui_round_corner_xxxl_weight, getContext()));
        } else if (e.t() == 1 && z10) {
            OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, e.t());
            if (s4.a.t() > 37) {
                oplusOutlineAdapter.setSmoothRoundRect(i9, effectiveBottomMargin, i9 + measuredWidth, effectiveBottomMargin + measuredHeight, this.f3489i0, getContext().getResources().getFloat(R$dimen.weight_16_1_large));
            } else {
                oplusOutlineAdapter.setSmoothRoundRect(i9, effectiveBottomMargin, i9 + measuredWidth, effectiveBottomMargin + measuredHeight, this.f3489i0);
            }
        } else {
            outline.setRoundRect(i9, effectiveBottomMargin, i9 + measuredWidth, effectiveBottomMargin + measuredHeight, this.f3489i0);
        }
        e2.a.d("DialogMaxLinearLayout", "getOutline: mBlurBackgroundWindow = " + this.f3491j0 + " isSupportRoundCornerWhenBlur=" + e.C() + " mIsSupportSmoothRoundCorner=" + z10 + " mRadius=" + this.f3489i0);
    }

    public final void b(boolean z10, boolean z11, boolean z12, int i9, boolean z13) {
        COUIMaxHeightScrollView cOUIMaxHeightScrollView = this.A;
        if (cOUIMaxHeightScrollView == null) {
            return;
        }
        if (z11 || z10 || z12 || z13) {
            if (this.O == -1) {
                this.O = cOUIMaxHeightScrollView.getMaxHeight();
            }
            int i10 = this.c;
            if (i10 > 0) {
                i9 = Math.min(i10, i9 + this.f3486h) - this.f3486h;
            }
            COUIButtonBarLayout cOUIButtonBarLayout = this.C;
            int measuredHeight = i9 - ((cOUIButtonBarLayout == null || z13) ? 0 : cOUIButtonBarLayout.getMeasuredHeight());
            if (this.A.getMaxHeight() == measuredHeight || measuredHeight <= 0) {
                return;
            }
            this.A.setMaxHeight(measuredHeight);
        }
    }

    public final void c() {
        if (this.f3506x0) {
            if (this.B == null) {
                this.B = (COUIDialogTitle) findViewById(R$id.alertTitle);
            }
            if (this.D == null) {
                this.D = (COUIAlertDialogMessageView) findViewById(R.id.message);
            }
            COUIDialogTitle cOUIDialogTitle = this.B;
            if (cOUIDialogTitle != null) {
                cOUIDialogTitle.setTextAppearance(this.m0 ? R$style.COUIDialogTextAppearance_Title_Tiny_AiPayment : R$style.COUIDialogTextAppearance_Title_AiPayment);
            }
            COUIAlertDialogMessageView cOUIAlertDialogMessageView = this.D;
            if (cOUIAlertDialogMessageView != null) {
                cOUIAlertDialogMessageView.setTextColor(a8.e.v(R$attr.couiColorAiPaymentDialogMessage, getContext()));
            }
        }
    }

    public final void e() {
        if (this.v0 == null) {
            return;
        }
        if (!(getBackground() instanceof InsetDrawable)) {
            this.v0 = null;
            return;
        }
        InsetDrawable insetDrawable = (InsetDrawable) getBackground();
        Rect rect = this.f3475a;
        insetDrawable.getPadding(rect);
        setBackground(new InsetDrawable(this.v0, rect.left, rect.top, rect.right, rect.bottom));
        this.v0 = null;
    }

    public final boolean f() {
        if (this.w0) {
            return false;
        }
        if (this.f3494n0 == null) {
            Drawable drawable = getContext().getDrawable(R$drawable.coui_alert_dialog_background);
            this.f3494n0 = Boolean.valueOf((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable));
        }
        return this.f3494n0.booleanValue() && !this.m0;
    }

    public final void g() {
        if (this.t0 == null) {
            this.t0 = findViewById(R$id.rootView);
        }
        View view = this.t0;
        if (view instanceof COUIAlertDialogRootLayout) {
            COUIAlertDialogRootLayout cOUIAlertDialogRootLayout = (COUIAlertDialogRootLayout) view;
            int i9 = this.f3489i0;
            boolean z10 = this.m0;
            if (cOUIAlertDialogRootLayout.c == i9 && cOUIAlertDialogRootLayout.d == z10) {
                return;
            }
            cOUIAlertDialogRootLayout.c = i9;
            cOUIAlertDialogRootLayout.d = z10;
            cOUIAlertDialogRootLayout.a();
        }
    }

    public int getMaxWidth() {
        return this.f3477b;
    }

    public final void h(boolean z10) {
        boolean z11;
        View decorView;
        WindowInsets rootWindowInsets;
        Insets insets;
        boolean z12;
        int dimensionPixelSize;
        Insets insets2;
        boolean z13 = this.m0;
        int i9 = this.f3488i;
        if (z13) {
            this.f3498q0 = 0;
        } else if (this.r0 <= 0) {
            Activity activityC = d.c(getContext());
            if (activityC != null && s4.a.g(34, 12) && FlexibleWindowManager.getInstance().getFlexibleWindowState(activityC) == 1) {
                this.f3498q0 = i9;
            } else {
                Context context = getContext();
                if (context != null) {
                    try {
                        int i10 = Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0);
                        z11 = i10 == 2 || i10 == 3;
                    } catch (Exception e3) {
                        e2.a.c("COUIBottomAlertDialogAdjustUtil", "Failed to check gesture navigation mode: " + e3.getMessage());
                    }
                    Activity activityC2 = d.c(getContext());
                    int i11 = (activityC2 == null || (decorView = activityC2.getWindow().getDecorView()) == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars())) == null) ? -1 : insets.bottom;
                    if (z11) {
                        if (i11 <= 0) {
                            this.f3498q0 = 0;
                        } else {
                            this.f3498q0 = Math.max(0, i9 - i11);
                        }
                    } else if (i11 <= 0) {
                        this.f3498q0 = i9;
                    } else {
                        this.f3498q0 = this.f3496p - i11;
                    }
                }
            }
        }
        boolean z14 = getBackground() instanceof InsetDrawable;
        Rect rect = this.f3475a;
        if (z14) {
            int effectiveBottomMargin = getEffectiveBottomMargin();
            if (this.m0 || effectiveBottomMargin > 0) {
                InsetDrawable insetDrawable = (InsetDrawable) getBackground();
                insetDrawable.getPadding(rect);
                rect.bottom = effectiveBottomMargin;
                int i12 = effectiveBottomMargin - i9;
                this.c = (this.c - this.d) + i12;
                this.d = i12;
                e2.a.a("DialogMaxLinearLayout", "refresh paddingBottom:" + rect.top);
                setBackground(new InsetDrawable(insetDrawable.getDrawable(), rect.left, rect.top, rect.right, rect.bottom));
                this.f3486h = rect.top + rect.bottom;
            }
        }
        if (z10) {
            Activity activityC3 = d.c(getContext());
            boolean z15 = activityC3 != null && s4.a.g(34, 12) && FlexibleWindowManager.getInstance().getFlexibleWindowState(activityC3) == 1;
            Activity activityC4 = d.c(getContext());
            if (activityC4 != null) {
                z12 = (activityC4.getWindow().getDecorView().getRootWindowInsets() == null || (insets2 = activityC4.getWindow().getDecorView().getRootWindowInsets().getInsets(1)) == null || insets2.top != 0) ? z15 : true;
                boolean z16 = (activityC4.getWindow().getAttributes().flags & Segment.SHARE_MINIMUM) == 1024;
                boolean z17 = (activityC4.getWindow().getDecorView().getSystemUiVisibility() & 4) == 4;
                if (z16 || z17) {
                    z12 = true;
                }
            } else {
                z12 = getRootView().getRootWindowInsets() != null ? !getRootView().getRootWindowInsets().isVisible(1) : z15;
            }
            if (this.f3495o0 != z12 && (getBackground() instanceof InsetDrawable)) {
                InsetDrawable insetDrawable2 = (InsetDrawable) getBackground();
                insetDrawable2.getPadding(rect);
                if (z12) {
                    if (z15) {
                        dimensionPixelSize = getStatusBarHeightForTopMargin();
                    } else {
                        Context context2 = getContext();
                        int identifier = context2.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
                        if (identifier > 0) {
                            try {
                                dimensionPixelSize = context2.getApplicationContext().getResources().getDimensionPixelSize(identifier);
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                dimensionPixelSize = -1;
                            }
                        } else {
                            dimensionPixelSize = -1;
                        }
                    }
                    this.c += dimensionPixelSize;
                    rect.top = dimensionPixelSize;
                } else {
                    this.c -= rect.top;
                    rect.top = 0;
                }
                e2.a.a("DialogMaxLinearLayout", "refresh paddingTop:" + rect.top);
                setBackground(new InsetDrawable(insetDrawable2.getDrawable(), rect.left, rect.top, rect.right, rect.bottom));
                this.f3486h = rect.top + rect.bottom;
            }
            this.f3495o0 = z12;
        }
        if (this.f3489i0 == -1) {
            if (!this.f3492k0) {
                this.f3489i0 = a8.e.x(R$attr.couiRoundCornerXXXXL, getContext());
            } else if (e.t() == 0 || (this.f3491j0 && s4.a.t() == 37)) {
                this.f3489i0 = a8.e.x(R$attr.couiRoundCornerXXXXLRadius, getContext());
            } else if (e.t() != 1) {
                this.f3489i0 = a8.e.x(R$attr.couiRoundCornerXXXXL, getContext());
            } else if (s4.a.t() > 37) {
                this.f3489i0 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_round_corner_xxxxl_radius_large_16_1);
            } else {
                this.f3489i0 = a8.e.x(R$attr.couiRoundCornerXXXXL, getContext());
            }
        }
        if (this.f3489i0 > 0) {
            setClipToOutline(!f());
            setOutlineProvider(new c2.a(this, 11));
        }
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setOnApplyWindowInsetsListener(true);
        h(true);
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.U = true;
        this.O = -1;
        this.V = -1;
        this.W = -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        setOnApplyWindowInsetsListener(false);
        this.T = false;
        this.y0 = false;
        this.V = -1;
        this.W = -1;
        this.f3478b0 = -1;
        this.f3479c0 = -1;
        this.d0 = -1;
        this.f3481e0 = -1;
        super.onDetachedFromWindow();
        e();
        this.w0 = false;
        this.f3503u0 = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        View view = this.f3503u0;
        if (view == null || this.t0 == null || view.getVisibility() != 0) {
            return;
        }
        int width = this.t0.getWidth();
        int height = this.t0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f3503u0.layout(0, 0, width, height);
    }

    /* JADX WARN: Code duplicated, block: B:306:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x0161  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        COUIMaxHeightScrollView cOUIMaxHeightScrollView;
        int lineCount;
        int lineCount2;
        int i11;
        int i12;
        boolean z10;
        int measuredHeight;
        COUIButtonBarLayout cOUIButtonBarLayout;
        COUIButtonBarLayout cOUIButtonBarLayout2;
        int i13;
        int i14;
        COUIAlertDialogMessageView cOUIAlertDialogMessageView;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        COUIButtonBarLayout cOUIButtonBarLayout3;
        int i15;
        boolean z11;
        COUIButtonBarLayout cOUIButtonBarLayout4;
        COUIAlertDialogMessageView cOUIAlertDialogMessageView2;
        COUIButtonBarLayout cOUIButtonBarLayout5;
        FrameLayout frameLayout2;
        int measuredHeight2;
        ViewGroup viewGroup2;
        View childAt;
        View viewFindViewById;
        int i16 = this.f3477b;
        int iMakeMeasureSpec = i16 > 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i9), i16), View.MeasureSpec.getMode(i9)) : i9;
        int i17 = this.c;
        int iMakeMeasureSpec2 = i17 > 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), i17), View.MeasureSpec.getMode(i10)) : i10;
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredHeight3 = getMeasuredHeight();
        if (this.A == null) {
            try {
                this.t0 = findViewById(R$id.rootView);
                this.f3504v = findViewById(R$id.topPanel);
                this.f3505w = (FrameLayout) findViewById(R$id.customPanel);
                this.x = (FrameLayout) findViewById(R$id.custom);
                this.f3502u = (ViewGroup) findViewById(R$id.contentPanel);
                this.f3507y = (ViewGroup) findViewById(R$id.listPanel);
                this.B = (COUIDialogTitle) findViewById(R$id.alertTitle);
                this.D = (COUIAlertDialogMessageView) findViewById(R.id.message);
                this.f3508z = (COUIMaxHeightNestedScrollView) findViewById(R$id.scrollView);
                COUIMaxHeightScrollView cOUIMaxHeightScrollView2 = (COUIMaxHeightScrollView) findViewById(R$id.alert_title_scroll_view);
                this.A = cOUIMaxHeightScrollView2;
                if (this.V < 0 && cOUIMaxHeightScrollView2 != null) {
                    this.V = cOUIMaxHeightScrollView2.getMaxHeight();
                }
                if (this.W < 0 && (cOUIMaxHeightScrollView = this.A) != null) {
                    this.W = cOUIMaxHeightScrollView.getMinHeight();
                }
                this.C = (COUIButtonBarLayout) findViewById(R$id.buttonPanel);
                View viewFindViewById2 = findViewById(R$id.title_template);
                this.f3476a0 = viewFindViewById2;
                if (viewFindViewById2 != null && (viewFindViewById2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3476a0.getLayoutParams();
                    this.f3478b0 = marginLayoutParams.topMargin;
                    this.f3479c0 = marginLayoutParams.bottomMargin;
                    this.d0 = marginLayoutParams.getMarginStart();
                    this.f3481e0 = marginLayoutParams.getMarginEnd();
                }
            } catch (Exception e3) {
                Log.e("DialogMaxLinearLayout", "Failed to get type conversion. message e:" + e3.getMessage());
                this.f3500s = false;
                this.U = false;
                return;
            }
        }
        c();
        COUIAlertDialogMessageView cOUIAlertDialogMessageView3 = this.D;
        if (cOUIAlertDialogMessageView3 != null) {
            lineCount = cOUIAlertDialogMessageView3.getLineCount();
            lineCount2 = this.B.getLineCount();
        } else {
            lineCount = 0;
            lineCount2 = 0;
        }
        Rect rect = this.f3475a;
        getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height();
        int i18 = this.f3486h;
        int i19 = iHeight - i18;
        int iMin = this.c - i18;
        if (iMin <= 0 || i19 <= 0) {
            Activity activityC = d.c(getContext());
            if (activityC != null) {
                activityC.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                int iHeight2 = rect.height() - this.f3486h;
                if (iMin <= 0 || iHeight2 <= 0) {
                    i11 = getResources().getDisplayMetrics().heightPixels - this.f3486h;
                    if (i11 > 0 && iMin > 0) {
                        iMin = Math.min(i11, iMin);
                    }
                } else {
                    iMin = Math.min(iHeight2, iMin);
                }
            } else {
                i11 = getResources().getDisplayMetrics().heightPixels - this.f3486h;
                if (i11 > 0) {
                    iMin = Math.min(i11, iMin);
                }
            }
        } else {
            iMin = Math.min(i19, iMin);
        }
        int i20 = measuredHeight3 - this.f3486h;
        int i21 = this.f3480e;
        int i22 = this.Q;
        if (i21 != -1) {
            boolean z12 = lineCount2 > 1;
            boolean z13 = lineCount > 1;
            COUIButtonBarLayout cOUIButtonBarLayout6 = this.C;
            boolean z14 = cOUIButtonBarLayout6 != null && cOUIButtonBarLayout6.getButtonCount() > 1 && this.C.getOrientation() == 1;
            FrameLayout frameLayout3 = this.x;
            boolean z15 = frameLayout3 != null && frameLayout3.getMeasuredHeight() > this.f3501t;
            ViewGroup viewGroup3 = this.f3507y;
            boolean z16 = viewGroup3 != null && viewGroup3.getChildCount() > 0;
            FrameLayout frameLayout4 = this.x;
            int i23 = (z16 || (frameLayout4 != null && frameLayout4.getChildCount() > 0)) ? i22 : this.f3484g;
            if ((z12 || z13 || z14 || z15) && (viewFindViewById = findViewById(this.f3480e)) != null) {
                int paddingTop = viewFindViewById.getPaddingTop();
                int i24 = this.f3482f;
                if (paddingTop != i24) {
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), i24, viewFindViewById.getPaddingEnd(), i23);
                    super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            }
        }
        COUIAlertDialogMessageView cOUIAlertDialogMessageView4 = this.D;
        boolean z17 = (cOUIAlertDialogMessageView4 == null || TextUtils.isEmpty(cOUIAlertDialogMessageView4.getText())) ? false : true;
        FrameLayout frameLayout5 = this.x;
        boolean z18 = frameLayout5 != null && frameLayout5.getChildCount() > 0;
        ViewGroup viewGroup4 = this.f3507y;
        boolean z19 = viewGroup4 != null && viewGroup4.getChildCount() > 0;
        COUIButtonBarLayout cOUIButtonBarLayout7 = this.C;
        boolean z20 = cOUIButtonBarLayout7 != null && cOUIButtonBarLayout7.getChildCount() > 0;
        COUIDialogTitle cOUIDialogTitle = this.B;
        if (cOUIDialogTitle == null || TextUtils.isEmpty(cOUIDialogTitle.getText()) || !((z17 || z18 || z19 || z20) && this.f3500s)) {
            i12 = 1073741824;
            z10 = true;
        } else {
            View view = this.f3504v;
            int measuredHeight4 = view != null ? view.getMeasuredHeight() : 0;
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            if (measuredWidth <= 0) {
                measuredWidth = (View.MeasureSpec.getSize(iMakeMeasureSpec) - getPaddingLeft()) - getPaddingRight();
            }
            int i25 = measuredWidth;
            if (z19 && this.f3507y != null && i25 > 0) {
                this.f3507y.measure(View.MeasureSpec.makeMeasureSpec(i25, 1073741824), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
            }
            if (z17) {
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView = this.f3508z;
                if (cOUIMaxHeightNestedScrollView == null || cOUIMaxHeightNestedScrollView.getChildCount() <= 0) {
                    childAt = this.D;
                    if (childAt == null) {
                        childAt = null;
                    }
                } else {
                    childAt = this.f3508z.getChildAt(0);
                }
                if (childAt != null) {
                    measuredHeight4 += childAt.getMeasuredHeight();
                }
            }
            if (z19 && (viewGroup2 = this.f3507y) != null) {
                measuredHeight4 += viewGroup2.getMeasuredHeight();
            }
            if (z18 && (frameLayout2 = this.x) != null) {
                if (i25 <= 0) {
                    measuredHeight2 = frameLayout2.getMeasuredHeight();
                } else {
                    frameLayout2.measure(View.MeasureSpec.makeMeasureSpec(i25, 1073741824), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
                    measuredHeight2 = frameLayout2.getMeasuredHeight();
                }
                int iMax = Math.max(measuredHeight2, d(this.x, i25));
                if (iMax > 0) {
                    measuredHeight4 += iMax;
                }
            }
            if (z20 && (cOUIButtonBarLayout5 = this.C) != null && cOUIButtonBarLayout5.getMeasuredHeight() > 0) {
                measuredHeight4 += this.C.getMeasuredHeight();
            }
            this.s0 = measuredHeight4;
            int i26 = this.c;
            boolean z21 = iMin < this.s0 || (i26 > 0 && measuredHeight3 >= i26 - getEffectiveBottomMargin());
            if (this.U) {
                z21 = false;
            }
            if (this.E != null && ((((cOUIAlertDialogMessageView = this.D) != null && cOUIAlertDialogMessageView.getParent() == this.E) || (((frameLayout = this.x) != null && frameLayout.getParent() == this.E) || (((viewGroup = this.f3507y) != null && viewGroup.getParent() == this.E) || ((cOUIButtonBarLayout3 = this.C) != null && cOUIButtonBarLayout3.getParent() == this.E)))) && !z21)) {
                View view2 = this.f3476a0;
                if (view2 != null && (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f3476a0.getLayoutParams();
                    int i27 = this.f3478b0;
                    if (i27 >= 0) {
                        marginLayoutParams2.topMargin = i27;
                    }
                    int i28 = this.f3479c0;
                    if (i28 >= 0) {
                        marginLayoutParams2.bottomMargin = i28;
                    }
                    int i29 = this.d0;
                    if (i29 >= 0) {
                        marginLayoutParams2.setMarginStart(i29);
                    }
                    int i30 = this.f3481e0;
                    if (i30 >= 0) {
                        marginLayoutParams2.setMarginEnd(i30);
                    }
                    this.f3476a0.setLayoutParams(marginLayoutParams2);
                }
                View view3 = this.f3504v;
                if (view3 != null && (view3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f3504v.getLayoutParams();
                    int i31 = this.f3483f0;
                    if (i31 > 0) {
                        marginLayoutParams3.bottomMargin = i31;
                        this.f3504v.setLayoutParams(marginLayoutParams3);
                    }
                }
                COUIDialogTitle cOUIDialogTitle2 = this.B;
                if (cOUIDialogTitle2 != null) {
                    i15 = 0;
                    cOUIDialogTitle2.setPaddingRelative(0, cOUIDialogTitle2.getPaddingTop(), 0, this.B.getPaddingBottom());
                } else {
                    i15 = 0;
                }
                this.E.setPadding(i15, i15, i15, i15);
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView2 = this.f3508z;
                if (cOUIMaxHeightNestedScrollView2 != null) {
                    cOUIMaxHeightNestedScrollView2.setVisibility(i15);
                }
                COUIMaxHeightScrollView cOUIMaxHeightScrollView3 = this.A;
                if (cOUIMaxHeightScrollView3 != null) {
                    if (this.V > 0) {
                        int maxHeight = cOUIMaxHeightScrollView3.getMaxHeight();
                        int i32 = this.V;
                        if (maxHeight != i32) {
                            this.A.setMaxHeight(i32);
                        }
                    }
                    if (this.W >= 0) {
                        int minHeight = this.A.getMinHeight();
                        int i33 = this.W;
                        if (minHeight != i33) {
                            this.A.setMinHeight(i33);
                        }
                    }
                    this.A.setVisibility(0);
                }
                if (this.f3508z != null && (cOUIAlertDialogMessageView2 = this.D) != null) {
                    ViewParent parent = cOUIAlertDialogMessageView2.getParent();
                    LinearLayout linearLayout = this.E;
                    if (parent == linearLayout) {
                        linearLayout.removeView(this.D);
                        View view4 = this.F;
                        if (view4 != null) {
                            this.E.removeView(view4);
                        }
                        View view5 = this.G;
                        if (view5 != null) {
                            this.E.removeView(view5);
                        }
                        this.f3508z.addView(this.D);
                    }
                }
                FrameLayout frameLayout6 = this.x;
                if (frameLayout6 != null) {
                    ViewParent parent2 = frameLayout6.getParent();
                    LinearLayout linearLayout2 = this.E;
                    if (parent2 == linearLayout2) {
                        linearLayout2.removeView(this.x);
                        View view6 = this.G;
                        if (view6 != null) {
                            this.E.removeView(view6);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.L, this.M);
                        layoutParams.setMarginStart(this.K);
                        this.x.setLayoutParams(layoutParams);
                        this.f3505w.addView(this.x);
                    }
                }
                ViewGroup viewGroup5 = this.f3507y;
                if (viewGroup5 != null) {
                    ViewParent parent3 = viewGroup5.getParent();
                    LinearLayout linearLayout3 = this.E;
                    if (parent3 == linearLayout3) {
                        linearLayout3.removeView(this.f3507y);
                        View view7 = this.H;
                        if (view7 != null) {
                            this.E.removeView(view7);
                        }
                        if (this.f3507y.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.f3507y.getLayoutParams();
                            marginLayoutParams4.setMarginStart(this.N);
                            this.f3507y.setLayoutParams(marginLayoutParams4);
                        }
                        this.f3502u.addView(this.f3507y);
                    }
                }
                if (this.S && (cOUIButtonBarLayout4 = this.C) != null && (cOUIButtonBarLayout4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    this.C.setTopMarginFlag(true);
                }
                COUIButtonBarLayout cOUIButtonBarLayout8 = this.C;
                if (cOUIButtonBarLayout8 != null) {
                    ViewParent parent4 = cOUIButtonBarLayout8.getParent();
                    LinearLayout linearLayout4 = this.E;
                    if (parent4 != linearLayout4 || this.f3487h0 == null) {
                        z11 = false;
                    } else {
                        linearLayout4.removeView(this.C);
                        ViewGroup.LayoutParams layoutParams2 = this.f3485g0;
                        if (layoutParams2 != null) {
                            this.f3487h0.addView(this.C, layoutParams2);
                        } else {
                            this.f3487h0.addView(this.C);
                        }
                        z11 = false;
                        this.f3487h0.setVisibility(0);
                        this.f3487h0 = null;
                        this.f3485g0 = null;
                    }
                } else {
                    z11 = false;
                }
                this.T = z11;
                this.y0 = true;
            }
            if (!z21 || this.T) {
                z10 = true;
                i12 = 1073741824;
            } else {
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView3 = this.f3508z;
                int paddingTop2 = cOUIMaxHeightNestedScrollView3 != null ? cOUIMaxHeightNestedScrollView3.getPaddingTop() : 0;
                int i34 = this.f3479c0;
                if (i34 < 0) {
                    i34 = 0;
                }
                int i35 = i34 + paddingTop2;
                if (this.E == null) {
                    this.E = new LinearLayout(getContext());
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.gravity = 48;
                    this.E.setLayoutParams(layoutParams3);
                    this.E.setOrientation(1);
                    this.A.removeAllViews();
                    this.A.addView(this.E);
                    this.E.addView(this.B);
                    if (z17) {
                        this.F = new View(getContext());
                        this.F.setLayoutParams(new LinearLayout.LayoutParams(-1, i35));
                    }
                    if (z18) {
                        this.G = new View(getContext());
                        if (z17) {
                            i14 = i22;
                        } else {
                            i14 = this.f3479c0;
                            if (i14 < 0) {
                                i14 = 0;
                            }
                        }
                        this.G.setLayoutParams(new LinearLayout.LayoutParams(-1, i14));
                    }
                    if (z19) {
                        this.H = new View(getContext());
                        if (z17) {
                            i13 = i22;
                        } else {
                            i13 = this.f3479c0;
                            if (i13 < 0) {
                                i13 = 0;
                            }
                        }
                        this.H.setLayoutParams(new LinearLayout.LayoutParams(-1, i13));
                    }
                }
                View view8 = this.f3476a0;
                if (view8 != null && (view8.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.f3476a0.getLayoutParams();
                    marginLayoutParams5.topMargin = 0;
                    marginLayoutParams5.bottomMargin = 0;
                    marginLayoutParams5.setMarginStart(0);
                    marginLayoutParams5.setMarginEnd(0);
                    this.f3476a0.setLayoutParams(marginLayoutParams5);
                }
                View view9 = this.f3504v;
                if (view9 != null && (view9.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.f3504v.getLayoutParams();
                    this.f3483f0 = marginLayoutParams6.bottomMargin;
                    marginLayoutParams6.bottomMargin = 0;
                    this.f3504v.setLayoutParams(marginLayoutParams6);
                }
                COUIDialogTitle cOUIDialogTitle3 = this.B;
                if (cOUIDialogTitle3 != null) {
                    int i36 = this.d0;
                    if (i36 < 0) {
                        i36 = 0;
                    }
                    int i37 = this.f3481e0;
                    if (i37 < 0) {
                        i37 = 0;
                    }
                    cOUIDialogTitle3.setPaddingRelative(i36, cOUIDialogTitle3.getPaddingTop(), i37, this.B.getPaddingBottom());
                }
                if (!z20 || (cOUIButtonBarLayout2 = this.C) == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = cOUIButtonBarLayout2.getMeasuredHeight();
                    if (cOUIButtonBarLayout2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) cOUIButtonBarLayout2.getLayoutParams();
                        measuredHeight = marginLayoutParams7.topMargin + marginLayoutParams7.bottomMargin + measuredHeight;
                    }
                }
                COUIDialogTitle cOUIDialogTitle4 = this.B;
                boolean z22 = (i20 - (cOUIDialogTitle4 != null ? cOUIDialogTitle4.getMeasuredHeight() : 0)) - measuredHeight < this.f3486h * 2;
                int i38 = this.R;
                this.E.setPadding(0, this.f3478b0, 0, (z19 || z18) ? 0 : i38);
                COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView4 = this.f3508z;
                if (cOUIMaxHeightNestedScrollView4 != null) {
                    cOUIMaxHeightNestedScrollView4.setVisibility(8);
                }
                if (z17 && this.f3508z != null && this.D.getParent() != this.E) {
                    if (this.F.getLayoutParams() != null && this.F.getLayoutParams().height != i35) {
                        this.F.getLayoutParams().height = i35;
                    }
                    this.f3508z.removeView(this.D);
                    this.E.addView(this.F);
                    this.E.addView(this.D);
                }
                if (z18 && this.x.getParent() != this.E) {
                    ViewGroup.LayoutParams layoutParams4 = this.x.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        this.K = ((ViewGroup.MarginLayoutParams) layoutParams4).getMarginStart();
                    } else {
                        this.K = 0;
                    }
                    this.L = layoutParams4.width;
                    this.M = layoutParams4.height;
                    this.f3505w.removeView(this.x);
                    int i39 = this.L;
                    if (i39 == -1) {
                        i39 = -1;
                    }
                    int i40 = this.M;
                    if (i40 == -1) {
                        i40 = -2;
                    }
                    v1 v1Var = new v1(i39, i40);
                    v1Var.setMarginStart(Math.max(0, this.K - (this.I - this.J)));
                    if (this.G.getParent() != null) {
                        this.E.removeView(this.G);
                    }
                    this.E.addView(this.G);
                    this.E.addView(this.x, v1Var);
                }
                if (z19 && this.f3507y.getParent() != this.E) {
                    if (this.f3507y.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        this.N = ((ViewGroup.MarginLayoutParams) this.f3507y.getLayoutParams()).getMarginStart();
                    }
                    this.f3502u.removeView(this.f3507y);
                    v1 v1Var2 = new v1(-1, -2);
                    v1Var2.setMarginStart(0);
                    if (this.f3507y.getMeasuredHeight() > 0) {
                        ((LinearLayout.LayoutParams) v1Var2).height = this.f3507y.getMeasuredHeight();
                    }
                    if (this.H.getParent() != null) {
                        this.E.removeView(this.H);
                    }
                    this.E.addView(this.H);
                    this.E.addView(this.f3507y, v1Var2);
                }
                if (z22 && (cOUIButtonBarLayout = this.C) != null && cOUIButtonBarLayout.getParent() != this.E && (this.C.getParent() instanceof COUIMaxHeightNestedScrollView)) {
                    this.f3487h0 = (COUIMaxHeightNestedScrollView) this.C.getParent();
                    this.f3485g0 = this.C.getLayoutParams();
                    this.f3487h0.removeView(this.C);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams5.topMargin = i38;
                    this.E.addView(this.C, layoutParams5);
                    this.f3487h0.setVisibility(8);
                    this.E.setPadding(0, this.f3478b0, 0, 0);
                }
                COUIButtonBarLayout cOUIButtonBarLayout9 = this.C;
                if (cOUIButtonBarLayout9 != null && (cOUIButtonBarLayout9.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) this.C.getLayoutParams();
                    if ((z19 || z18 || marginLayoutParams8.topMargin == this.P) && marginLayoutParams8.topMargin != 0) {
                        marginLayoutParams8.topMargin = 0;
                        this.C.setLayoutParams(marginLayoutParams8);
                        this.S = true;
                        this.C.setTopMarginFlag(false);
                    }
                }
                i12 = 1073741824;
                b(z17, z19, z18, iMin, z22);
                z10 = true;
                this.T = true;
            }
        }
        if (this.T) {
            COUIButtonBarLayout cOUIButtonBarLayout10 = this.C;
            b(z17, z19, z18, iMin, (cOUIButtonBarLayout10 == null || cOUIButtonBarLayout10.getParent() != this.E) ? false : z10);
            int iMin2 = this.f3486h + iMin;
            int i41 = this.c;
            if (i41 > 0) {
                iMin2 = Math.min(i41, iMin2);
            }
            if (iMin2 > 0) {
                int mode = View.MeasureSpec.getMode(iMakeMeasureSpec2);
                int size = View.MeasureSpec.getSize(iMakeMeasureSpec2);
                if (mode != i12) {
                    if (mode == 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, Integer.MIN_VALUE);
                    } else {
                        if (size <= 0) {
                            size = iMin2;
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(iMin2, size), Integer.MIN_VALUE);
                    }
                }
            }
        }
        COUIButtonBarLayout cOUIButtonBarLayout11 = this.C;
        if (cOUIButtonBarLayout11 == null || this.T) {
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        } else {
            COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView5 = cOUIButtonBarLayout11.getParent() instanceof COUIMaxHeightNestedScrollView ? (COUIMaxHeightNestedScrollView) this.C.getParent() : null;
            if (cOUIMaxHeightNestedScrollView5 == null || this.f3504v == null) {
                super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                if (this.y0) {
                    super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    this.y0 = false;
                }
                cOUIMaxHeightNestedScrollView5.setMaxHeight(iMin - this.f3504v.getMeasuredHeight());
            }
        }
        this.U = false;
    }

    public void setAiPaymentTextStyleEnabled(boolean z10) {
        if (this.f3506x0 == z10) {
            return;
        }
        this.f3506x0 = z10;
        c();
    }

    public void setBlurBackgroundWindow(boolean z10) {
        this.f3491j0 = z10;
        if (this.t0 == null) {
            this.t0 = findViewById(R$id.rootView);
        }
        View view = this.t0;
        if (view instanceof COUIAlertDialogRootLayout) {
            COUIAlertDialogRootLayout cOUIAlertDialogRootLayout = (COUIAlertDialogRootLayout) view;
            int i9 = this.f3489i0;
            boolean z11 = this.m0;
            if (cOUIAlertDialogRootLayout.c != i9 || cOUIAlertDialogRootLayout.d != z11) {
                cOUIAlertDialogRootLayout.c = i9;
                cOUIAlertDialogRootLayout.d = z11;
                cOUIAlertDialogRootLayout.a();
            }
            cOUIAlertDialogRootLayout.setBlurBackgroundWindow(z10);
        }
    }

    public void setCustomDialogPaddingBottom(int i9) {
        this.r0 = i9;
    }

    public void setHasLoading(boolean z10) {
        this.f3493l0 = z10;
    }

    public void setHasMessageMerge(boolean z10) {
        this.f3500s = z10;
    }

    @Deprecated
    public void setIsSupportRoundCornerWhenBlur(boolean z10) {
    }

    public void setIsTiny(boolean z10) {
        if (this.m0 == z10) {
            return;
        }
        this.m0 = z10;
        if (isAttachedToWindow()) {
            h(this.f3497p0);
        } else {
            g();
        }
    }

    public void setMaxHeight(int i9) {
        this.c = i9;
        this.d = 0;
    }

    public void setMaxWidth(int i9) {
        this.f3477b = i9;
    }

    public void setNeedSetPaddingLayoutId(int i9) {
        this.f3480e = i9;
    }

    public void setSupportDynamicMarginTop(boolean z10) {
        this.f3497p0 = z10;
    }

    public void setUseDialogOverlayFeature(boolean z10) {
        if (this.w0 == z10) {
            return;
        }
        this.w0 = z10;
        if (!z10) {
            e();
        } else if (getBackground() instanceof InsetDrawable) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            if (this.v0 == null) {
                this.v0 = insetDrawable.getDrawable();
            }
            Rect rect = this.f3475a;
            insetDrawable.getPadding(rect);
            setBackground(new InsetDrawable((Drawable) new ColorDrawable(0), rect.left, rect.top, rect.right, rect.bottom));
        }
        if (!isAttachedToWindow() || this.f3489i0 <= 0) {
            return;
        }
        setClipToOutline(!f());
        invalidateOutline();
    }

    public COUIAlertDialogMaxLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3475a = new Rect();
        this.f3480e = -1;
        this.f3500s = true;
        this.J = 5;
        this.O = -1;
        this.T = false;
        this.V = -1;
        this.W = -1;
        this.f3478b0 = -1;
        this.f3479c0 = -1;
        this.d0 = -1;
        this.f3481e0 = -1;
        this.f3483f0 = -1;
        this.f3491j0 = false;
        this.f3492k0 = false;
        this.f3493l0 = false;
        this.m0 = false;
        this.f3497p0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogMaxLinearLayout);
        this.f3477b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxWidth, 0);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxHeight, 0);
        this.f3482f = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_top_message);
        this.f3484g = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message);
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_vertical);
        this.f3488i = dimensionPixelSize;
        this.f3490j = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_top_freeform);
        this.f3496p = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_bottom_with_navigation_bar);
        this.f3486h = dimensionPixelSize;
        this.f3499r = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_horizontal);
        getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_content_panel_layout_min_height);
        this.f3501t = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_customview_min_height);
        Resources resources = getResources();
        int i9 = com.support.dialog.R$dimen.coui_alert_dialog_message_padding_left;
        this.I = resources.getDimensionPixelSize(i9);
        getResources().getDimensionPixelSize(i9);
        this.P = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.Q = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment);
        this.R = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_tallDialog);
        this.f3492k0 = e.D() && e.B();
        this.f3489i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_clip_radius_root, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
