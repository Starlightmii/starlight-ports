package com.coui.appcompat.searchview;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.CollapsibleActionView;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.support.appcompat.R$style;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$drawable;
import com.support.toolbar.R$id;
import com.support.toolbar.R$string;
import com.support.toolbar.R$styleable;
import i0.o0;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import u3.k;
import u3.l;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public class COUISearchBar extends ViewGroup implements CollapsibleActionView, l {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String[] f3796g0;
    public final int A;
    public final int B;
    public final String C;
    public final String D;
    public int E;
    public boolean F;
    public final y3.h G;
    public y3.h H;
    public final y3.h I;
    public final y3.h J;
    public final y3.h K;
    public final y3.h L;
    public boolean M;
    public boolean N;
    public boolean O;
    public float P;
    public final int Q;
    public int R;
    public int S;
    public final ColorDrawable T;
    public final g5.g U;
    public final g5.d V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3797a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3798a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f3799b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f3800b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0.h f3801c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final t8.a f3802c0;
    public final y3.i d;
    public final float d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y3.i f3803e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f3804e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SearchBarBackgroundView f3805f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3806f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SearchBarFunctionButton f3807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SearchBarIconButton f3808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SearchBarIconButton f3809i;
    public SearchBarIconButton j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MenuItem f3812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int[] f3815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3818s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3819t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3820u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3821v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3822w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3823x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3824y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3825z;

    @Deprecated
    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3826a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeFloat(this.f3826a);
        }
    }

    static {
        new x3.b(2);
        f3796g0 = new String[]{"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    }

    public COUISearchBar(Context context) {
        this(context, null);
    }

    public static void a(COUISearchBar cOUISearchBar, float f2) {
        SearchBarFunctionButton searchBarFunctionButton;
        SearchBarFunctionButton searchBarFunctionButton2;
        y3.h hVar = cOUISearchBar.H;
        if (hVar != null && hVar.f10770h) {
            hVar.c();
        }
        if (f2 >= 500.0f) {
            cOUISearchBar.setToolBarChildVisibility(8);
            SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.f3805f;
            searchBarBackgroundView.S = false;
            searchBarBackgroundView.I = false;
            searchBarBackgroundView.invalidate();
            cOUISearchBar.f3805f.setTranslationX(0.0f);
            View searchEditOrAnimationLayout = cOUISearchBar.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout != null) {
                searchEditOrAnimationLayout.setAlpha(1.0f);
            }
            if (cOUISearchBar.m() && (searchBarFunctionButton2 = cOUISearchBar.f3807g) != null) {
                searchBarFunctionButton2.setTranslationX(0.0f);
                cOUISearchBar.f3807g.setScaleX(1.0f);
                cOUISearchBar.f3807g.setScaleY(1.0f);
                cOUISearchBar.f3807g.setAlpha(1.0f);
            }
        } else if (f2 < 500.0f) {
            cOUISearchBar.setToolbarSearchIconAlpha(1.0f);
            SearchBarBackgroundView searchBarBackgroundView2 = cOUISearchBar.f3805f;
            searchBarBackgroundView2.S = false;
            searchBarBackgroundView2.I = false;
            searchBarBackgroundView2.invalidate();
            cOUISearchBar.f3805f.setTranslationX(0.0f);
            View searchEditOrAnimationLayout2 = cOUISearchBar.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout2 != null) {
                searchEditOrAnimationLayout2.setAlpha(0.0f);
            }
            if (cOUISearchBar.m() && (searchBarFunctionButton = cOUISearchBar.f3807g) != null) {
                searchBarFunctionButton.setTranslationX(0.0f);
                cOUISearchBar.f3807g.setScaleX(1.0f);
                cOUISearchBar.f3807g.setScaleY(1.0f);
                cOUISearchBar.f3807g.setAlpha(1.0f);
            }
            cOUISearchBar.setVisibility(8);
            cOUISearchBar.setAlpha(0.0f);
            cOUISearchBar.setToolBarAlpha(1.0f);
            cOUISearchBar.setToolBarScale(1.0f);
            cOUISearchBar.setToolBarChildVisibility(0);
        }
        cOUISearchBar.f3805f.setTouchAnimationEnable(true);
        SearchBarFunctionButton searchBarFunctionButton3 = cOUISearchBar.f3807g;
        if (searchBarFunctionButton3 != null) {
            searchBarFunctionButton3.setTouchAnimationEnable(true);
        }
    }

    public static /* synthetic */ void b(COUISearchBar cOUISearchBar, float f2) {
        float f10 = 1.0f - (f2 / 1000.0f);
        cOUISearchBar.setToolBarAlpha(f10);
        cOUISearchBar.setToolBarScale(f10);
        cOUISearchBar.setToolbarSearchIconAlpha(0.0f);
    }

    public static void c(COUISearchBar cOUISearchBar, float f2) {
        SearchBarFunctionButton searchBarFunctionButton;
        float f10 = f2 / 1000.0f;
        SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.f3805f;
        float fMax = Math.max(0.0f, (0.0f * f10) + 0.0f);
        searchBarBackgroundView.S = true;
        boolean zE = searchBarBackgroundView.e();
        RectF rectF = searchBarBackgroundView.f3868c;
        if (zE) {
            rectF.left = 0.0f - fMax;
            rectF.right = 0.0f;
        } else {
            rectF.left = 0.0f;
            rectF.right = fMax;
        }
        searchBarBackgroundView.invalidate();
        cOUISearchBar.setToolbarSearchIconAlpha(0.0f);
        float f11 = 0;
        cOUISearchBar.f3805f.setTranslationX((f11 * f10) + f11);
        float f12 = 1.0f - f10;
        float fAbs = 1.0f - (Math.abs(f12 - 0.5f) * 2.0f);
        u(cOUISearchBar.f3805f.getSearchIconView(), fAbs);
        u(cOUISearchBar.f3805f.getSearchEditOrAnimationLayout(), fAbs);
        u(cOUISearchBar.f3805f.getInnerPrimaryButton(), fAbs);
        u(cOUISearchBar.f3805f.getInnerSecondaryButton(), fAbs);
        if (cOUISearchBar.W) {
            cOUISearchBar.v(f10);
        }
        View searchEditOrAnimationLayout = cOUISearchBar.getSearchEditOrAnimationLayout();
        if (searchEditOrAnimationLayout != null) {
            searchEditOrAnimationLayout.setAlpha(f10);
        }
        if (!cOUISearchBar.m() || (searchBarFunctionButton = cOUISearchBar.f3807g) == null) {
            return;
        }
        int i7 = cOUISearchBar.Q;
        searchBarFunctionButton.setTranslationX(((0 - i7) * f10) + i7);
        float f13 = cOUISearchBar.f3800b0;
        float fC = okio.a.c(1.0f, f13, f10, f13);
        cOUISearchBar.f3807g.setScaleX(fC);
        cOUISearchBar.f3807g.setScaleY(fC);
        cOUISearchBar.f3807g.setAlpha(f10);
        u(cOUISearchBar.f3807g, f12);
    }

    public static /* synthetic */ void d(COUISearchBar cOUISearchBar, float f2) {
        if (f2 >= 500.0f) {
            cOUISearchBar.setVisibility(0);
            s(cOUISearchBar, 1.0f);
            cOUISearchBar.setToolBarAlpha(0.0f);
            cOUISearchBar.setToolBarScale(0.0f);
            cOUISearchBar.setToolBarChildVisibility(8);
            cOUISearchBar.j();
        } else if (f2 < 500.0f) {
            cOUISearchBar.setVisibility(8);
            s(cOUISearchBar, 0.0f);
            cOUISearchBar.setToolBarAlpha(1.0f);
            cOUISearchBar.setToolBarScale(1.0f);
            cOUISearchBar.setToolBarChildVisibility(0);
            cOUISearchBar.k();
        }
        cOUISearchBar.f3805f.setTouchAnimationEnable(true);
        SearchBarFunctionButton searchBarFunctionButton = cOUISearchBar.f3807g;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setTouchAnimationEnable(true);
        }
    }

    public static int g(int i7, int i10, int i11) {
        return ((i10 - i11) / 2) + i7;
    }

    private int getInternalPaddingEnd() {
        return this.f3813n ? this.f3815p[this.f3810k] : getPaddingEnd();
    }

    private int getInternalPaddingStart() {
        return this.f3813n ? this.f3815p[this.f3810k] : getPaddingStart();
    }

    private int getOuterButtonCount() {
        boolean zT = t(this.f3809i);
        boolean zT2 = t(this.j);
        return (zT2 ? 1 : 0) + (zT ? 1 : 0);
    }

    private View getSearchEditOrAnimationLayout() {
        return this.f3805f.getHintLayoutMayBeNull() != null ? this.f3805f.getHintLayoutMayBeNull() : this.f3805f.getSearchEditText();
    }

    public static void i(ImageView imageView, Drawable drawable, int i7) {
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            imageView.setClickable(true);
            if (drawable != null) {
                int intrinsicWidth = (i7 - drawable.getIntrinsicWidth()) / 2;
                imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
            }
        }
    }

    public static int q(View view, int i7, int i10) {
        view.measure(i7, i10);
        return view.getMeasuredWidth();
    }

    public static void r(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setRenderEffect(null);
    }

    public static void s(View view, float f2) {
        ViewGroup viewGroup;
        int childCount;
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            view.setAlpha(f2);
            return;
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt != null && childAt.getVisibility() == 0) {
                childAt.setAlpha(f2);
            }
        }
    }

    private void setBlurEffectEnable(boolean z10) {
        SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setBlurEffectEnable(z10);
        }
        this.f3805f.setBlurEffectEnable(z10);
        SearchBarIconButton searchBarIconButton = this.f3808h;
        if (searchBarIconButton != null) {
            searchBarIconButton.setBlurEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f3809i;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setBlurEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.j;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setBlurEffectEnable(z10);
        }
    }

    private void setMenuItem(MenuItem menuItem) {
        this.f3812m = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.f3812m.setActionView((View) null);
    }

    private void setOuterButtonVisibility(int i7) {
        if (i7 == 0 || i7 == 4 || i7 == 8) {
            SearchBarIconButton searchBarIconButton = this.f3809i;
            if (searchBarIconButton != null) {
                searchBarIconButton.setVisibility(i7);
            }
            SearchBarIconButton searchBarIconButton2 = this.j;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.setVisibility(i7);
            }
        }
    }

    private void setStrokeEffectEnable(boolean z10) {
        SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setStrokeEffectEnable(z10);
        }
        this.f3805f.setStrokeEffectEnable(z10);
        SearchBarIconButton searchBarIconButton = this.f3808h;
        if (searchBarIconButton != null) {
            searchBarIconButton.setStrokeEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f3809i;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setStrokeEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.j;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setStrokeEffectEnable(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarAlpha(float f2) {
    }

    private void setToolBarChildVisibility(int i7) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarScale(float f2) {
    }

    private void setToolbarSearchIconAlpha(float f2) {
    }

    public static boolean t(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof ImageView) {
            return (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true;
        }
        return view.getVisibility() != 8;
    }

    public static void u(View view, float f2) {
        if (view != null && t2.d.k(view.getContext())) {
            float f10 = f2 * 30.0f;
            view.setRenderEffect(RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.CLAMP));
        }
    }

    public static BitmapDrawable y(Drawable drawable, int i7, int i10) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return new BitmapDrawable(Bitmap.createScaledBitmap(bitmapCreateBitmap, i7, i10, true));
    }

    public TextView getFunctionalButton() {
        return this.f3807g;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        return this.f3805f.getHintAnimationLayout();
    }

    public View getInnerPrimaryButton() {
        return this.f3805f.getInnerPrimaryButton();
    }

    public View getInnerSecondaryButton() {
        return this.f3805f.getInnerSecondaryButton();
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.f3825z;
    }

    public View getNavigationView() {
        return this.f3808h;
    }

    public View getOuterPrimaryButton() {
        return this.f3809i;
    }

    public View getOuterSecondaryButton() {
        return this.j;
    }

    public View getQuickDeleteButton() {
        return this.f3805f.getQuickDeleteButton();
    }

    public EditText getSearchEditText() {
        return this.f3805f.getSearchEditText();
    }

    public int getSearchState() {
        return this.f3799b.get();
    }

    @Deprecated
    public float getSearchViewAnimateHeightPercent() {
        return 1.0f;
    }

    public final void h() {
        if (this.M && this.N && this.O) {
            SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
            if (searchBarFunctionButton != null) {
                searchBarFunctionButton.setTouchAnimationEnable(true);
            }
            float f2 = this.P;
            if (f2 >= 500.0f) {
                j();
            } else if (f2 < 500.0f) {
                k();
                SearchBarFunctionButton searchBarFunctionButton2 = this.f3807g;
                if (searchBarFunctionButton2 != null) {
                    searchBarFunctionButton2.setScaleX(0.0f);
                    this.f3807g.setScaleY(0.0f);
                }
            }
            SearchBarBackgroundView searchBarBackgroundView = this.f3805f;
            searchBarBackgroundView.S = false;
            searchBarBackgroundView.O = -1;
            searchBarBackgroundView.P = -1;
            searchBarBackgroundView.Q = -1;
            View searchEditOrAnimationLayout = searchBarBackgroundView.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout != null) {
                searchEditOrAnimationLayout.setClipBounds(null);
            }
            searchBarBackgroundView.requestLayout();
            if (SearchBarBackgroundView.h(searchBarBackgroundView.f3884u)) {
                searchBarBackgroundView.f3884u.setTranslationX(0.0f);
            }
            if (SearchBarBackgroundView.h(searchBarBackgroundView.f3885v)) {
                searchBarBackgroundView.f3885v.setTranslationX(0.0f);
            }
        }
    }

    public final void j() {
        int i7 = this.E;
        if (i7 != 0) {
            if (i7 == 1) {
                this.f3805f.setDividerAlpha(1.0f);
                if (m()) {
                    r(this.f3807g);
                    return;
                }
                return;
            }
            return;
        }
        if (t(this.f3809i)) {
            r(this.f3809i);
        }
        if (t(this.j)) {
            r(this.j);
        }
        if (m()) {
            r(this.f3807g);
        }
        setOuterButtonVisibility(8);
    }

    public final void k() {
        int i7 = this.E;
        if (i7 == 0) {
            if (t(this.f3809i)) {
                r(this.f3809i);
            }
            if (t(this.j)) {
                r(this.j);
            }
        } else if (i7 == 1) {
            this.f3805f.setDividerAlpha(0.0f);
        }
        if (m()) {
            r(this.f3807g);
            this.f3807g.setVisibility(8);
        }
        requestLayout();
    }

    public final ImageView l(Drawable drawable, int i7) {
        ImageView imageView = new ImageView(getContext());
        t2.d.t(imageView, i7);
        this.f3805f.addView(imageView);
        return imageView;
    }

    public final boolean m() {
        SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
        if (searchBarFunctionButton == null) {
            return false;
        }
        return (searchBarFunctionButton.getVisibility() == 8 && this.F) ? false : true;
    }

    public final void n() {
        if (this.F) {
            w4.a.c("COUISearchBar", "mHideFunctionalButton is true");
            return;
        }
        SearchBarFunctionButton searchBarFunctionButton = new SearchBarFunctionButton(getContext());
        this.f3807g = searchBarFunctionButton;
        searchBarFunctionButton.setMaxLines(1);
        this.f3807g.setEllipsize(TextUtils.TruncateAt.END);
        this.f3807g.setTextAppearance(getContext(), R$style.couiTextAppearanceButton);
        this.f3807g.setText(R$string.coui_search_view_cancel);
        SearchBarFunctionButton searchBarFunctionButton2 = this.f3807g;
        Resources resources = getResources();
        int i7 = R$color.coui_searchview_cancel_button_color;
        Resources.Theme theme = getContext().getTheme();
        ThreadLocal threadLocal = n.f10869a;
        searchBarFunctionButton2.setTextColor(z.i.a(resources, i7, theme));
        this.f3807g.setClickable(true);
        this.f3807g.setFocusable(true);
        this.f3807g.setAlpha(0.0f);
        this.f3807g.setVisibility(8);
        this.f3807g.setTextSize(0, q5.a.c(this.f3807g.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
        addView(this.f3807g);
        this.f3805f.f3882s = this.f3807g;
    }

    public final boolean o() {
        WeakHashMap weakHashMap = o0.f6329a;
        return getLayoutDirection() == 1;
    }

    @Override // android.view.CollapsibleActionView
    public final void onActionViewCollapsed() {
    }

    @Override // android.view.CollapsibleActionView
    public final void onActionViewExpanded() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u3.f.a(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f3806f0 != configuration.orientation) {
            this.G.m();
            this.J.m();
            this.K.m();
            this.L.m();
            this.I.m();
        }
        this.f3806f0 = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u3.f.f(this);
    }

    @Override // u3.l
    public final CharSequence onDump() {
        return toString();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f3805f.getSearchEditText().getImportantForAccessibility() == 1) {
            return;
        }
        String string = "";
        if (!TextUtils.isEmpty(this.C)) {
            string = "" + this.C;
        }
        if (this.f3805f.getHintLayoutMayBeNull() != null && this.f3805f.getHintLayoutMayBeNull().getCurrentHintTextView() != null) {
            StringBuilder sbB = n.f.b(string, ",");
            sbB.append(this.D);
            sbB.append((Object) this.f3805f.getHintLayoutMayBeNull().getCurrentHintTextView().getText());
            string = sbB.toString();
        }
        accessibilityNodeInfo.setContentDescription(string);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int right;
        int iWidth;
        int measuredWidth;
        int internalPaddingStart;
        if (this.J.f10770h || this.K.f10770h || this.L.f10770h || this.G.f10770h || this.H.f10770h || this.I.f10770h) {
            return;
        }
        if (this.E == 1 && t(this.f3808h)) {
            int iG = g(0, getMeasuredHeight(), this.f3808h.getMeasuredHeight());
            if (o()) {
                int measuredWidth2 = getMeasuredWidth() - getInternalPaddingEnd();
                SearchBarIconButton searchBarIconButton = this.f3808h;
                searchBarIconButton.layout(measuredWidth2 - searchBarIconButton.getMeasuredWidth(), iG, measuredWidth2, this.f3808h.getMeasuredHeight() + iG);
            } else {
                int internalPaddingStart2 = getInternalPaddingStart();
                SearchBarIconButton searchBarIconButton2 = this.f3808h;
                searchBarIconButton2.layout(internalPaddingStart2, iG, searchBarIconButton2.getMeasuredWidth() + internalPaddingStart2, this.f3808h.getMeasuredHeight() + iG);
            }
        }
        int measuredHeight = getMeasuredHeight();
        Rect rect = this.f3797a;
        int iG2 = g(0, measuredHeight, rect.height());
        int iHeight = rect.height() + iG2;
        if (o()) {
            if (t(this.f3808h)) {
                measuredWidth = this.f3808h.getLeft();
                internalPaddingStart = this.f3814o;
            } else {
                measuredWidth = getMeasuredWidth();
                internalPaddingStart = getInternalPaddingStart();
            }
            iWidth = measuredWidth - internalPaddingStart;
            right = iWidth - rect.width();
        } else {
            right = t(this.f3808h) ? this.f3808h.getRight() + this.f3814o : getInternalPaddingStart();
            iWidth = rect.width() + right;
        }
        rect.set(right, iG2, iWidth, iHeight);
        this.f3805f.layout(right, iG2, iWidth, iHeight);
        int i13 = this.E;
        if (i13 == 0) {
            int internalPaddingStart3 = o() ? getInternalPaddingStart() : getMeasuredWidth() - getInternalPaddingEnd();
            if (t(this.f3807g)) {
                int iG3 = g(rect.top, rect.height(), this.f3807g.getMeasuredHeight());
                if (o()) {
                    SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
                    searchBarFunctionButton.layout(internalPaddingStart3, iG3, searchBarFunctionButton.getMeasuredWidth() + internalPaddingStart3, this.f3807g.getMeasuredHeight() + iG3);
                } else {
                    SearchBarFunctionButton searchBarFunctionButton2 = this.f3807g;
                    searchBarFunctionButton2.layout(internalPaddingStart3 - searchBarFunctionButton2.getMeasuredWidth(), iG3, internalPaddingStart3, this.f3807g.getMeasuredHeight() + iG3);
                }
            }
            if (getOuterButtonCount() == 1) {
                p();
            }
        } else if (i13 == 1) {
            p();
        }
        float f2 = 0;
        this.f3805f.f3873i.set(f2, f2, rect.right - rect.left, rect.bottom - rect.top);
        t2.d.k(getContext());
        t2.d.k(getContext());
        t2.d.k(getContext());
        t2.d.k(getContext());
        boolean z11 = this.W;
        AtomicInteger atomicInteger = this.f3799b;
        if (!z11) {
            v(1.0f);
        } else if (z11 && atomicInteger.get() == 0) {
            v(0.0f);
        }
        if (this.f3798a0 && atomicInteger.get() == 0) {
            w(0.0f);
        }
    }

    @Override // u3.l
    public final void onMaterialStateChange(int i7, boolean z10) {
        if (i7 == 1) {
            setStrokeEffectEnable(z10);
        } else if (i7 == 2) {
            setBlurEffectEnable(z10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int measuredWidth;
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i10));
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.f3810k = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), v5.f.h(getContext()))) {
            this.f3810k = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), v5.f.h(getContext()))) {
            this.f3810k = 2;
        }
        int measuredWidth2 = (getMeasuredWidth() - getInternalPaddingStart()) - getInternalPaddingEnd();
        if (t(this.f3808h) && this.E == 1) {
            measuredWidth2 = (measuredWidth2 - q(this.f3808h, View.MeasureSpec.makeMeasureSpec(this.f3819t, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3819t, 1073741824))) - this.f3814o;
        }
        int outerButtonCount = getOuterButtonCount();
        if (this.E == 1 || outerButtonCount == 1) {
            if (t(this.f3809i)) {
                measuredWidth2 = (measuredWidth2 - q(this.f3809i, View.MeasureSpec.makeMeasureSpec(this.f3818s, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3818s, 1073741824))) - this.f3820u;
            }
            if (t(this.j)) {
                measuredWidth2 = (measuredWidth2 - q(this.j, View.MeasureSpec.makeMeasureSpec(this.f3818s, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3818s, 1073741824))) - this.f3820u;
            }
        }
        if (t(this.f3807g)) {
            q(this.f3807g, View.MeasureSpec.makeMeasureSpec(this.f3821v, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        }
        int i11 = this.E;
        Rect rect = this.f3797a;
        if (i11 != 0) {
            if (i11 == 1) {
                int iMax = (int) Float.max(this.f3823x, this.f3816q);
                if (rect != null) {
                    rect.set(0, 0, measuredWidth2, iMax);
                }
                q(this.f3805f, View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3816q, 1073741824));
                return;
            }
            return;
        }
        int internalPaddingEnd = !m() ? getInternalPaddingEnd() : this.f3807g.getMeasuredWidth() + this.f3822w + getInternalPaddingEnd();
        if (this.f3799b.get() != 1) {
            measuredWidth = measuredWidth2;
        } else {
            measuredWidth = (getMeasuredWidth() - getInternalPaddingStart()) - internalPaddingEnd;
            this.R = measuredWidth;
        }
        this.S = measuredWidth2;
        int iMax2 = (int) Float.max(this.f3823x, this.f3816q);
        if (rect != null) {
            rect.set(0, 0, measuredWidth, iMax2);
        }
        q(this.f3805f, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3816q, 1073741824));
    }

    public final void p() {
        if (!o()) {
            int right = this.f3805f.getRight() + this.f3820u;
            if (t(this.f3809i)) {
                int iG = g(0, getMeasuredHeight(), this.f3809i.getMeasuredHeight());
                SearchBarIconButton searchBarIconButton = this.f3809i;
                searchBarIconButton.layout(right, iG, searchBarIconButton.getMeasuredWidth() + right, this.f3809i.getMeasuredHeight() + iG);
                right += this.f3809i.getMeasuredWidth() + this.f3820u;
            }
            if (t(this.j)) {
                int iG2 = g(0, getMeasuredHeight(), this.j.getMeasuredHeight());
                SearchBarIconButton searchBarIconButton2 = this.j;
                searchBarIconButton2.layout(right, iG2, searchBarIconButton2.getMeasuredWidth() + right, this.j.getMeasuredHeight() + iG2);
                return;
            }
            return;
        }
        int left = this.f3805f.getLeft() - this.f3820u;
        if (t(this.f3809i)) {
            int iG3 = g(0, getMeasuredHeight(), this.f3809i.getMeasuredHeight());
            SearchBarIconButton searchBarIconButton3 = this.f3809i;
            searchBarIconButton3.layout(left - searchBarIconButton3.getMeasuredWidth(), iG3, left, this.f3809i.getMeasuredHeight() + iG3);
            left -= this.f3809i.getMeasuredWidth();
        }
        if (t(this.j)) {
            int i7 = left - this.f3820u;
            int iG4 = g(0, getMeasuredHeight(), this.j.getMeasuredHeight());
            SearchBarIconButton searchBarIconButton4 = this.j;
            searchBarIconButton4.layout(i7 - searchBarIconButton4.getMeasuredWidth(), iG4, i7, this.j.getMeasuredHeight() + iG4);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setEnabled(z10);
        }
        this.f3805f.setEnabled(z10);
        SearchBarIconButton searchBarIconButton = this.f3808h;
        if (searchBarIconButton != null) {
            searchBarIconButton.setEnabled(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f3809i;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setEnabled(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.j;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setEnabled(z10);
        }
    }

    @Deprecated
    public void setExtraActivateMarginTop(int i7) {
    }

    public void setFunctionalButtonText(String str) {
        if (m()) {
            this.f3807g.setText(str);
        }
    }

    public void setHideFunctionalButton(boolean z10) {
        if (this.F != z10) {
            this.F = z10;
            if (z10) {
                this.f3807g.setVisibility(8);
            } else {
                if (this.f3807g == null) {
                    n();
                }
                this.f3807g.setVisibility(0);
            }
            requestLayout();
        }
    }

    public void setInnerPrimaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i7 = this.A;
        if (intrinsicWidth > i7) {
            drawable = y(drawable, (int) (i7 * getResources().getDisplayMetrics().density), (int) (this.B * getResources().getDisplayMetrics().density));
        }
        if (this.f3805f.getInnerPrimaryButton() == null) {
            this.f3805f.setInnerPrimaryButton(l(drawable, this.f3817r / 2));
        }
        if (this.f3805f.getInnerPrimaryButton() != null) {
            i(this.f3805f.getInnerPrimaryButton(), drawable, this.f3817r);
        }
    }

    public void setInnerSecondaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i7 = this.A;
        if (intrinsicWidth > i7) {
            drawable = y(drawable, (int) (i7 * getResources().getDisplayMetrics().density), (int) (this.B * getResources().getDisplayMetrics().density));
        }
        if (this.f3805f.getInnerSecondaryButton() == null) {
            this.f3805f.setInnerSecondaryButton(l(drawable, this.f3817r / 2));
        }
        if (this.f3805f.getInnerSecondaryButton() != null) {
            i(this.f3805f.getInnerSecondaryButton(), drawable, this.f3817r);
        }
    }

    public void setInputMethodAnimationEnabled(boolean z10) {
        this.f3825z = z10;
    }

    public void setNavigationViewDrawable(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i7 = this.A;
        if (intrinsicWidth > i7) {
            drawable = y(drawable, (int) (i7 * getResources().getDisplayMetrics().density), (int) (this.B * getResources().getDisplayMetrics().density));
        }
        if (this.f3808h == null) {
            SearchBarIconButton searchBarIconButton = new SearchBarIconButton(getContext());
            this.f3808h = searchBarIconButton;
            addView(searchBarIconButton);
        }
        SearchBarIconButton searchBarIconButton2 = this.f3808h;
        if (searchBarIconButton2 != null) {
            i(searchBarIconButton2, drawable, this.f3818s);
        }
    }

    public void setNoMaterialInContent(boolean z10) {
        this.f3798a0 = z10;
        this.f3805f.setNoMaterialInContent(z10);
        setOuterButtonInContent(z10);
    }

    public void setNoShadowInNormalState(boolean z10) {
        this.W = z10;
    }

    public void setOnAnimationListener(f5.f fVar) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3805f.setOnClickListener(onClickListener);
    }

    public void setOnSearchBarBackgroundBoundsChangedListener(f5.g gVar) {
    }

    public void setOuterButtonInContent(boolean z10) {
        SearchBarIconButton searchBarIconButton = this.f3809i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setNoMaterialInContent(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setNoMaterialInContent(z10);
        }
    }

    public void setOuterPrimaryButton(Drawable drawable) {
        if (drawable != null) {
            if (this.f3809i == null) {
                SearchBarIconButton searchBarIconButton = new SearchBarIconButton(getContext());
                this.f3809i = searchBarIconButton;
                addView(searchBarIconButton);
            }
            SearchBarIconButton searchBarIconButton2 = this.f3809i;
            if (searchBarIconButton2 != null) {
                i(searchBarIconButton2, drawable, this.f3818s);
            }
        } else {
            View view = this.f3809i;
            if (view != null) {
                removeView(view);
                this.f3809i = null;
            }
        }
        setOuterButtonInContent(this.f3798a0);
    }

    public void setOuterSecondaryButton(Drawable drawable) {
        if (drawable != null) {
            if (this.j == null) {
                SearchBarIconButton searchBarIconButton = new SearchBarIconButton(getContext());
                this.j = searchBarIconButton;
                addView(searchBarIconButton);
            }
            SearchBarIconButton searchBarIconButton2 = this.j;
            if (searchBarIconButton2 != null) {
                i(searchBarIconButton2, drawable, this.f3818s);
            }
        } else {
            View view = this.j;
            if (view != null) {
                removeView(view);
                this.j = null;
            }
        }
        setOuterButtonInContent(this.f3798a0);
    }

    public void setSearchAnimateType(int i7) {
        if (this.f3799b.get() == 1) {
            w4.a.a("COUISearchBar", "setSearchAnimateType to " + f3796g0[i7] + " is not allowed in STATE_EDIT");
            return;
        }
        this.E = i7;
        this.f3805f.setSearchAnimateType(i7);
        SearchBarFunctionButton searchBarFunctionButton = this.f3807g;
        if (searchBarFunctionButton != null) {
            if (this.E == 0) {
                this.f3805f.removeView(searchBarFunctionButton);
                removeView(this.f3807g);
                addView(this.f3807g);
            } else {
                this.f3805f.removeView(searchBarFunctionButton);
                removeView(this.f3807g);
                this.f3805f.addView(this.f3807g);
            }
            this.f3807g.setSearchAnimateType(this.E);
        }
        requestLayout();
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i7 = this.f3811l;
            this.f3811l = colorStateList.getDefaultColor();
            if (this.f3805f.getCurrentBackgroundColor() == i7) {
                this.f3805f.setCurrentBackgroundColor(this.f3811l);
            }
            this.T.setColor(this.f3811l);
            invalidate();
        }
    }

    @Deprecated
    public void setSearchViewAnimateHeightPercent(float f2) {
    }

    public void setSearchViewIcon(Drawable drawable) {
        i(this.f3805f.getSearchIconView(), drawable, this.f3817r);
    }

    public void setUseResponsivePadding(boolean z10) {
        this.f3813n = z10;
        requestLayout();
    }

    public final void v(float f2) {
        SearchBarFunctionButton searchBarFunctionButton;
        if (u3.f.d()) {
            float fMax = Math.max(0.0f, Math.min(f2, 1.0f));
            v5.f.j(this.f3808h, 5, 0, 0, fMax);
            if (this.E == 0 && (searchBarFunctionButton = this.f3807g) != null) {
                v5.f.j(searchBarFunctionButton, 5, 0, 0, fMax);
            }
            v5.f.j(this.f3809i, 5, 0, 0, fMax);
            v5.f.j(this.j, 5, 0, 0, fMax);
            v5.f.j(this.f3805f, 5, 0, 0, fMax);
        }
    }

    public final void w(float f2) {
        x(this.f3805f, f2, u3.j.f9613b);
        SearchBarIconButton searchBarIconButton = this.f3809i;
        u3.j jVar = u3.j.f9614c;
        x(searchBarIconButton, f2, jVar);
        x(this.j, f2, jVar);
        if (u3.f.d()) {
            SearchBarBackgroundView searchBarBackgroundView = this.f3805f;
            searchBarBackgroundView.f3867b.setAlpha((int) ((1.0f - Math.max(0.0f, Math.min(f2, 1.0f))) * searchBarBackgroundView.V));
            SearchBarIconButton searchBarIconButton2 = this.f3809i;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.d.setAlpha((int) ((1.0f - Math.max(0.0f, Math.min(f2, 1.0f))) * searchBarIconButton2.f3905m));
                searchBarIconButton2.invalidate();
            }
            SearchBarIconButton searchBarIconButton3 = this.j;
            if (searchBarIconButton3 != null) {
                searchBarIconButton3.d.setAlpha((int) ((1.0f - Math.max(0.0f, Math.min(f2, 1.0f))) * searchBarIconButton3.f3905m));
                searchBarIconButton3.invalidate();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    public final void x(View view, float f2, u3.j jVar) {
        if (view == null) {
            w4.a.b("COUISearchBar", "updateMaterial view is null");
            return;
        }
        float fMax = Math.max(0.0f, Math.min(f2, 1.0f));
        if (t2.d.k(getContext())) {
            Context context = view.getContext();
            u3.c cVar = u3.c.f9572a;
            boolean z10 = u3.e.f9587a;
            ka.i.e(context, "context");
            ArgbEvaluator argbEvaluator = u3.d.f9576a;
            u3.b bVarB = k.b(context, cVar);
            Context context2 = view.getContext();
            u3.c cVar2 = u3.c.f9573b;
            ka.i.e(context2, "context");
            u3.b bVarB2 = k.b(context2, cVar2);
            ka.i.e(bVarB, "startParams");
            ka.i.e(bVarB2, "endParams");
            if (k.c()) {
                Context context3 = view.getContext();
                if (fMax == 0.0f) {
                    ka.i.b(context3);
                    if (!k.e(context3, bVarB)) {
                        if (fMax == 1.0f) {
                            ka.i.b(context3);
                            if (k.e(context3, bVarB2)) {
                                if (k.a(33, 34)) {
                                    k.f(view, null);
                                }
                            }
                        }
                        ka.i.b(context3);
                        float f10 = bVarB2.f9565a;
                        float f11 = bVarB.f9565a;
                        float fC = okio.a.c(f10, f11, fMax, f11);
                        ArgbEvaluator argbEvaluator2 = u3.d.f9576a;
                        Object objEvaluate = argbEvaluator2.evaluate(fMax, Integer.valueOf(Color.parseColor(bVarB.f9568e)), Integer.valueOf(Color.parseColor(bVarB2.f9568e)));
                        ka.i.c(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) objEvaluate).intValue();
                        Object objEvaluate2 = argbEvaluator2.evaluate(fMax, Integer.valueOf(Color.parseColor(bVarB.f9570g)), Integer.valueOf(Color.parseColor(bVarB2.f9570g)));
                        ka.i.c(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        k.g(view, fC, iIntValue, bVarB2.f9566b, ((Integer) objEvaluate2).intValue(), bVarB2.f9567c);
                    } else if (k.a(33, 34)) {
                        k.f(view, null);
                    }
                } else {
                    if (fMax == 1.0f) {
                        ka.i.b(context3);
                        if (k.e(context3, bVarB2)) {
                            if (k.a(33, 34)) {
                                k.f(view, null);
                            }
                        }
                    }
                    ka.i.b(context3);
                    float f12 = bVarB2.f9565a;
                    float f13 = bVarB.f9565a;
                    float fC2 = okio.a.c(f12, f13, fMax, f13);
                    ArgbEvaluator argbEvaluator3 = u3.d.f9576a;
                    Object objEvaluate3 = argbEvaluator3.evaluate(fMax, Integer.valueOf(Color.parseColor(bVarB.f9568e)), Integer.valueOf(Color.parseColor(bVarB2.f9568e)));
                    ka.i.c(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) objEvaluate3).intValue();
                    Object objEvaluate4 = argbEvaluator3.evaluate(fMax, Integer.valueOf(Color.parseColor(bVarB.f9570g)), Integer.valueOf(Color.parseColor(bVarB2.f9570g)));
                    ka.i.c(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                    k.g(view, fC2, iIntValue2, bVarB2.f9566b, ((Integer) objEvaluate4).intValue(), bVarB2.f9567c);
                }
            } else if (u3.e.f9587a) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
            }
        }
        if (t2.d.m(getContext())) {
            Context context4 = view.getContext();
            u3.j jVar2 = u3.j.f9612a;
            boolean z11 = u3.e.f9587a;
            ka.i.e(context4, "context");
            u3.g gVarD = u3.i.d(context4, jVar2);
            Context context5 = view.getContext();
            ka.i.e(context5, "context");
            u3.g gVarD2 = u3.i.d(context5, jVar);
            if (k.c()) {
                u3.i.f(view, gVarD, gVarD2, fMax);
            } else if (u3.e.f9587a) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
            }
        }
    }

    public COUISearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSearchBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public COUISearchBar(Context context, AttributeSet attributeSet, int i7) {
        ?? r14;
        int i10 = x1.j.j(context) ? com.support.toolbar.R$style.Widget_COUI_COUISearchBar_Dark : com.support.toolbar.R$style.Widget_COUI_COUISearchBar;
        super(context, attributeSet, i7, i10);
        this.f3797a = new Rect();
        this.f3799b = new AtomicInteger(0);
        q0.h hVar = new q0.h();
        q0.h hVar2 = new q0.h();
        q0.h hVar3 = new q0.h();
        y3.i iVar = new y3.i();
        q0.h hVar4 = new q0.h();
        y3.i iVar2 = new y3.i();
        q0.h hVar5 = new q0.h();
        q0.h hVar6 = new q0.h();
        this.f3801c = hVar6;
        y3.i iVar3 = new y3.i();
        y3.i iVar4 = new y3.i();
        y3.i iVar5 = new y3.i();
        this.d = iVar5;
        this.f3803e = new y3.i();
        this.f3810k = 0;
        this.f3813n = true;
        this.f3824y = 0;
        this.f3825z = true;
        this.E = 0;
        this.F = false;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = 0.0f;
        this.Q = 0;
        this.W = false;
        this.f3798a0 = false;
        this.f3806f0 = 0;
        getContext();
        t8.a aVar = new t8.a(8);
        if (!u3.f.c()) {
            aVar.d = new g5.b();
            aVar.f9425c = new g5.e();
            aVar.f9424b = new g5.h();
        } else {
            aVar.d = new g5.c();
            aVar.f9425c = new g5.f();
            aVar.f9424b = new g5.i();
        }
        this.f3802c0 = aVar;
        this.U = (g5.g) aVar.f9424b;
        this.V = (g5.d) this.f3802c0.f9425c;
        SearchBarBackgroundView searchBarBackgroundView = new SearchBarBackgroundView(getContext());
        this.f3805f = searchBarBackgroundView;
        addView(searchBarBackgroundView);
        int[] iArr = R$styleable.COUISearchBar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, i10);
        int i11 = R$styleable.COUISearchBar_couiHideFunctionalButton;
        this.F = typedArrayObtainStyledAttributes.getBoolean(i11, false);
        typedArrayObtainStyledAttributes.recycle();
        n();
        if (attributeSet != null) {
            this.f3824y = attributeSet.getStyleAttribute();
        }
        if (this.f3824y == 0) {
            this.f3824y = i7;
        }
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f3823x = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_height);
        this.f3816q = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_normal_background_height);
        this.f3817r = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_size);
        this.f3818s = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_width);
        this.f3819t = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_width);
        this.f3820u = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_gap_between_background);
        this.f3821v = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_max_width);
        this.f3822w = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_start_gap);
        Resources resources = context.getResources();
        int i12 = R$dimen.coui_search_view_icon_size;
        this.A = resources.getDimensionPixelSize(i12);
        this.B = context.getResources().getDimensionPixelSize(i12);
        this.f3814o = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_end_gap);
        this.f3815p = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_expanded)};
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i7, i10);
        int i13 = R$styleable.COUISearchBar_functionalButtonText;
        if (typedArrayObtainStyledAttributes2.hasValue(i13) && m()) {
            this.f3807g.setText(typedArrayObtainStyledAttributes2.getString(i13));
        }
        int i14 = R$styleable.COUISearchBar_functionalButtonTextColor;
        if (typedArrayObtainStyledAttributes2.hasValue(i14) && m()) {
            this.f3807g.setTextColor(typedArrayObtainStyledAttributes2.getColorStateList(i14));
        }
        typedArrayObtainStyledAttributes2.recycle();
        SearchBarBackgroundView searchBarBackgroundView2 = this.f3805f;
        searchBarBackgroundView2.getClass();
        searchBarBackgroundView2.L = context.getResources().getDimensionPixelSize(i12);
        searchBarBackgroundView2.M = context.getResources().getDimensionPixelSize(i12);
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, iArr, i7, i10);
        searchBarBackgroundView2.F = typedArrayObtainStyledAttributes3.getBoolean(i11, false);
        typedArrayObtainStyledAttributes3.recycle();
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr, i7, i10);
        int i15 = R$styleable.COUISearchBar_inputTextSize;
        if (typedArrayObtainStyledAttributes4.hasValue(i15)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(i15, 0);
            searchBarBackgroundView2.f3880q.setTextSize(0, dimensionPixelSize);
            COUIHintAnimationLayout cOUIHintAnimationLayout = searchBarBackgroundView2.f3881r;
            if (cOUIHintAnimationLayout != null) {
                cOUIHintAnimationLayout.setTextSize(dimensionPixelSize);
            }
        }
        int i16 = R$styleable.COUISearchBar_inputTextColor;
        if (typedArrayObtainStyledAttributes4.hasValue(i16)) {
            searchBarBackgroundView2.f3880q.setTextColor(typedArrayObtainStyledAttributes4.getColorStateList(i16));
        }
        int i17 = R$styleable.COUISearchBar_normalHintColor;
        if (typedArrayObtainStyledAttributes4.hasValue(i17)) {
            searchBarBackgroundView2.f3880q.setHintTextColor(typedArrayObtainStyledAttributes4.getColorStateList(i17));
        }
        if (typedArrayObtainStyledAttributes4.hasValue(i13) && !searchBarBackgroundView2.F) {
            searchBarBackgroundView2.f3882s.setText(typedArrayObtainStyledAttributes4.getString(i13));
        }
        if (typedArrayObtainStyledAttributes4.hasValue(i14) && !searchBarBackgroundView2.F) {
            searchBarBackgroundView2.f3882s.setTextColor(typedArrayObtainStyledAttributes4.getColorStateList(i14));
        }
        Resources resources2 = searchBarBackgroundView2.getContext().getResources();
        int i18 = R$drawable.coui_search_view_icon;
        Resources.Theme theme = searchBarBackgroundView2.getContext().getTheme();
        ThreadLocal threadLocal = n.f10869a;
        Drawable drawableA = z.h.a(resources2, i18, theme);
        int i19 = R$styleable.COUISearchBar_couiSearchIcon;
        drawableA = typedArrayObtainStyledAttributes4.hasValue(i19) ? typedArrayObtainStyledAttributes4.getDrawable(i19) : drawableA;
        int intrinsicWidth = drawableA.getIntrinsicWidth();
        int i20 = searchBarBackgroundView2.L;
        if (intrinsicWidth > i20) {
            int i21 = (int) (i20 * searchBarBackgroundView2.getResources().getDisplayMetrics().density);
            int i22 = (int) (searchBarBackgroundView2.M * searchBarBackgroundView2.getResources().getDisplayMetrics().density);
            int intrinsicWidth2 = drawableA.getIntrinsicWidth();
            int intrinsicHeight = drawableA.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth2, intrinsicHeight, drawableA.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            r14 = 0;
            drawableA.setBounds(0, 0, intrinsicWidth2, intrinsicHeight);
            drawableA.draw(canvas);
            drawableA = new BitmapDrawable(Bitmap.createScaledBitmap(bitmapCreateBitmap, i21, i22, true));
        } else {
            r14 = 0;
        }
        if (searchBarBackgroundView2.f3883t == null) {
            ImageView imageViewB = searchBarBackgroundView2.b(drawableA, r14, r14, r14);
            searchBarBackgroundView2.f3883t = imageViewB;
            imageViewB.setId(R$id.animated_search_icon);
            searchBarBackgroundView2.f3883t.setImportantForAccessibility(2);
        }
        ImageView imageView = searchBarBackgroundView2.f3883t;
        int i23 = searchBarBackgroundView2.A;
        if (imageView != null) {
            imageView.setImageDrawable(drawableA);
            imageView.setClickable(true);
            int intrinsicWidth3 = (i23 - drawableA.getIntrinsicWidth()) / 2;
            imageView.setPadding(intrinsicWidth3, 0, intrinsicWidth3, 0);
        }
        int i24 = R$styleable.COUISearchBar_searchHint;
        if (typedArrayObtainStyledAttributes4.hasValue(i24)) {
            searchBarBackgroundView2.f3880q.setHint(typedArrayObtainStyledAttributes4.getString(i24));
        }
        searchBarBackgroundView2.E = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.COUISearchBar_couiSearchClearSelector, R$drawable.ic_edit_text_delete_search_view);
        typedArrayObtainStyledAttributes4.recycle();
        if (u3.f.d()) {
            this.f3811l = x1.j.e(getContext(), com.support.appcompat.R$attr.couiColorBar, 0);
        } else {
            this.f3811l = z.i.a(getContext().getResources(), R$color.coui_search_view_selector_color_normal, getContext().getTheme());
        }
        this.f3805f.setButtonDividerColor(x1.j.d(getContext(), com.support.appcompat.R$attr.couiColorDivider));
        this.f3805f.setCurrentBackgroundColor(this.f3811l);
        this.C = getResources().getString(R$string.coui_search_edit_box_description);
        this.D = getResources().getString(R$string.support_abc_searchview_description_search);
        this.T = new ColorDrawable(this.f3811l);
        iVar3.b(this.U.a());
        iVar3.a(this.U.b());
        this.d0 = this.U.c();
        this.f3804e0 = this.U.f();
        iVar.b(this.U.g());
        iVar.a(this.U.h());
        iVar2.b(this.U.i());
        iVar2.a(this.U.j());
        y3.h hVar7 = this.J;
        if (hVar7 != null) {
            hVar7.h(this.U.d());
        }
        y3.h hVar8 = this.K;
        if (hVar8 != null) {
            hVar8.h(this.U.k());
        }
        y3.h hVar9 = this.L;
        if (hVar9 != null) {
            hVar9.h(this.U.e());
        }
        y3.h hVar10 = new y3.h(hVar);
        this.J = hVar10;
        hVar10.h(this.U.d());
        y3.h hVar11 = this.J;
        hVar11.f10778y = iVar3;
        final int i25 = 0;
        hVar11.b(new y3.f(this) { // from class: f5.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5675b;

            {
                this.f5675b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                COUISearchBar cOUISearchBar = this.f5675b;
                switch (i25) {
                    case 0:
                        float f11 = f2 / 1000.0f;
                        if (cOUISearchBar.E == 0) {
                            if (cOUISearchBar.W) {
                                cOUISearchBar.v(f11);
                            }
                            if (cOUISearchBar.f3798a0) {
                                cOUISearchBar.w(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f3805f;
                        float f12 = cOUISearchBar.S;
                        float f13 = cOUISearchBar.R;
                        searchBarBackgroundView3.S = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f3873i;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i26 = searchBarBackgroundView3.O;
                        if (i26 > 0) {
                            int i27 = (int) (i26 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i27 > 0) {
                                searchBarBackgroundView3.Q = i27;
                                int i28 = searchBarBackgroundView3.P;
                                if (i28 <= 0 || Math.abs(i27 - i28) >= 30) {
                                    int i29 = searchBarBackgroundView3.O;
                                    if (i29 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i29, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.f(searchBarBackgroundView3.O);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.P, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.f(searchBarBackgroundView3.P);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f3870f;
                                    if (zE2) {
                                        rect.set(measuredWidth - i27, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i27, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                                searchBarBackgroundView3.f3885v.setX(searchBarBackgroundView3.f3888y + width);
                                if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                    searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y + searchBarBackgroundView3.f3885v.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y);
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                            ImageView imageView2 = searchBarBackgroundView3.f3885v;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(((rectF.right - searchBarBackgroundView3.f3888y) - searchBarBackgroundView3.f3885v.getMeasuredWidth()) - searchBarBackgroundView3.f3884u.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                            ImageView imageView3 = searchBarBackgroundView3.f3884u;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(cOUISearchBar, f2);
                        break;
                    case 2:
                        COUISearchBar.c(cOUISearchBar, f2);
                        break;
                    case 3:
                        String[] strArr = COUISearchBar.f3796g0;
                        float f15 = f2 / 1000.0f;
                        if (cOUISearchBar.m()) {
                            float f16 = cOUISearchBar.d0;
                            float f17 = ((1.0f - f16) * f15) + f16;
                            cOUISearchBar.getContext();
                            if (!u3.f.c()) {
                                cOUISearchBar.f3807g.setTranslationX((1.0f - f15) * 0.0f);
                            }
                            cOUISearchBar.f3807g.setAlpha(f15);
                            cOUISearchBar.f3807g.setScaleX(f17);
                            cOUISearchBar.f3807g.setScaleY(f17);
                            COUISearchBar.u(cOUISearchBar.f3807g, 1.0f - f15);
                        }
                        break;
                    default:
                        float f18 = f2 / 1000.0f;
                        float f19 = cOUISearchBar.f3804e0;
                        float f20 = 1.0f - f18;
                        float fC = okio.a.c(1.0f, f19, f20, f19);
                        if (COUISearchBar.t(cOUISearchBar.f3809i)) {
                            cOUISearchBar.f3809i.setAlpha(f20);
                            cOUISearchBar.f3809i.setScaleX(fC);
                            cOUISearchBar.f3809i.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.f3809i, f18);
                        }
                        if (COUISearchBar.t(cOUISearchBar.j)) {
                            cOUISearchBar.j.setAlpha(f20);
                            cOUISearchBar.j.setScaleX(fC);
                            cOUISearchBar.j.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.j, f18);
                        }
                        break;
                }
            }
        });
        this.J.a(new y3.e(this) { // from class: f5.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5677b;

            {
                this.f5677b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i25) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f5677b;
                        cOUISearchBar.P = f2;
                        cOUISearchBar.M = true;
                        cOUISearchBar.h();
                        break;
                    case 1:
                        COUISearchBar.d(this.f5677b, f2);
                        break;
                    case 2:
                        COUISearchBar.a(this.f5677b, f2);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f5677b;
                        cOUISearchBar2.N = true;
                        cOUISearchBar2.h();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f5677b;
                        cOUISearchBar3.O = true;
                        cOUISearchBar3.h();
                        break;
                }
            }
        });
        y3.h hVar12 = new y3.h(hVar3);
        this.K = hVar12;
        hVar12.h(this.U.k());
        y3.h hVar13 = this.K;
        hVar13.f10778y = iVar;
        final int i26 = 3;
        hVar13.b(new y3.f(this) { // from class: f5.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5675b;

            {
                this.f5675b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                COUISearchBar cOUISearchBar = this.f5675b;
                switch (i26) {
                    case 0:
                        float f11 = f2 / 1000.0f;
                        if (cOUISearchBar.E == 0) {
                            if (cOUISearchBar.W) {
                                cOUISearchBar.v(f11);
                            }
                            if (cOUISearchBar.f3798a0) {
                                cOUISearchBar.w(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f3805f;
                        float f12 = cOUISearchBar.S;
                        float f13 = cOUISearchBar.R;
                        searchBarBackgroundView3.S = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f3873i;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i27 = searchBarBackgroundView3.O;
                        if (i27 > 0) {
                            int i28 = (int) (i27 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i28 > 0) {
                                searchBarBackgroundView3.Q = i28;
                                int i29 = searchBarBackgroundView3.P;
                                if (i29 <= 0 || Math.abs(i28 - i29) >= 30) {
                                    int i210 = searchBarBackgroundView3.O;
                                    if (i210 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i210, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.f(searchBarBackgroundView3.O);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.P, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.f(searchBarBackgroundView3.P);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f3870f;
                                    if (zE2) {
                                        rect.set(measuredWidth - i28, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i28, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                                searchBarBackgroundView3.f3885v.setX(searchBarBackgroundView3.f3888y + width);
                                if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                    searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y + searchBarBackgroundView3.f3885v.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y);
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                            ImageView imageView2 = searchBarBackgroundView3.f3885v;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(((rectF.right - searchBarBackgroundView3.f3888y) - searchBarBackgroundView3.f3885v.getMeasuredWidth()) - searchBarBackgroundView3.f3884u.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                            ImageView imageView3 = searchBarBackgroundView3.f3884u;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(cOUISearchBar, f2);
                        break;
                    case 2:
                        COUISearchBar.c(cOUISearchBar, f2);
                        break;
                    case 3:
                        String[] strArr = COUISearchBar.f3796g0;
                        float f15 = f2 / 1000.0f;
                        if (cOUISearchBar.m()) {
                            float f16 = cOUISearchBar.d0;
                            float f17 = ((1.0f - f16) * f15) + f16;
                            cOUISearchBar.getContext();
                            if (!u3.f.c()) {
                                cOUISearchBar.f3807g.setTranslationX((1.0f - f15) * 0.0f);
                            }
                            cOUISearchBar.f3807g.setAlpha(f15);
                            cOUISearchBar.f3807g.setScaleX(f17);
                            cOUISearchBar.f3807g.setScaleY(f17);
                            COUISearchBar.u(cOUISearchBar.f3807g, 1.0f - f15);
                        }
                        break;
                    default:
                        float f18 = f2 / 1000.0f;
                        float f19 = cOUISearchBar.f3804e0;
                        float f20 = 1.0f - f18;
                        float fC = okio.a.c(1.0f, f19, f20, f19);
                        if (COUISearchBar.t(cOUISearchBar.f3809i)) {
                            cOUISearchBar.f3809i.setAlpha(f20);
                            cOUISearchBar.f3809i.setScaleX(fC);
                            cOUISearchBar.f3809i.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.f3809i, f18);
                        }
                        if (COUISearchBar.t(cOUISearchBar.j)) {
                            cOUISearchBar.j.setAlpha(f20);
                            cOUISearchBar.j.setScaleX(fC);
                            cOUISearchBar.j.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.j, f18);
                        }
                        break;
                }
            }
        });
        this.K.a(new y3.e(this) { // from class: f5.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5677b;

            {
                this.f5677b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i26) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f5677b;
                        cOUISearchBar.P = f2;
                        cOUISearchBar.M = true;
                        cOUISearchBar.h();
                        break;
                    case 1:
                        COUISearchBar.d(this.f5677b, f2);
                        break;
                    case 2:
                        COUISearchBar.a(this.f5677b, f2);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f5677b;
                        cOUISearchBar2.N = true;
                        cOUISearchBar2.h();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f5677b;
                        cOUISearchBar3.O = true;
                        cOUISearchBar3.h();
                        break;
                }
            }
        });
        y3.h hVar14 = new y3.h(hVar4);
        this.L = hVar14;
        hVar14.h(this.U.e());
        y3.h hVar15 = this.L;
        hVar15.f10778y = iVar2;
        final int i27 = 4;
        hVar15.b(new y3.f(this) { // from class: f5.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5675b;

            {
                this.f5675b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                COUISearchBar cOUISearchBar = this.f5675b;
                switch (i27) {
                    case 0:
                        float f11 = f2 / 1000.0f;
                        if (cOUISearchBar.E == 0) {
                            if (cOUISearchBar.W) {
                                cOUISearchBar.v(f11);
                            }
                            if (cOUISearchBar.f3798a0) {
                                cOUISearchBar.w(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f3805f;
                        float f12 = cOUISearchBar.S;
                        float f13 = cOUISearchBar.R;
                        searchBarBackgroundView3.S = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f3873i;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i28 = searchBarBackgroundView3.O;
                        if (i28 > 0) {
                            int i29 = (int) (i28 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i29 > 0) {
                                searchBarBackgroundView3.Q = i29;
                                int i210 = searchBarBackgroundView3.P;
                                if (i210 <= 0 || Math.abs(i29 - i210) >= 30) {
                                    int i211 = searchBarBackgroundView3.O;
                                    if (i211 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i211, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.f(searchBarBackgroundView3.O);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.P, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.f(searchBarBackgroundView3.P);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f3870f;
                                    if (zE2) {
                                        rect.set(measuredWidth - i29, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i29, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                                searchBarBackgroundView3.f3885v.setX(searchBarBackgroundView3.f3888y + width);
                                if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                    searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y + searchBarBackgroundView3.f3885v.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y);
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                            ImageView imageView2 = searchBarBackgroundView3.f3885v;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(((rectF.right - searchBarBackgroundView3.f3888y) - searchBarBackgroundView3.f3885v.getMeasuredWidth()) - searchBarBackgroundView3.f3884u.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                            ImageView imageView3 = searchBarBackgroundView3.f3884u;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(cOUISearchBar, f2);
                        break;
                    case 2:
                        COUISearchBar.c(cOUISearchBar, f2);
                        break;
                    case 3:
                        String[] strArr = COUISearchBar.f3796g0;
                        float f15 = f2 / 1000.0f;
                        if (cOUISearchBar.m()) {
                            float f16 = cOUISearchBar.d0;
                            float f17 = ((1.0f - f16) * f15) + f16;
                            cOUISearchBar.getContext();
                            if (!u3.f.c()) {
                                cOUISearchBar.f3807g.setTranslationX((1.0f - f15) * 0.0f);
                            }
                            cOUISearchBar.f3807g.setAlpha(f15);
                            cOUISearchBar.f3807g.setScaleX(f17);
                            cOUISearchBar.f3807g.setScaleY(f17);
                            COUISearchBar.u(cOUISearchBar.f3807g, 1.0f - f15);
                        }
                        break;
                    default:
                        float f18 = f2 / 1000.0f;
                        float f19 = cOUISearchBar.f3804e0;
                        float f20 = 1.0f - f18;
                        float fC = okio.a.c(1.0f, f19, f20, f19);
                        if (COUISearchBar.t(cOUISearchBar.f3809i)) {
                            cOUISearchBar.f3809i.setAlpha(f20);
                            cOUISearchBar.f3809i.setScaleX(fC);
                            cOUISearchBar.f3809i.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.f3809i, f18);
                        }
                        if (COUISearchBar.t(cOUISearchBar.j)) {
                            cOUISearchBar.j.setAlpha(f20);
                            cOUISearchBar.j.setScaleX(fC);
                            cOUISearchBar.j.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.j, f18);
                        }
                        break;
                }
            }
        });
        this.L.a(new y3.e(this) { // from class: f5.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5677b;

            {
                this.f5677b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i27) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f5677b;
                        cOUISearchBar.P = f2;
                        cOUISearchBar.M = true;
                        cOUISearchBar.h();
                        break;
                    case 1:
                        COUISearchBar.d(this.f5677b, f2);
                        break;
                    case 2:
                        COUISearchBar.a(this.f5677b, f2);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f5677b;
                        cOUISearchBar2.N = true;
                        cOUISearchBar2.h();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f5677b;
                        cOUISearchBar3.O = true;
                        cOUISearchBar3.h();
                        break;
                }
            }
        });
        iVar4.b(this.V.a());
        iVar4.a(this.V.b());
        this.V.d();
        y3.h hVar16 = this.I;
        if (hVar16 != null) {
            hVar16.h(this.V.g());
        }
        y3.h hVar17 = new y3.h(hVar2);
        this.I = hVar17;
        hVar17.h(this.V.g());
        y3.h hVar18 = this.I;
        hVar18.f10778y = iVar4;
        hVar18.b(new f5.e(this, 0));
        final int i28 = 1;
        this.I.a(new y3.e(this) { // from class: f5.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5677b;

            {
                this.f5677b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i28) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f5677b;
                        cOUISearchBar.P = f2;
                        cOUISearchBar.M = true;
                        cOUISearchBar.h();
                        break;
                    case 1:
                        COUISearchBar.d(this.f5677b, f2);
                        break;
                    case 2:
                        COUISearchBar.a(this.f5677b, f2);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f5677b;
                        cOUISearchBar2.N = true;
                        cOUISearchBar2.h();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f5677b;
                        cOUISearchBar3.O = true;
                        cOUISearchBar3.h();
                        break;
                }
            }
        });
        y3.h hVar19 = new y3.h(hVar5);
        this.G = hVar19;
        hVar19.h(this.V.i());
        this.G.f10778y = iVar5;
        this.H = new y3.h(hVar6);
        float fA = this.V.a();
        y3.i iVar6 = this.d;
        iVar6.b(fA);
        iVar6.a(this.V.b());
        this.f3800b0 = this.V.c();
        float fH = this.V.h();
        y3.i iVar7 = this.f3803e;
        iVar7.a(fH);
        iVar7.b(this.V.e());
        if (this.H == null) {
            this.H = new y3.h(this.f3801c);
        }
        this.H.h(this.V.f());
        this.H.f10778y = iVar7;
        this.V.d();
        y3.h hVar20 = this.G;
        if (hVar20 != null) {
            hVar20.h(this.V.i());
        }
        final int i29 = 1;
        this.H.b(new y3.f(this) { // from class: f5.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5675b;

            {
                this.f5675b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                COUISearchBar cOUISearchBar = this.f5675b;
                switch (i29) {
                    case 0:
                        float f11 = f2 / 1000.0f;
                        if (cOUISearchBar.E == 0) {
                            if (cOUISearchBar.W) {
                                cOUISearchBar.v(f11);
                            }
                            if (cOUISearchBar.f3798a0) {
                                cOUISearchBar.w(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f3805f;
                        float f12 = cOUISearchBar.S;
                        float f13 = cOUISearchBar.R;
                        searchBarBackgroundView3.S = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f3873i;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i210 = searchBarBackgroundView3.O;
                        if (i210 > 0) {
                            int i211 = (int) (i210 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i211 > 0) {
                                searchBarBackgroundView3.Q = i211;
                                int i212 = searchBarBackgroundView3.P;
                                if (i212 <= 0 || Math.abs(i211 - i212) >= 30) {
                                    int i213 = searchBarBackgroundView3.O;
                                    if (i213 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i213, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.f(searchBarBackgroundView3.O);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.P, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.f(searchBarBackgroundView3.P);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f3870f;
                                    if (zE2) {
                                        rect.set(measuredWidth - i211, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i211, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                                searchBarBackgroundView3.f3885v.setX(searchBarBackgroundView3.f3888y + width);
                                if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                    searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y + searchBarBackgroundView3.f3885v.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y);
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                            ImageView imageView2 = searchBarBackgroundView3.f3885v;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(((rectF.right - searchBarBackgroundView3.f3888y) - searchBarBackgroundView3.f3885v.getMeasuredWidth()) - searchBarBackgroundView3.f3884u.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                            ImageView imageView3 = searchBarBackgroundView3.f3884u;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(cOUISearchBar, f2);
                        break;
                    case 2:
                        COUISearchBar.c(cOUISearchBar, f2);
                        break;
                    case 3:
                        String[] strArr = COUISearchBar.f3796g0;
                        float f15 = f2 / 1000.0f;
                        if (cOUISearchBar.m()) {
                            float f16 = cOUISearchBar.d0;
                            float f17 = ((1.0f - f16) * f15) + f16;
                            cOUISearchBar.getContext();
                            if (!u3.f.c()) {
                                cOUISearchBar.f3807g.setTranslationX((1.0f - f15) * 0.0f);
                            }
                            cOUISearchBar.f3807g.setAlpha(f15);
                            cOUISearchBar.f3807g.setScaleX(f17);
                            cOUISearchBar.f3807g.setScaleY(f17);
                            COUISearchBar.u(cOUISearchBar.f3807g, 1.0f - f15);
                        }
                        break;
                    default:
                        float f18 = f2 / 1000.0f;
                        float f19 = cOUISearchBar.f3804e0;
                        float f20 = 1.0f - f18;
                        float fC = okio.a.c(1.0f, f19, f20, f19);
                        if (COUISearchBar.t(cOUISearchBar.f3809i)) {
                            cOUISearchBar.f3809i.setAlpha(f20);
                            cOUISearchBar.f3809i.setScaleX(fC);
                            cOUISearchBar.f3809i.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.f3809i, f18);
                        }
                        if (COUISearchBar.t(cOUISearchBar.j)) {
                            cOUISearchBar.j.setAlpha(f20);
                            cOUISearchBar.j.setScaleX(fC);
                            cOUISearchBar.j.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.j, f18);
                        }
                        break;
                }
            }
        });
        final int i30 = 2;
        this.G.b(new y3.f(this) { // from class: f5.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5675b;

            {
                this.f5675b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                COUISearchBar cOUISearchBar = this.f5675b;
                switch (i30) {
                    case 0:
                        float f11 = f2 / 1000.0f;
                        if (cOUISearchBar.E == 0) {
                            if (cOUISearchBar.W) {
                                cOUISearchBar.v(f11);
                            }
                            if (cOUISearchBar.f3798a0) {
                                cOUISearchBar.w(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f3805f;
                        float f12 = cOUISearchBar.S;
                        float f13 = cOUISearchBar.R;
                        searchBarBackgroundView3.S = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f3873i;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i210 = searchBarBackgroundView3.O;
                        if (i210 > 0) {
                            int i211 = (int) (i210 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i211 > 0) {
                                searchBarBackgroundView3.Q = i211;
                                int i212 = searchBarBackgroundView3.P;
                                if (i212 <= 0 || Math.abs(i211 - i212) >= 30) {
                                    int i213 = searchBarBackgroundView3.O;
                                    if (i213 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i213, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.f(searchBarBackgroundView3.O);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.P, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.f3889z, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.f(searchBarBackgroundView3.P);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f3870f;
                                    if (zE2) {
                                        rect.set(measuredWidth - i211, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i211, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                                searchBarBackgroundView3.f3885v.setX(searchBarBackgroundView3.f3888y + width);
                                if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                    searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y + searchBarBackgroundView3.f3885v.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(width + searchBarBackgroundView3.f3888y);
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3885v)) {
                            ImageView imageView2 = searchBarBackgroundView3.f3885v;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                                searchBarBackgroundView3.f3884u.setX(((rectF.right - searchBarBackgroundView3.f3888y) - searchBarBackgroundView3.f3885v.getMeasuredWidth()) - searchBarBackgroundView3.f3884u.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.h(searchBarBackgroundView3.f3884u)) {
                            ImageView imageView3 = searchBarBackgroundView3.f3884u;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.f3888y) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(cOUISearchBar, f2);
                        break;
                    case 2:
                        COUISearchBar.c(cOUISearchBar, f2);
                        break;
                    case 3:
                        String[] strArr = COUISearchBar.f3796g0;
                        float f15 = f2 / 1000.0f;
                        if (cOUISearchBar.m()) {
                            float f16 = cOUISearchBar.d0;
                            float f17 = ((1.0f - f16) * f15) + f16;
                            cOUISearchBar.getContext();
                            if (!u3.f.c()) {
                                cOUISearchBar.f3807g.setTranslationX((1.0f - f15) * 0.0f);
                            }
                            cOUISearchBar.f3807g.setAlpha(f15);
                            cOUISearchBar.f3807g.setScaleX(f17);
                            cOUISearchBar.f3807g.setScaleY(f17);
                            COUISearchBar.u(cOUISearchBar.f3807g, 1.0f - f15);
                        }
                        break;
                    default:
                        float f18 = f2 / 1000.0f;
                        float f19 = cOUISearchBar.f3804e0;
                        float f20 = 1.0f - f18;
                        float fC = okio.a.c(1.0f, f19, f20, f19);
                        if (COUISearchBar.t(cOUISearchBar.f3809i)) {
                            cOUISearchBar.f3809i.setAlpha(f20);
                            cOUISearchBar.f3809i.setScaleX(fC);
                            cOUISearchBar.f3809i.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.f3809i, f18);
                        }
                        if (COUISearchBar.t(cOUISearchBar.j)) {
                            cOUISearchBar.j.setAlpha(f20);
                            cOUISearchBar.j.setScaleX(fC);
                            cOUISearchBar.j.setScaleY(fC);
                            COUISearchBar.u(cOUISearchBar.j, f18);
                        }
                        break;
                }
            }
        });
        this.G.a(new y3.e(this) { // from class: f5.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f5677b;

            {
                this.f5677b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i30) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f5677b;
                        cOUISearchBar.P = f2;
                        cOUISearchBar.M = true;
                        cOUISearchBar.h();
                        break;
                    case 1:
                        COUISearchBar.d(this.f5677b, f2);
                        break;
                    case 2:
                        COUISearchBar.a(this.f5677b, f2);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f5677b;
                        cOUISearchBar2.N = true;
                        cOUISearchBar2.h();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f5677b;
                        cOUISearchBar3.O = true;
                        cOUISearchBar3.h();
                        break;
                }
            }
        });
        v5.f.l(this, 60, 60, 60, 60);
    }
}
