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
import android.util.ArraySet;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.CollapsibleActionView;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.coui.appcompat.COUIMaterialBlurEffect$BlurEffectType;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.effect.R$dimen;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.k;
import com.coui.appcompat.poplist.s;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.oplus.view.material.OplusMaterialEdgeParams;
import com.oplus.view.material.OplusMaterialMetaBallParams;
import com.oplus.view.material.OplusMaterialShadowParams;
import com.oplus.view.material.OplusMaterialUtil;
import com.support.appcompat.R$style;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$drawable;
import com.support.toolbar.R$id;
import com.support.toolbar.R$string;
import com.support.toolbar.R$styleable;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import t.m;

/* JADX INFO: loaded from: classes.dex */
public class COUISearchBar extends ViewGroup implements CollapsibleActionView, k {
    public static final String[] B0;
    public final int A;
    public int A0;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public boolean H;
    public final int I;
    public final int J;
    public final String K;
    public final String L;
    public int M;
    public boolean N;
    public boolean O;
    public final g1.i P;
    public g1.i Q;
    public final g1.i R;
    public final g1.i S;
    public final g1.i T;
    public final g1.i U;
    public boolean V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4592a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f4593a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f4594b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f4595b0;
    public final androidx.dynamicanimation.animation.h c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f4596c0;
    public final g1.j d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g1.j f4597e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f4598e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArraySet f4599f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ColorDrawable f4600f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SearchBarBackgroundView f4601g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final n2.g f4602g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SearchBarFunctionButton f4603h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final n2.d f4604h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SearchBarIconButton f4605i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f4606i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SearchBarIconButton f4607j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4608j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f4609k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f4610l0;
    public boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f4611n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f4612o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SearchBarIconButton f4613p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f4614p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4615q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4616r;
    public boolean r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4617s;
    public float s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4618t;
    public ColorStateList t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public MenuItem f4619u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final sd.a f4620u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4621v;
    public final float v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f4622w;
    public final float w0;
    public final int[] x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final float f4623x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4624y;
    public int y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f4625z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f4626z0;

    @Deprecated
    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4627a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeFloat(this.f4627a);
        }
    }

    static {
        new com.coui.appcompat.animation.b(2);
        B0 = new String[]{"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    }

    public COUISearchBar(Context context) {
        this(context, null);
    }

    public static BitmapDrawable H(Drawable drawable, int i9, int i10) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return new BitmapDrawable(Bitmap.createScaledBitmap(bitmapCreateBitmap, i9, i10, true));
    }

    public static void a(COUISearchBar cOUISearchBar) {
        SearchBarFunctionButton searchBarFunctionButton;
        SearchBarFunctionButton searchBarFunctionButton2;
        g1.i iVar = cOUISearchBar.Q;
        if (iVar != null && iVar.f9042i) {
            iVar.c();
        }
        if (cOUISearchBar.f4594b.get() == 1) {
            cOUISearchBar.setToolBarChildVisibility(8);
            SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.f4601g;
            searchBarBackgroundView.f4679j0 = false;
            searchBarBackgroundView.N = false;
            searchBarBackgroundView.invalidate();
            cOUISearchBar.f4601g.setTranslationX(0.0f);
            View searchEditOrAnimationLayout = cOUISearchBar.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout != null) {
                searchEditOrAnimationLayout.setAlpha(1.0f);
            }
            if (cOUISearchBar.o() && (searchBarFunctionButton2 = cOUISearchBar.f4603h) != null) {
                searchBarFunctionButton2.setTranslationX(0.0f);
                cOUISearchBar.f4603h.setScaleX(1.0f);
                cOUISearchBar.f4603h.setScaleY(1.0f);
                cOUISearchBar.f4603h.setAlpha(1.0f);
            }
            cOUISearchBar.requestLayout();
        } else {
            cOUISearchBar.setToolbarSearchIconAlpha(1.0f);
            SearchBarBackgroundView searchBarBackgroundView2 = cOUISearchBar.f4601g;
            searchBarBackgroundView2.f4679j0 = false;
            searchBarBackgroundView2.N = false;
            searchBarBackgroundView2.invalidate();
            cOUISearchBar.f4601g.setTranslationX(0.0f);
            View searchEditOrAnimationLayout2 = cOUISearchBar.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout2 != null) {
                searchEditOrAnimationLayout2.setAlpha(1.0f);
            }
            if (cOUISearchBar.o() && (searchBarFunctionButton = cOUISearchBar.f4603h) != null) {
                searchBarFunctionButton.setTranslationX(0.0f);
                cOUISearchBar.f4603h.setScaleX(1.0f);
                cOUISearchBar.f4603h.setScaleY(1.0f);
                cOUISearchBar.f4603h.setAlpha(1.0f);
                cOUISearchBar.f4603h.setRenderEffect(null);
            }
            cOUISearchBar.setVisibility(8);
            cOUISearchBar.setAlpha(1.0f);
            cOUISearchBar.setToolBarAlpha(1.0f);
            cOUISearchBar.setToolBarScale(1.0f);
            cOUISearchBar.setToolBarChildVisibility(0);
            cOUISearchBar.requestLayout();
        }
        cOUISearchBar.G();
        cOUISearchBar.C();
        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
        if (searchBarBackgroundView3 != null) {
            searchBarBackgroundView3.setRenderEffect(null);
        }
        SearchBarFunctionButton searchBarFunctionButton3 = cOUISearchBar.f4603h;
        if (searchBarFunctionButton3 == null) {
            return;
        }
        searchBarFunctionButton3.setRenderEffect(null);
    }

    public static /* synthetic */ void b(COUISearchBar cOUISearchBar, float f3) {
        float f10 = 1.0f - (f3 / 1000.0f);
        cOUISearchBar.setToolBarAlpha(f10);
        cOUISearchBar.setToolBarScale(f10);
        cOUISearchBar.setToolbarSearchIconAlpha(0.0f);
    }

    public static /* synthetic */ void c(COUISearchBar cOUISearchBar, float f3) {
        float f10 = f3 / 1000.0f;
        if (cOUISearchBar.o()) {
            float f11 = cOUISearchBar.v0;
            float fA = androidx.view.e.a(1.0f, f11, f10, f11);
            if (com.coui.appcompat.g.f()) {
                cOUISearchBar.f4603h.setTranslationX((1.0f - f10) * 0.0f);
            } else {
                cOUISearchBar.f4603h.setTranslationX((1.0f - f10) * cOUISearchBar.f4623x0);
            }
            cOUISearchBar.f4603h.setAlpha(1.0f);
            cOUISearchBar.setFunctionalButtonTextAlpha(f10);
            cOUISearchBar.f4603h.setScaleX(fA);
            cOUISearchBar.f4603h.setScaleY(fA);
            cOUISearchBar.B(cOUISearchBar.f4603h, 1.0f - f10);
        }
    }

    public static void d(COUISearchBar cOUISearchBar, float f3) {
        SearchBarFunctionButton searchBarFunctionButton;
        float f10 = f3 / 1000.0f;
        SearchBarBackgroundView searchBarBackgroundView = cOUISearchBar.f4601g;
        float fMax = Math.max(0.0f, (0.0f * f10) + 0.0f);
        searchBarBackgroundView.f4679j0 = true;
        boolean zE = searchBarBackgroundView.e();
        RectF rectF = searchBarBackgroundView.f4665b;
        if (zE) {
            float fMax2 = Math.max(0.0f, searchBarBackgroundView.getWidth());
            rectF.left = fMax2 - fMax;
            rectF.right = fMax2;
        } else {
            rectF.left = 0.0f;
            rectF.right = fMax;
        }
        searchBarBackgroundView.invalidate();
        cOUISearchBar.setToolbarSearchIconAlpha(0.0f);
        float f11 = 0;
        cOUISearchBar.f4601g.setTranslationX((f11 * f10) + f11);
        float f12 = 1.0f - f10;
        cOUISearchBar.B(cOUISearchBar.f4601g, 1.0f - (Math.abs(f12 - 0.5f) * 2.0f));
        if (cOUISearchBar.f4606i0) {
            cOUISearchBar.D(f10);
        }
        View searchEditOrAnimationLayout = cOUISearchBar.getSearchEditOrAnimationLayout();
        if (searchEditOrAnimationLayout != null) {
            searchEditOrAnimationLayout.setAlpha(f10);
        }
        if (!cOUISearchBar.o() || (searchBarFunctionButton = cOUISearchBar.f4603h) == null) {
            return;
        }
        int i9 = cOUISearchBar.f4596c0;
        searchBarFunctionButton.setTranslationX(((0 - i9) * f10) + i9);
        float f13 = cOUISearchBar.s0;
        float fA = androidx.view.e.a(1.0f, f13, f10, f13);
        cOUISearchBar.f4603h.setScaleX(fA);
        cOUISearchBar.f4603h.setScaleY(fA);
        cOUISearchBar.f4603h.setAlpha(f10);
        cOUISearchBar.B(cOUISearchBar.f4603h, f12);
    }

    public static void e(COUISearchBar cOUISearchBar) {
        if (cOUISearchBar.f4594b.get() == 1) {
            cOUISearchBar.setSearchBarToolbarFadeAnimating(false);
            cOUISearchBar.setVisibility(0);
            w(cOUISearchBar, 1.0f);
            cOUISearchBar.setToolBarAlpha(0.0f);
            cOUISearchBar.setToolBarScale(0.0f);
            cOUISearchBar.setToolBarChildVisibility(8);
            cOUISearchBar.l();
        } else {
            cOUISearchBar.setSearchBarToolbarFadeAnimating(false);
            cOUISearchBar.setVisibility(8);
            w(cOUISearchBar, 1.0f);
            cOUISearchBar.setToolBarAlpha(1.0f);
            cOUISearchBar.setToolBarScale(1.0f);
            cOUISearchBar.setToolBarChildVisibility(0);
            cOUISearchBar.m();
        }
        cOUISearchBar.G();
        cOUISearchBar.C();
        cOUISearchBar.requestLayout();
    }

    private ColorStateList getFunctionalButtonBaseTextColor() {
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton == null) {
            return null;
        }
        if (this.t0 == null) {
            this.t0 = searchBarFunctionButton.getTextColors();
        }
        return this.t0;
    }

    private int getInternalPaddingEnd() {
        return this.f4621v ? this.x[this.f4617s] : getPaddingEnd();
    }

    private int getInternalPaddingStart() {
        return this.f4621v ? this.x[this.f4617s] : getPaddingStart();
    }

    private int getMeltBallParamThirdPx() {
        return Math.round(TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
    }

    private int getOuterButtonCount() {
        boolean z10 = z(this.f4607j);
        boolean z11 = z(this.f4613p);
        return (z11 ? 1 : 0) + (z10 ? 1 : 0);
    }

    private View getSearchEditOrAnimationLayout() {
        return this.f4601g.getHintLayoutMayBeNull() != null ? this.f4601g.getHintLayoutMayBeNull() : this.f4601g.getSearchEditText();
    }

    private float getToolbarTitleBaseAlpha() {
        return 1.0f;
    }

    public static int h(int i9, int i10, int i11) {
        return ((i10 - i11) / 2) + i9;
    }

    public static void j(ImageView imageView, Drawable drawable, int i9) {
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            imageView.setClickable(true);
            if (drawable != null) {
                int intrinsicWidth = (i9 - drawable.getIntrinsicWidth()) / 2;
                imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
            }
        }
    }

    private void setBlurEffectEnable(boolean z10) {
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setBlurEffectEnable(z10);
        }
        this.f4601g.setBlurEffectEnable(z10);
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setBlurEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setBlurEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setBlurEffectEnable(z10);
        }
        if (this.f4608j0 && this.f4594b.get() == 0) {
            E(0.0f);
        }
    }

    private void setFunctionalButtonTextAlpha(float f3) {
        ColorStateList functionalButtonBaseTextColor = getFunctionalButtonBaseTextColor();
        if (functionalButtonBaseTextColor == null) {
            return;
        }
        int colorForState = functionalButtonBaseTextColor.getColorForState(this.f4603h.getDrawableState(), functionalButtonBaseTextColor.getDefaultColor());
        this.f4603h.setTextColor(u.a.f(colorForState, Math.round(Color.alpha(colorForState) * Math.max(0.0f, Math.min(1.0f, f3)))));
    }

    private void setMenuItem(MenuItem menuItem) {
        this.f4619u = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.f4619u.setActionView((View) null);
    }

    private void setOuterButtonVisibility(int i9) {
        if (i9 == 0 || i9 == 4 || i9 == 8) {
            SearchBarIconButton searchBarIconButton = this.f4607j;
            if (searchBarIconButton != null) {
                searchBarIconButton.setVisibility(i9);
            }
            SearchBarIconButton searchBarIconButton2 = this.f4613p;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.setVisibility(i9);
            }
        }
    }

    private void setSearchBarToolbarFadeAnimating(boolean z10) {
        this.f4601g.setToolbarFadeAnimating(z10);
    }

    private void setSpotlightEffectEnable(boolean z10) {
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setSpotLightEnabled(z10);
        }
        this.f4601g.setSpotLightEnabled(z10);
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setSpotLightEnabled(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setSpotLightEnabled(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setSpotLightEnabled(z10);
        }
    }

    private void setStrokeEffectEnable(boolean z10) {
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setStrokeEffectEnable(z10);
        }
        this.f4601g.setStrokeEffectEnable(z10);
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setStrokeEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setStrokeEffectEnable(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setStrokeEffectEnable(z10);
        }
        if (this.f4608j0 && this.f4594b.get() == 0) {
            E(0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarAlpha(float f3) {
    }

    private void setToolBarChildVisibility(int i9) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarScale(float f3) {
    }

    private void setToolbarSearchIconAlpha(float f3) {
    }

    public static int u(View view, int i9, int i10) {
        view.measure(i9, i10);
        return view.getMeasuredWidth();
    }

    public static void v(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setRenderEffect(null);
    }

    public static void w(View view, float f3) {
        ViewGroup viewGroup;
        int childCount;
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            view.setAlpha(f3);
            return;
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if (childAt != null && childAt.getVisibility() == 0) {
                childAt.setAlpha(f3);
            }
        }
    }

    public static boolean z(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof ImageView) {
            return (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true;
        }
        return view.getVisibility() != 8;
    }

    public final void A() {
        o2.a aVar;
        SearchBarBackgroundView searchBarBackgroundView = this.f4601g;
        boolean z10 = this.f4609k0;
        boolean z11 = this.r0;
        int i9 = this.f4615q0;
        boolean z12 = true;
        if (searchBarBackgroundView.f4666b0 != z10 || searchBarBackgroundView.d0 != z11 || searchBarBackgroundView.f4667c0 != i9) {
            searchBarBackgroundView.f4666b0 = z10;
            ColorDrawable colorDrawable = searchBarBackgroundView.f4672g;
            if (!z10) {
                colorDrawable.setColor(searchBarBackgroundView.Q);
                o2.a aVar2 = searchBarBackgroundView.f4675h0;
                if (aVar2 != null) {
                    aVar2.setCallback(null);
                    searchBarBackgroundView.f4675h0 = null;
                }
            }
            searchBarBackgroundView.d0 = z11;
            o2.a aVar3 = searchBarBackgroundView.f4675h0;
            if (aVar3 != null) {
                aVar3.h(z11 || a8.e.F(searchBarBackgroundView.getContext()));
            }
            searchBarBackgroundView.f4667c0 = i9;
            if (searchBarBackgroundView.f4666b0) {
                colorDrawable.setColor(i9);
                searchBarBackgroundView.j();
            }
        }
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            boolean z13 = this.f4609k0;
            boolean z14 = this.r0;
            int i10 = this.f4615q0;
            if (searchBarFunctionButton.f4704u != z13 || searchBarFunctionButton.A != z14 || searchBarFunctionButton.f4705v != i10) {
                searchBarFunctionButton.f4704u = z13;
                if (!z13 && (aVar = searchBarFunctionButton.f4708z) != null) {
                    aVar.setCallback(null);
                    searchBarFunctionButton.f4708z = null;
                }
                searchBarFunctionButton.A = z14;
                o2.a aVar4 = searchBarFunctionButton.f4708z;
                if (aVar4 != null) {
                    if (!z14 && !a8.e.F(searchBarFunctionButton.getContext())) {
                        z12 = false;
                    }
                    aVar4.h(z12);
                }
                searchBarFunctionButton.f4705v = i10;
                if (searchBarFunctionButton.b() && searchBarFunctionButton.f4701r == 0) {
                    searchBarFunctionButton.d.setColor(searchBarFunctionButton.f4705v);
                    searchBarFunctionButton.c();
                }
            }
        }
        y();
    }

    public final void B(View view, float f3) {
        if (view != null && q()) {
            float f10 = f3 * 30.0f;
            view.setRenderEffect(RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.DECAL));
        }
    }

    public final void C() {
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setTouchAnimationEnable(this.O);
        }
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setTouchAnimationEnable(this.O);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setTouchAnimationEnable(this.O);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setTouchAnimationEnable(this.O);
        }
    }

    public final void D(float f3) {
        SearchBarFunctionButton searchBarFunctionButton;
        SearchBarFunctionButton searchBarFunctionButton2;
        SearchBarBackgroundView searchBarBackgroundView = this.f4601g;
        if (com.coui.appcompat.g.f()) {
            float fMax = Math.max(0.0f, Math.min(f3, 1.0f));
            if (this.f4606i0) {
                fMax = fMax > 0.4f ? (fMax - 0.4f) / 0.6f : 0.0f;
            }
            if ((this.f4614p0 && this.f4610l0 != 0) || (this.f4610l0 == 1 && com.coui.appcompat.g.f3614p)) {
                x(this.f4605i, fMax);
                if (this.M == 0 && (searchBarFunctionButton2 = this.f4603h) != null) {
                    x(searchBarFunctionButton2, fMax);
                }
                x(this.f4607j, fMax);
                x(this.f4613p, fMax);
                x(searchBarBackgroundView, fMax);
                return;
            }
            SearchBarIconButton searchBarIconButton = this.f4605i;
            boolean z10 = com.coui.appcompat.e.f3513a;
            hg.c.R(searchBarIconButton, 0);
            SearchBarFunctionButton searchBarFunctionButton3 = this.f4603h;
            if (searchBarFunctionButton3 != null) {
                hg.c.R(searchBarFunctionButton3, 0);
            }
            hg.c.R(this.f4607j, 0);
            hg.c.R(this.f4613p, 0);
            hg.c.R(searchBarBackgroundView, 0);
            e9.a.X(this.f4605i, 5, fMax);
            if (this.M == 0 && (searchBarFunctionButton = this.f4603h) != null) {
                e9.a.X(searchBarFunctionButton, 5, fMax);
            }
            e9.a.X(this.f4607j, 5, fMax);
            e9.a.X(this.f4613p, 5, fMax);
            e9.a.X(searchBarBackgroundView, 5, fMax);
        }
    }

    public final void E(float f3) {
        com.coui.appcompat.h hVarC;
        com.coui.appcompat.h hVarC2;
        com.coui.appcompat.h hVarC3;
        com.coui.appcompat.h hVarC4;
        COUIMaterialStrokeEffect$StrokeEffectType cOUIMaterialStrokeEffect$StrokeEffectType;
        COUIMaterialStrokeEffect$StrokeEffectType cOUIMaterialStrokeEffect$StrokeEffectType2;
        if (this.f4609k0) {
            return;
        }
        Context context = getContext();
        if (s()) {
            hVarC = com.coui.appcompat.e.c(context, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.f4616r));
            int i9 = hVarC.f3622a;
            if (i9 == 2) {
                cOUIMaterialStrokeEffect$StrokeEffectType = COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT_BASE_2;
            } else {
                cOUIMaterialStrokeEffect$StrokeEffectType = i9 == 1 ? COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT_BASE_1 : COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT;
            }
            hVarC3 = com.coui.appcompat.e.c(context, cOUIMaterialStrokeEffect$StrokeEffectType);
            hVarC4 = com.coui.appcompat.e.c(context, ToolbarMaterialEffectResolver.getCircleStrokeEffectType(this.f4616r));
            int i10 = hVarC4.f3622a;
            if (i10 == 2) {
                cOUIMaterialStrokeEffect$StrokeEffectType2 = COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT_BASE_2;
            } else {
                cOUIMaterialStrokeEffect$StrokeEffectType2 = i10 == 1 ? COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT_BASE_1 : COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT;
            }
            hVarC2 = com.coui.appcompat.e.c(context, cOUIMaterialStrokeEffect$StrokeEffectType2);
        } else {
            hVarC = null;
            hVarC2 = null;
            hVarC3 = null;
            hVarC4 = null;
        }
        F(this.f4601g, f3, hVarC3, hVarC);
        if (o()) {
            F(this.f4603h, f3, hVarC3, hVarC);
        }
        F(this.f4607j, f3, hVarC2, hVarC4);
        F(this.f4613p, f3, hVarC2, hVarC4);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    public final void F(View view, float f3, com.coui.appcompat.h hVar, com.coui.appcompat.h hVar2) {
        String message;
        String message2;
        if (view == null) {
            e2.a.c("COUISearchBar", "updateMaterial view is null");
            return;
        }
        float fMax = Math.max(0.0f, Math.min(f3, 1.0f));
        if (q()) {
            Context context = view.getContext();
            COUIMaterialBlurEffect$BlurEffectType type = ToolbarMaterialEffectResolver.getBlurEffectType(this.f4616r);
            boolean z10 = com.coui.appcompat.e.f3513a;
            kotlin.jvm.internal.j.g(context, "context");
            kotlin.jvm.internal.j.g(type, "type");
            ArgbEvaluator argbEvaluator = com.coui.appcompat.d.f3449a;
            com.coui.appcompat.b endParams = com.coui.appcompat.j.b(context, type);
            Context context2 = view.getContext();
            COUIMaterialBlurEffect$BlurEffectType type2 = COUIMaterialBlurEffect$BlurEffectType.TYPE_SEARCH_BAR_NO_MATERIAL;
            kotlin.jvm.internal.j.g(context2, "context");
            kotlin.jvm.internal.j.g(type2, "type");
            com.coui.appcompat.b startParams = com.coui.appcompat.j.b(context2, type2);
            kotlin.jvm.internal.j.g(startParams, "startParams");
            kotlin.jvm.internal.j.g(endParams, "endParams");
            if (com.coui.appcompat.j.e()) {
                Context context3 = view.getContext();
                if (fMax == 0.0f) {
                    kotlin.jvm.internal.j.d(context3);
                    if (com.coui.appcompat.j.f(context3, startParams)) {
                        com.coui.appcompat.e.d(null, view);
                    } else {
                        if (fMax == 1.0f) {
                            kotlin.jvm.internal.j.d(context3);
                            if (com.coui.appcompat.j.f(context3, endParams)) {
                                com.coui.appcompat.e.d(null, view);
                            }
                        }
                        kotlin.jvm.internal.j.d(context3);
                        float f10 = endParams.f3181a;
                        float f11 = startParams.f3181a;
                        float fA = androidx.view.e.a(f10, f11, fMax, f11);
                        ArgbEvaluator argbEvaluator2 = com.coui.appcompat.d.f3449a;
                        Object objEvaluate = argbEvaluator2.evaluate(fMax, Integer.valueOf(Color.parseColor(startParams.f3308e)), Integer.valueOf(Color.parseColor(endParams.f3308e)));
                        kotlin.jvm.internal.j.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) objEvaluate).intValue();
                        Object objEvaluate2 = argbEvaluator2.evaluate(fMax, Integer.valueOf(Color.parseColor(startParams.f3310g)), Integer.valueOf(Color.parseColor(endParams.f3310g)));
                        kotlin.jvm.internal.j.e(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        com.coui.appcompat.j.g(view, fA, iIntValue, endParams.f3182b, ((Integer) objEvaluate2).intValue(), endParams.c);
                    }
                } else {
                    if (fMax == 1.0f) {
                        kotlin.jvm.internal.j.d(context3);
                        if (com.coui.appcompat.j.f(context3, endParams)) {
                            com.coui.appcompat.e.d(null, view);
                        }
                    }
                    kotlin.jvm.internal.j.d(context3);
                    float f12 = endParams.f3181a;
                    float f13 = startParams.f3181a;
                    float fA2 = androidx.view.e.a(f12, f13, fMax, f13);
                    ArgbEvaluator argbEvaluator3 = com.coui.appcompat.d.f3449a;
                    Object objEvaluate3 = argbEvaluator3.evaluate(fMax, Integer.valueOf(Color.parseColor(startParams.f3308e)), Integer.valueOf(Color.parseColor(endParams.f3308e)));
                    kotlin.jvm.internal.j.e(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) objEvaluate3).intValue();
                    Object objEvaluate4 = argbEvaluator3.evaluate(fMax, Integer.valueOf(Color.parseColor(startParams.f3310g)), Integer.valueOf(Color.parseColor(endParams.f3310g)));
                    kotlin.jvm.internal.j.e(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                    com.coui.appcompat.j.g(view, fA2, iIntValue2, endParams.f3182b, ((Integer) objEvaluate4).intValue(), endParams.c);
                }
            } else if (com.coui.appcompat.e.f3513a) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
            }
        }
        if (!s() || hVar == null || hVar2 == null) {
            return;
        }
        boolean z11 = com.coui.appcompat.e.f3513a;
        boolean zE = com.coui.appcompat.j.e();
        boolean z12 = com.coui.appcompat.e.f3513a;
        if (!zE) {
            if (z12) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
                return;
            }
            return;
        }
        if (com.coui.appcompat.j.e()) {
            Context context4 = view.getContext();
            float f14 = hVar2.f3623b;
            float f15 = hVar.f3623b;
            float f16 = ((f14 - f15) * fMax) + f15;
            kotlin.jvm.internal.j.d(context4);
            float fA3 = hVar.a(context4);
            float fA4 = ((hVar2.a(context4) - fA3) * fMax) + fA3;
            float f17 = (0.0f * fMax) + 0.0f;
            float f18 = hVar2.d;
            float f19 = hVar.d;
            float fA5 = androidx.view.e.a(f18, f19, fMax, f19);
            float f20 = hVar2.f3624e;
            float f21 = hVar.f3624e;
            float fA6 = androidx.view.e.a(f20, f21, fMax, f21);
            float f22 = hVar2.f3625f;
            float f23 = hVar.f3625f;
            float fA7 = androidx.view.e.a(f22, f23, fMax, f23);
            Context context5 = view.getContext();
            kotlin.jvm.internal.j.f(context5, "getContext(...)");
            float fA8 = hVar.a(context5);
            int i9 = hVar.f3622a;
            OplusMaterialEdgeParams oplusMaterialEdgeParams = new OplusMaterialEdgeParams(i9, fA8, f15, 0.0f);
            OplusMaterialShadowParams oplusMaterialShadowParams = new OplusMaterialShadowParams(i9, f23, f19, f21);
            oplusMaterialEdgeParams.setType(i9);
            oplusMaterialEdgeParams.setLineAlpha(f16);
            oplusMaterialEdgeParams.setLineWidth(fA4);
            oplusMaterialEdgeParams.setLineAngle(f17);
            oplusMaterialShadowParams.setType(i9);
            oplusMaterialShadowParams.setFadeInAlpha(fA5);
            oplusMaterialShadowParams.setFadeOutAlpha(fA6);
            oplusMaterialShadowParams.setFadeWidthScale(fA7);
            try {
                OplusMaterialUtil.setEdgeParams(view, oplusMaterialEdgeParams);
                OplusMaterialUtil.setShadowParams(view, oplusMaterialShadowParams);
            } catch (NoClassDefFoundError e3) {
                if (!z12 || (message2 = e3.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message2);
            } catch (NoSuchMethodError e10) {
                if (!z12 || (message = e10.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message);
            }
        }
    }

    public final void G() {
        SearchBarBackgroundView searchBarBackgroundView = this.f4601g;
        if (searchBarBackgroundView != null) {
            searchBarBackgroundView.setTouchAnimationEnable(this.O);
        }
    }

    public TextView getFunctionalButton() {
        return this.f4603h;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        return this.f4601g.getHintAnimationLayout();
    }

    public View getInnerPrimaryButton() {
        return this.f4601g.getInnerPrimaryButton();
    }

    public View getInnerSecondaryButton() {
        return this.f4601g.getInnerSecondaryButton();
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.H;
    }

    public View getNavigationView() {
        return this.f4605i;
    }

    public View getOuterPrimaryButton() {
        return this.f4607j;
    }

    public View getOuterSecondaryButton() {
        return this.f4613p;
    }

    public View getQuickDeleteButton() {
        return this.f4601g.getQuickDeleteButton();
    }

    public EditText getSearchEditText() {
        return this.f4601g.getSearchEditText();
    }

    public int getSearchState() {
        return this.f4594b.get();
    }

    @Deprecated
    public float getSearchViewAnimateHeightPercent() {
        return 1.0f;
    }

    public final void i() {
        String message;
        String message2;
        String message3;
        String message4;
        SearchBarBackgroundView view = this.f4601g;
        if (this.V && this.W && this.f4593a0) {
            C();
            if (view != null) {
                view.setRenderEffect(null);
            }
            float f3 = this.f4595b0;
            if (f3 >= 500.0f) {
                l();
            } else if (f3 < 500.0f) {
                m();
                SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
                if (searchBarFunctionButton != null) {
                    searchBarFunctionButton.setScaleX(0.0f);
                    this.f4603h.setScaleY(0.0f);
                }
                boolean z10 = com.coui.appcompat.e.f3513a;
                kotlin.jvm.internal.j.g(view, "view");
                boolean zE = com.coui.appcompat.j.e();
                boolean z11 = com.coui.appcompat.e.f3513a;
                if (zE) {
                    try {
                        OplusMaterialUtil.setMetaBallParams(view, (OplusMaterialMetaBallParams) null);
                    } catch (NoClassDefFoundError e3) {
                        if (z11 && (message2 = e3.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message2);
                        }
                    } catch (NoSuchMethodError e10) {
                        if (z11 && (message = e10.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message);
                        }
                    }
                } else if (z11) {
                    Log.w("COUIMaterialEffect", "Material version check failed!");
                }
                if (this.f4599f == null) {
                    this.f4599f = new ArraySet();
                }
                this.f4599f.clear();
                this.f4599f.add(view);
                ArraySet views = this.f4599f;
                kotlin.jvm.internal.j.g(views, "views");
                boolean zE2 = com.coui.appcompat.j.e();
                boolean z12 = com.coui.appcompat.e.f3513a;
                if (zE2) {
                    try {
                        OplusMaterialUtil.setMetaBallChain(views);
                    } catch (NoClassDefFoundError e11) {
                        if (z12 && (message4 = e11.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message4);
                        }
                    } catch (NoSuchMethodError e12) {
                        if (z12 && (message3 = e12.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message3);
                        }
                    }
                } else if (z12) {
                    Log.w("COUIMaterialEffect", "Material version check failed!");
                }
            }
            view.f4679j0 = false;
            view.V = -1;
            view.W = -1;
            view.f4664a0 = -1;
            View searchEditOrAnimationLayout = view.getSearchEditOrAnimationLayout();
            if (searchEditOrAnimationLayout != null) {
                searchEditOrAnimationLayout.setClipBounds(null);
            }
            view.requestLayout();
            if (SearchBarBackgroundView.k(view.f4691z)) {
                view.f4691z.setTranslationX(0.0f);
            }
            if (SearchBarBackgroundView.k(view.A)) {
                view.A.setTranslationX(0.0f);
            }
        }
    }

    public final void k() {
        SearchBarBackgroundView searchBarBackgroundView = this.f4601g;
        if (searchBarBackgroundView != null) {
            searchBarBackgroundView.setMaterialEffectType(this.f4616r);
        }
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setMaterialEffectType(this.f4616r);
        }
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setMaterialEffectType(this.f4616r);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setMaterialEffectType(this.f4616r);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setMaterialEffectType(this.f4616r);
        }
    }

    public final void l() {
        int i9 = this.M;
        if (i9 == 0) {
            if (z(this.f4607j)) {
                v(this.f4607j);
            }
            if (z(this.f4613p)) {
                v(this.f4613p);
            }
            if (o()) {
                v(this.f4603h);
                ColorStateList functionalButtonBaseTextColor = getFunctionalButtonBaseTextColor();
                if (functionalButtonBaseTextColor != null) {
                    this.f4603h.setTextColor(functionalButtonBaseTextColor);
                }
            }
            setOuterButtonVisibility(8);
            return;
        }
        if (i9 == 1) {
            this.f4601g.setDividerAlpha(1.0f);
            if (o()) {
                v(this.f4603h);
                ColorStateList functionalButtonBaseTextColor2 = getFunctionalButtonBaseTextColor();
                if (functionalButtonBaseTextColor2 == null) {
                    return;
                }
                this.f4603h.setTextColor(functionalButtonBaseTextColor2);
            }
        }
    }

    public final void m() {
        int i9 = this.M;
        if (i9 == 0) {
            if (z(this.f4607j)) {
                v(this.f4607j);
            }
            if (z(this.f4613p)) {
                v(this.f4613p);
            }
        } else if (i9 == 1) {
            this.f4601g.setDividerAlpha(0.0f);
        }
        if (o()) {
            v(this.f4603h);
            ColorStateList functionalButtonBaseTextColor = getFunctionalButtonBaseTextColor();
            if (functionalButtonBaseTextColor != null) {
                this.f4603h.setTextColor(functionalButtonBaseTextColor);
            }
            this.f4603h.setVisibility(8);
        }
        requestLayout();
    }

    public final ImageView n(Drawable drawable, int i9) {
        ImageView imageView = new ImageView(getContext());
        v6.a.c0(imageView, i9);
        this.f4601g.addView(imageView);
        return imageView;
    }

    public final boolean o() {
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton == null) {
            return false;
        }
        return (searchBarFunctionButton.getVisibility() == 8 && this.N) ? false : true;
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
        com.coui.appcompat.g.a(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean z10 = this.y0 != configuration.orientation;
        boolean z11 = (this.f4626z0 == configuration.screenWidthDp && this.A0 == configuration.smallestScreenWidthDp) ? false : true;
        if (z10 || z11) {
            this.P.m();
            this.S.m();
            this.T.m();
            this.U.m();
            this.R.m();
        }
        this.y0 = configuration.orientation;
        this.f4626z0 = configuration.screenWidthDp;
        this.A0 = configuration.smallestScreenWidthDp;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.coui.appcompat.g.h(this);
    }

    @Override // com.coui.appcompat.k
    public final CharSequence onDump() {
        return toString();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f4601g.getSearchEditText().getImportantForAccessibility() == 1) {
            return;
        }
        String string = "";
        if (!TextUtils.isEmpty(this.K)) {
            string = "" + this.K;
        }
        if (this.f4601g.getHintLayoutMayBeNull() != null && this.f4601g.getHintLayoutMayBeNull().getCurrentHintTextView() != null) {
            StringBuilder sbU = androidx.view.e.u(string, ",");
            sbU.append(this.L);
            sbU.append((Object) this.f4601g.getHintLayoutMayBeNull().getCurrentHintTextView().getText());
            string = sbU.toString();
        }
        accessibilityNodeInfo.setContentDescription(string);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int right;
        int iWidth;
        int measuredWidth;
        int internalPaddingStart;
        if (this.S.f9042i || this.T.f9042i || this.U.f9042i || this.P.f9042i || this.Q.f9042i || this.R.f9042i) {
            return;
        }
        if (this.M == 1 && z(this.f4605i)) {
            int iH = h(0, getMeasuredHeight(), this.f4605i.getMeasuredHeight());
            if (r()) {
                int measuredWidth2 = getMeasuredWidth() - getInternalPaddingEnd();
                SearchBarIconButton searchBarIconButton = this.f4605i;
                searchBarIconButton.layout(measuredWidth2 - searchBarIconButton.getMeasuredWidth(), iH, measuredWidth2, this.f4605i.getMeasuredHeight() + iH);
            } else {
                int internalPaddingStart2 = getInternalPaddingStart();
                SearchBarIconButton searchBarIconButton2 = this.f4605i;
                searchBarIconButton2.layout(internalPaddingStart2, iH, searchBarIconButton2.getMeasuredWidth() + internalPaddingStart2, this.f4605i.getMeasuredHeight() + iH);
            }
        }
        int measuredHeight = getMeasuredHeight();
        Rect rect = this.f4592a;
        int iH2 = h(0, measuredHeight, rect.height());
        int iHeight = rect.height() + iH2;
        if (r()) {
            if (z(this.f4605i)) {
                measuredWidth = this.f4605i.getLeft();
                internalPaddingStart = this.f4622w;
            } else {
                measuredWidth = getMeasuredWidth();
                internalPaddingStart = getInternalPaddingStart();
            }
            iWidth = measuredWidth - internalPaddingStart;
            right = iWidth - rect.width();
        } else {
            right = z(this.f4605i) ? this.f4605i.getRight() + this.f4622w : getInternalPaddingStart();
            iWidth = rect.width() + right;
        }
        rect.set(right, iH2, iWidth, iHeight);
        this.f4601g.layout(right, iH2, iWidth, iHeight);
        int i13 = this.M;
        if (i13 == 0) {
            int internalPaddingEnd = r() ? getInternalPaddingEnd() : getMeasuredWidth() - getInternalPaddingEnd();
            if (z(this.f4603h)) {
                int iH3 = h(rect.top, rect.height(), this.f4603h.getMeasuredHeight());
                if (r()) {
                    SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
                    searchBarFunctionButton.layout(internalPaddingEnd, iH3, searchBarFunctionButton.getMeasuredWidth() + internalPaddingEnd, this.f4603h.getMeasuredHeight() + iH3);
                } else {
                    SearchBarFunctionButton searchBarFunctionButton2 = this.f4603h;
                    searchBarFunctionButton2.layout(internalPaddingEnd - searchBarFunctionButton2.getMeasuredWidth(), iH3, internalPaddingEnd, this.f4603h.getMeasuredHeight() + iH3);
                }
            }
            if (getOuterButtonCount() == 1) {
                t();
            }
        } else if (i13 == 1) {
            t();
        }
        float f3 = 0;
        this.f4601g.f4674h.set(f3, f3, rect.right - rect.left, rect.bottom - rect.top);
        boolean z11 = this.f4606i0;
        AtomicInteger atomicInteger = this.f4594b;
        if (!z11) {
            D(1.0f);
        } else if (z11 && atomicInteger.get() == 0) {
            D(0.0f);
        }
        if (this.f4608j0 && atomicInteger.get() == 0) {
            E(0.0f);
        }
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        boolean z11 = true;
        if (i9 == 1) {
            this.m0 = z10;
            setStrokeEffectEnable(s());
            return;
        }
        if (i9 == 2) {
            this.f4611n0 = z10;
            setBlurEffectEnable(q());
            return;
        }
        if (i9 == 4) {
            this.f4612o0 = z10;
            if ((!z10 || this.f4610l0 == 0) && (this.f4610l0 != 1 || !com.coui.appcompat.g.f3614p)) {
                z11 = false;
            }
            setSpotlightEffectEnable(z11);
            return;
        }
        if (i9 == 8) {
            this.f4614p0 = z10;
            if (this.f4606i0 && this.f4594b.get() == 0) {
                D(0.0f);
            } else {
                D(1.0f);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int measuredWidth;
        setMeasuredDimension(View.MeasureSpec.getSize(i9), View.MeasureSpec.getSize(i10));
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.f4617s = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), b3.d.f(getContext()))) {
            this.f4617s = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), b3.d.f(getContext()))) {
            this.f4617s = 2;
        }
        int measuredWidth2 = (getMeasuredWidth() - getInternalPaddingStart()) - getInternalPaddingEnd();
        if (z(this.f4605i) && this.M == 1) {
            measuredWidth2 = (measuredWidth2 - u(this.f4605i, View.MeasureSpec.makeMeasureSpec(this.B, 1073741824), View.MeasureSpec.makeMeasureSpec(this.B, 1073741824))) - this.f4622w;
        }
        int outerButtonCount = getOuterButtonCount();
        if (this.M == 1 || outerButtonCount == 1) {
            if (z(this.f4607j)) {
                measuredWidth2 = (measuredWidth2 - u(this.f4607j, View.MeasureSpec.makeMeasureSpec(this.A, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824))) - this.C;
            }
            if (z(this.f4613p)) {
                measuredWidth2 = (measuredWidth2 - u(this.f4613p, View.MeasureSpec.makeMeasureSpec(this.A, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824))) - this.C;
            }
        }
        if (z(this.f4603h)) {
            u(this.f4603h, View.MeasureSpec.makeMeasureSpec(this.D, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        }
        int i11 = this.M;
        Rect rect = this.f4592a;
        if (i11 != 0) {
            if (i11 == 1) {
                int iMax = (int) Float.max(this.F, this.f4624y);
                if (rect != null) {
                    rect.set(0, 0, measuredWidth2, iMax);
                }
                u(this.f4601g, View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f4624y, 1073741824));
                return;
            }
            return;
        }
        int internalPaddingEnd = !o() ? getInternalPaddingEnd() : this.f4603h.getMeasuredWidth() + this.E + getInternalPaddingEnd();
        if (this.f4594b.get() == 1 || this.P.f9042i || this.R.f9042i) {
            measuredWidth = (getMeasuredWidth() - getInternalPaddingStart()) - internalPaddingEnd;
            this.d0 = measuredWidth;
        } else {
            measuredWidth = measuredWidth2;
        }
        this.f4598e0 = measuredWidth2;
        int iMax2 = (int) Float.max(this.F, this.f4624y);
        if (rect != null) {
            rect.set(0, 0, measuredWidth, iMax2);
        }
        u(this.f4601g, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f4624y, 1073741824));
    }

    public final void p() {
        if (this.N) {
            e2.a.d("COUISearchBar", "mHideFunctionalButton is true");
            return;
        }
        SearchBarFunctionButton searchBarFunctionButton = new SearchBarFunctionButton(getContext());
        this.f4603h = searchBarFunctionButton;
        searchBarFunctionButton.setMaxLines(1);
        this.f4603h.setEllipsize(TextUtils.TruncateAt.END);
        this.f4603h.setTextAppearance(getContext(), R$style.couiTextAppearanceButton);
        this.f4603h.setText(R$string.coui_search_view_cancel);
        SearchBarFunctionButton searchBarFunctionButton2 = this.f4603h;
        Resources resources = getResources();
        int i9 = R$color.coui_searchview_cancel_button_color;
        Resources.Theme theme = getContext().getTheme();
        ThreadLocal threadLocal = m.f13107a;
        searchBarFunctionButton2.setTextColor(t.i.a(resources, i9, theme));
        this.t0 = this.f4603h.getTextColors();
        this.f4603h.setClickable(true);
        this.f4603h.setFocusable(true);
        this.f4603h.setAlpha(0.0f);
        this.f4603h.setVisibility(8);
        this.f4603h.setTextSize(0, v2.a.c(this.f4603h.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
        addView(this.f4603h);
        this.f4601g.x = this.f4603h;
    }

    public final boolean q() {
        return (this.f4611n0 && this.f4610l0 != 0) || this.f4610l0 == 1;
    }

    public final boolean r() {
        WeakHashMap weakHashMap = t0.f1408a;
        return f0.d(this) == 1;
    }

    public final boolean s() {
        return (this.m0 && this.f4610l0 != 0) || this.f4610l0 == 1;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            searchBarFunctionButton.setEnabled(z10);
        }
        this.f4601g.setEnabled(z10);
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.setEnabled(z10);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.setEnabled(z10);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.setEnabled(z10);
        }
    }

    @Deprecated
    public void setExtraActivateMarginTop(int i9) {
    }

    public void setFunctionalButtonText(String str) {
        if (o()) {
            this.f4603h.setText(str);
        }
    }

    public void setHideFunctionalButton(boolean z10) {
        if (this.N != z10) {
            this.N = z10;
            if (z10) {
                this.f4603h.setVisibility(8);
            } else {
                if (this.f4603h == null) {
                    p();
                }
                this.f4603h.setVisibility(0);
            }
            requestLayout();
        }
    }

    public void setInnerPrimaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i9 = this.I;
        if (intrinsicWidth > i9) {
            drawable = H(drawable, (int) (i9 * getResources().getDisplayMetrics().density), (int) (this.J * getResources().getDisplayMetrics().density));
        }
        if (this.f4601g.getInnerPrimaryButton() == null) {
            this.f4601g.setInnerPrimaryButton(n(drawable, this.f4625z / 2));
        }
        if (this.f4601g.getInnerPrimaryButton() != null) {
            j(this.f4601g.getInnerPrimaryButton(), drawable, this.f4625z);
        }
    }

    public void setInnerSecondaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i9 = this.I;
        if (intrinsicWidth > i9) {
            drawable = H(drawable, (int) (i9 * getResources().getDisplayMetrics().density), (int) (this.J * getResources().getDisplayMetrics().density));
        }
        if (this.f4601g.getInnerSecondaryButton() == null) {
            this.f4601g.setInnerSecondaryButton(n(drawable, this.f4625z / 2));
        }
        if (this.f4601g.getInnerSecondaryButton() != null) {
            j(this.f4601g.getInnerSecondaryButton(), drawable, this.f4625z);
        }
    }

    public void setInputMethodAnimationEnabled(boolean z10) {
        this.H = z10;
    }

    public void setIsDrawableMaterialEffect(boolean z10) {
        if (this.f4609k0 == z10) {
            return;
        }
        this.f4609k0 = z10;
        A();
    }

    public void setMaterialEffectType(int i9) {
        if (this.f4616r == i9) {
            return;
        }
        this.f4616r = i9;
        k();
    }

    @Deprecated
    public void setMaterialForceState(int i9) {
        setUseMaterialEffectAttr(i9);
    }

    public void setNavigationViewDrawable(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i9 = this.I;
        if (intrinsicWidth > i9) {
            drawable = H(drawable, (int) (i9 * getResources().getDisplayMetrics().density), (int) (this.J * getResources().getDisplayMetrics().density));
        }
        if (this.f4605i == null) {
            SearchBarIconButton searchBarIconButton = new SearchBarIconButton(getContext(), this.f4609k0, this.r0);
            this.f4605i = searchBarIconButton;
            searchBarIconButton.setMaterialEffectType(this.f4616r);
            addView(this.f4605i);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4605i;
        if (searchBarIconButton2 != null) {
            j(searchBarIconButton2, drawable, this.A);
        }
    }

    @Deprecated
    public void setNoBlurEffect(boolean z10) {
        setIsDrawableMaterialEffect(z10);
    }

    public void setNoBlurSolidColor(int i9) {
        if (this.f4615q0 == i9) {
            return;
        }
        this.f4615q0 = i9;
        if (this.f4609k0) {
            A();
        }
    }

    public void setNoMaterialInContent(boolean z10) {
        this.f4608j0 = z10;
    }

    public void setNoShadowInNormalState(boolean z10) {
        this.f4606i0 = z10;
    }

    public void setOnAnimationListener(m2.e eVar) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f4601g.setOnClickListener(onClickListener);
    }

    public void setOnSearchBarBackgroundBoundsChangedListener(m2.f fVar) {
    }

    public void setOuterPrimaryButton(Drawable drawable) {
        if (drawable == null) {
            SearchBarIconButton searchBarIconButton = this.f4607j;
            if (searchBarIconButton != null) {
                removeView(searchBarIconButton);
                this.f4607j = null;
                return;
            }
            return;
        }
        if (this.f4607j == null) {
            SearchBarIconButton searchBarIconButton2 = new SearchBarIconButton(getContext(), this.f4609k0, this.r0);
            this.f4607j = searchBarIconButton2;
            searchBarIconButton2.setMaterialEffectType(this.f4616r);
            addView(this.f4607j);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4607j;
        if (searchBarIconButton3 != null) {
            j(searchBarIconButton3, drawable, this.A);
            y();
        }
    }

    public void setOuterSecondaryButton(Drawable drawable) {
        if (drawable == null) {
            SearchBarIconButton searchBarIconButton = this.f4613p;
            if (searchBarIconButton != null) {
                removeView(searchBarIconButton);
                this.f4613p = null;
                return;
            }
            return;
        }
        if (this.f4613p == null) {
            SearchBarIconButton searchBarIconButton2 = new SearchBarIconButton(getContext(), this.f4609k0, this.r0);
            this.f4613p = searchBarIconButton2;
            searchBarIconButton2.setMaterialEffectType(this.f4616r);
            addView(this.f4613p);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            j(searchBarIconButton3, drawable, this.A);
            y();
        }
    }

    public void setSearchAnimateType(int i9) {
        if (this.f4594b.get() == 1) {
            e2.a.a("COUISearchBar", "setSearchAnimateType to " + B0[i9] + " is not allowed in STATE_EDIT");
            return;
        }
        this.M = i9;
        this.f4601g.setSearchAnimateType(i9);
        SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
        if (searchBarFunctionButton != null) {
            if (this.M == 0) {
                this.f4601g.removeView(searchBarFunctionButton);
                removeView(this.f4603h);
                addView(this.f4603h);
            } else {
                this.f4601g.removeView(searchBarFunctionButton);
                removeView(this.f4603h);
                this.f4601g.addView(this.f4603h);
            }
            this.f4603h.setSearchAnimateType(this.M);
        }
        requestLayout();
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i9 = this.f4618t;
            this.f4618t = colorStateList.getDefaultColor();
            if (this.f4601g.getCurrentBackgroundColor() == i9) {
                this.f4601g.setCurrentBackgroundColor(this.f4618t);
            }
            this.f4600f0.setColor(this.f4618t);
            if (this.f4609k0) {
                setNoBlurSolidColor(i9);
            }
            invalidate();
        }
    }

    @Deprecated
    public void setSearchViewAnimateHeightPercent(float f3) {
    }

    public void setSearchViewIcon(Drawable drawable) {
        j(this.f4601g.getSearchIconView(), drawable, this.f4625z);
    }

    public void setStrokeEffectForceDark(boolean z10) {
        if (this.r0 == z10) {
            return;
        }
        this.r0 = z10;
        A();
    }

    public void setTouchAnimationEnabled(boolean z10) {
        this.O = z10;
        if (!z10) {
            SearchBarBackgroundView searchBarBackgroundView = this.f4601g;
            if (searchBarBackgroundView != null) {
                searchBarBackgroundView.setTouchAnimationReset(false);
                this.f4601g.setTouchAnimationEnable(false);
            }
            SearchBarFunctionButton searchBarFunctionButton = this.f4603h;
            if (searchBarFunctionButton != null) {
                searchBarFunctionButton.setTouchAnimationReset(false);
                this.f4603h.setTouchAnimationEnable(false);
            }
            SearchBarIconButton searchBarIconButton = this.f4605i;
            if (searchBarIconButton != null) {
                searchBarIconButton.setTouchAnimationReset(false);
                this.f4605i.setTouchAnimationEnable(false);
            }
            SearchBarIconButton searchBarIconButton2 = this.f4607j;
            if (searchBarIconButton2 != null) {
                searchBarIconButton2.setTouchAnimationReset(false);
                this.f4607j.setTouchAnimationEnable(false);
            }
            SearchBarIconButton searchBarIconButton3 = this.f4613p;
            if (searchBarIconButton3 != null) {
                searchBarIconButton3.setTouchAnimationReset(false);
                this.f4613p.setTouchAnimationEnable(false);
                return;
            }
            return;
        }
        g1.i iVar = this.P;
        if (iVar == null || !iVar.f9042i) {
            g1.i iVar2 = this.R;
            if (iVar2 == null || !iVar2.f9042i) {
                g1.i iVar3 = this.S;
                if (iVar3 != null && iVar3.f9042i) {
                    G();
                    return;
                }
                g1.i iVar4 = this.T;
                if (iVar4 != null && iVar4.f9042i) {
                    G();
                    return;
                }
                g1.i iVar5 = this.U;
                if (iVar5 != null && iVar5.f9042i) {
                    G();
                } else {
                    G();
                    C();
                }
            }
        }
    }

    public void setUseMaterialEffectAttr(int i9) {
        boolean zE = com.coui.appcompat.g.e();
        boolean zF = com.coui.appcompat.g.f();
        boolean zB = com.coui.appcompat.g.b(getContext());
        if (zE || !zF || !zB || this.f4610l0 == i9) {
            return;
        }
        this.f4610l0 = i9;
        setStrokeEffectEnable(s());
        setBlurEffectEnable(q());
        boolean z10 = true;
        if ((!this.f4612o0 || this.f4610l0 == 0) && (this.f4610l0 != 1 || !com.coui.appcompat.g.f3614p)) {
            z10 = false;
        }
        setSpotlightEffectEnable(z10);
        if (this.f4606i0 && this.f4594b.get() == 0) {
            D(0.0f);
        } else {
            D(1.0f);
        }
    }

    public void setUseResponsivePadding(boolean z10) {
        this.f4621v = z10;
        requestLayout();
    }

    public final void t() {
        if (!r()) {
            int right = this.f4601g.getRight() + this.C;
            if (z(this.f4607j)) {
                int iH = h(0, getMeasuredHeight(), this.f4607j.getMeasuredHeight());
                SearchBarIconButton searchBarIconButton = this.f4607j;
                searchBarIconButton.layout(right, iH, searchBarIconButton.getMeasuredWidth() + right, this.f4607j.getMeasuredHeight() + iH);
                right += this.f4607j.getMeasuredWidth() + this.C;
            }
            if (z(this.f4613p)) {
                int iH2 = h(0, getMeasuredHeight(), this.f4613p.getMeasuredHeight());
                SearchBarIconButton searchBarIconButton2 = this.f4613p;
                searchBarIconButton2.layout(right, iH2, searchBarIconButton2.getMeasuredWidth() + right, this.f4613p.getMeasuredHeight() + iH2);
                return;
            }
            return;
        }
        int left = this.f4601g.getLeft() - this.C;
        if (z(this.f4607j)) {
            int iH3 = h(0, getMeasuredHeight(), this.f4607j.getMeasuredHeight());
            SearchBarIconButton searchBarIconButton3 = this.f4607j;
            searchBarIconButton3.layout(left - searchBarIconButton3.getMeasuredWidth(), iH3, left, this.f4607j.getMeasuredHeight() + iH3);
            left -= this.f4607j.getMeasuredWidth();
        }
        if (z(this.f4613p)) {
            int i9 = left - this.C;
            int iH4 = h(0, getMeasuredHeight(), this.f4613p.getMeasuredHeight());
            SearchBarIconButton searchBarIconButton4 = this.f4613p;
            searchBarIconButton4.layout(i9 - searchBarIconButton4.getMeasuredWidth(), iH4, i9, this.f4613p.getMeasuredHeight() + iH4);
        }
    }

    public final void x(View view, float f3) {
        e9.a.X(view, 6, f3);
        int color = getResources().getColor(com.coui.appcompat.effect.R$color.coui_caustic_color_1);
        int iArgb = Color.argb((int) (Color.alpha(color) * f3), Color.red(color), Color.green(color), Color.blue(color));
        boolean z10 = com.coui.appcompat.e.f3513a;
        hg.c.R(view, iArgb);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.coui_caustic_layout_l_level2);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R$dimen.coui_caustic_layout_t_level2);
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(R$dimen.coui_caustic_layout_r_level2);
        int dimensionPixelOffset4 = getResources().getDimensionPixelOffset(R$dimen.coui_caustic_layout_b_level2);
        if (com.coui.appcompat.j.a(40, 12) && view != null) {
            OplusMaterialUtil.setOutlineCausticShadowLayout(view, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3, dimensionPixelOffset4);
        }
        com.coui.appcompat.e.f(view, getResources().getDimensionPixelOffset(R$dimen.coui_caustic_layout_sdf_level2));
    }

    public final void y() {
        SearchBarIconButton searchBarIconButton = this.f4605i;
        if (searchBarIconButton != null) {
            searchBarIconButton.b(this.f4615q0, this.f4609k0, this.r0);
        }
        SearchBarIconButton searchBarIconButton2 = this.f4607j;
        if (searchBarIconButton2 != null) {
            searchBarIconButton2.b(this.f4615q0, this.f4609k0, this.r0);
        }
        SearchBarIconButton searchBarIconButton3 = this.f4613p;
        if (searchBarIconButton3 != null) {
            searchBarIconButton3.b(this.f4615q0, this.f4609k0, this.r0);
        }
    }

    public COUISearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSearchBarStyle);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0642  */
    /* JADX WARN: Code duplicated, block: B:103:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:106:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x0435  */
    /* JADX WARN: Code duplicated, block: B:70:0x0441  */
    /* JADX WARN: Code duplicated, block: B:72:0x046c  */
    /* JADX WARN: Code duplicated, block: B:73:0x046f  */
    /* JADX WARN: Code duplicated, block: B:75:0x048c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0491  */
    /* JADX WARN: Code duplicated, block: B:81:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:84:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x04de  */
    /* JADX WARN: Code duplicated, block: B:88:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0587  */
    /* JADX WARN: Code duplicated, block: B:94:0x0594  */
    /* JADX WARN: Code duplicated, block: B:97:0x05a1  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v7 */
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
    public COUISearchBar(Context context, AttributeSet attributeSet, int i9) {
        SearchBarBackgroundView searchBarBackgroundView;
        TypedArray typedArrayObtainStyledAttributes;
        int i10;
        int i11;
        int i12;
        Drawable drawableA;
        int intrinsicWidth;
        int i13;
        ?? r12;
        ImageView imageView;
        int i14;
        int i15;
        g1.i iVar;
        g1.i iVar2;
        g1.i iVar3;
        g1.i iVar4;
        g1.i iVar5;
        Bitmap.Config config;
        ColorStateList colorStateList;
        COUIHintAnimationLayout cOUIHintAnimationLayout;
        int dimensionPixelSize;
        COUIHintAnimationLayout cOUIHintAnimationLayout2;
        int i16 = a8.e.F(context) ? com.support.toolbar.R$style.Widget_COUI_COUISearchBar_Dark : com.support.toolbar.R$style.Widget_COUI_COUISearchBar;
        super(context, attributeSet, i9, i16);
        this.f4592a = new Rect();
        this.f4594b = new AtomicInteger(0);
        androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h();
        androidx.dynamicanimation.animation.h hVar2 = new androidx.dynamicanimation.animation.h();
        androidx.dynamicanimation.animation.h hVar3 = new androidx.dynamicanimation.animation.h();
        g1.j jVar = new g1.j();
        androidx.dynamicanimation.animation.h hVar4 = new androidx.dynamicanimation.animation.h();
        g1.j jVar2 = new g1.j();
        androidx.dynamicanimation.animation.h hVar5 = new androidx.dynamicanimation.animation.h();
        androidx.dynamicanimation.animation.h hVar6 = new androidx.dynamicanimation.animation.h();
        this.c = hVar6;
        g1.j jVar3 = new g1.j();
        g1.j jVar4 = new g1.j();
        g1.j jVar5 = new g1.j();
        this.d = jVar5;
        this.f4597e = new g1.j();
        this.f4616r = 0;
        this.f4617s = 0;
        this.f4621v = true;
        this.G = 0;
        this.H = true;
        this.M = 0;
        this.N = false;
        this.O = true;
        this.V = true;
        this.W = true;
        this.f4593a0 = true;
        this.f4595b0 = 0.0f;
        this.f4596c0 = 0;
        this.f4606i0 = false;
        this.f4608j0 = false;
        this.f4609k0 = false;
        this.f4610l0 = -1;
        this.m0 = false;
        this.f4611n0 = false;
        this.f4612o0 = false;
        this.f4614p0 = false;
        this.f4615q0 = 0;
        this.f4623x0 = 0.0f;
        this.y0 = 0;
        this.f4626z0 = -1;
        this.A0 = -1;
        getContext();
        sd.a aVar = new sd.a();
        if (!com.coui.appcompat.g.e()) {
            n2.b bVar = new n2.b();
            bVar.f11781a = 0.5f;
            bVar.f11782b = 0.3f;
            bVar.c = 0.2f;
            bVar.d = 0.5f;
            bVar.f11783e = 0.2f;
            bVar.f11784f = 0.5f;
            bVar.f11785g = 0.001f;
            bVar.f11786h = 0.001f;
            bVar.f11787i = 0.001f;
            aVar.c = bVar;
            n2.e eVar = new n2.e();
            eVar.f11795a = 0.8f;
            eVar.f11796b = 0.8f;
            eVar.c = 0.2f;
            eVar.d = 0.55f;
            eVar.f11797e = 0.3f;
            eVar.f11798f = 0.4f;
            eVar.f11799g = 0.001f;
            eVar.f11800h = 0.001f;
            eVar.f11801i = 0.001f;
            aVar.f13068b = eVar;
            n2.h hVar7 = new n2.h();
            hVar7.f11809a = 0.5f;
            hVar7.f11810b = 0.8f;
            hVar7.c = 0.25f;
            hVar7.d = 0.5f;
            hVar7.f11811e = 0.001f;
            hVar7.f11812f = 0.001f;
            hVar7.f11813g = 0.001f;
            aVar.f13067a = hVar7;
            n2.j jVar6 = new n2.j();
            jVar6.f11819a = 0.5f;
            jVar6.f11820b = 0.5f;
            jVar6.c = 0.25f;
            jVar6.d = 0.5f;
            jVar6.f11821e = 0.001f;
            jVar6.f11822f = 0.001f;
            jVar6.f11823g = 0.001f;
        } else {
            n2.c cVar = new n2.c();
            cVar.f11788a = 0.5f;
            cVar.f11789b = 0.5f;
            cVar.c = 0.0f;
            cVar.d = 0.3f;
            cVar.f11790e = 0.0f;
            cVar.f11791f = 0.3f;
            cVar.f11792g = 0.001f;
            cVar.f11793h = 0.001f;
            cVar.f11794i = 0.001f;
            aVar.c = cVar;
            n2.f fVar = new n2.f();
            fVar.f11802a = 0.5f;
            fVar.f11803b = 0.5f;
            fVar.c = 0.0f;
            fVar.d = 0.3f;
            fVar.f11804e = 0.0f;
            fVar.f11805f = 0.3f;
            fVar.f11806g = 0.001f;
            fVar.f11807h = 0.001f;
            fVar.f11808i = 0.001f;
            aVar.f13068b = fVar;
            n2.i iVar6 = new n2.i();
            iVar6.f11814a = 0.5f;
            iVar6.f11815b = 0.5f;
            iVar6.c = 0.2f;
            iVar6.d = 0.45f;
            iVar6.f11816e = 0.001f;
            iVar6.f11817f = 0.001f;
            iVar6.f11818g = 0.001f;
            aVar.f13067a = iVar6;
            n2.k kVar = new n2.k();
            kVar.f11824a = 0.5f;
            kVar.f11825b = 0.5f;
            kVar.c = 0.2f;
            kVar.d = 0.45f;
            kVar.f11826e = 0.001f;
            kVar.f11827f = 0.001f;
            kVar.f11828g = 0.001f;
        }
        this.f4620u0 = aVar;
        this.f4602g0 = (n2.g) aVar.f13067a;
        this.f4604h0 = (n2.d) this.f4620u0.f13068b;
        SearchBarBackgroundView searchBarBackgroundView2 = new SearchBarBackgroundView(getContext());
        this.f4601g = searchBarBackgroundView2;
        addView(searchBarBackgroundView2);
        int[] iArr = R$styleable.COUISearchBar;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i9, i16);
        int i17 = R$styleable.COUISearchBar_couiHideFunctionalButton;
        this.N = typedArrayObtainStyledAttributes2.getBoolean(i17, false);
        typedArrayObtainStyledAttributes2.recycle();
        p();
        if (attributeSet != null) {
            this.G = attributeSet.getStyleAttribute();
        }
        if (this.G == 0) {
            this.G = i9;
        }
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.F = context.getResources().getDimensionPixelSize(com.support.toolbar.R$dimen.coui_search_view_collapsed_min_height);
        context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_height);
        this.f4624y = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_normal_background_height);
        this.f4625z = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_inner_search_icon_size);
        this.A = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_outer_button_width);
        this.B = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_navigation_button_width);
        this.C = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_outer_button_gap_between_background);
        this.D = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_functional_button_max_width);
        this.E = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_functional_button_start_gap);
        this.f4623x0 = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_functional_button_offset_distance);
        Resources resources = context.getResources();
        int i18 = com.support.toolbar.R$dimen.coui_search_view_icon_size;
        this.I = resources.getDimensionPixelSize(i18);
        this.J = context.getResources().getDimensionPixelSize(i18);
        this.f4622w = context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_navigation_button_end_gap);
        this.x = new int[]{context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_responsive_horizontal_padding_compat), context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_responsive_horizontal_padding_medium), context.getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_responsive_horizontal_padding_expanded)};
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, iArr, i9, i16);
        int i19 = R$styleable.COUISearchBar_functionalButtonText;
        if (typedArrayObtainStyledAttributes3.hasValue(i19) && o()) {
            this.f4603h.setText(typedArrayObtainStyledAttributes3.getString(i19));
        }
        int i20 = R$styleable.COUISearchBar_functionalButtonTextColor;
        if (typedArrayObtainStyledAttributes3.hasValue(i20) && o()) {
            ColorStateList colorStateList2 = typedArrayObtainStyledAttributes3.getColorStateList(i20);
            this.f4603h.setTextColor(colorStateList2);
            this.t0 = colorStateList2;
        }
        this.f4609k0 = typedArrayObtainStyledAttributes3.getBoolean(R$styleable.COUISearchBar_couiSearchBarNoBlurEffect, false);
        this.r0 = typedArrayObtainStyledAttributes3.getBoolean(R$styleable.COUISearchBar_couiSearchBarStrokeEffectForceDark, false);
        int i21 = R$styleable.COUISearchBar_supportMaterialType;
        if (typedArrayObtainStyledAttributes3.hasValue(i21)) {
            this.f4616r = typedArrayObtainStyledAttributes3.getInteger(i21, 0);
            k();
        }
        if (this.f4616r == 1) {
            this.f4615q0 = typedArrayObtainStyledAttributes3.getColor(R$styleable.COUISearchBar_couiSearchBarNoBlurSolidColor, 654311423);
        } else {
            if (com.coui.appcompat.g.f()) {
                this.f4615q0 = typedArrayObtainStyledAttributes3.getColor(R$styleable.COUISearchBar_couiSearchBarNoBlurSolidColor, a8.e.F(getContext()) ? -13421773 : -986896);
            } else {
                int i22 = R$styleable.COUISearchBar_couiSearchBarNoBlurSolidColor;
                Resources resources2 = getContext().getResources();
                int i23 = R$color.coui_search_view_selector_color_normal;
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = m.f13107a;
                this.f4615q0 = typedArrayObtainStyledAttributes3.getColor(i22, t.i.a(resources2, i23, theme));
            }
            typedArrayObtainStyledAttributes3.recycle();
            searchBarBackgroundView = this.f4601g;
            searchBarBackgroundView.getClass();
            searchBarBackgroundView.R = context.getResources().getDimensionPixelSize(i18);
            searchBarBackgroundView.S = context.getResources().getDimensionPixelSize(i18);
            TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr, i9, i16);
            searchBarBackgroundView.K = typedArrayObtainStyledAttributes4.getBoolean(i17, false);
            typedArrayObtainStyledAttributes4.recycle();
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, i16);
            i10 = R$styleable.COUISearchBar_inputTextSize;
            if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, 0);
                searchBarBackgroundView.f4688v.setTextSize(0, dimensionPixelSize);
                cOUIHintAnimationLayout2 = searchBarBackgroundView.f4689w;
                if (cOUIHintAnimationLayout2 != null) {
                    cOUIHintAnimationLayout2.setTextSize(dimensionPixelSize);
                }
            }
            i11 = R$styleable.COUISearchBar_inputTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                searchBarBackgroundView.f4688v.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i11));
            }
            i12 = R$styleable.COUISearchBar_normalHintColor;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i12);
                searchBarBackgroundView.U = colorStateList;
                searchBarBackgroundView.f4688v.setHintTextColor(colorStateList);
                cOUIHintAnimationLayout = searchBarBackgroundView.f4689w;
                if (cOUIHintAnimationLayout != null) {
                    cOUIHintAnimationLayout.setHintTextColor(colorStateList);
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(i19) && !searchBarBackgroundView.K) {
                searchBarBackgroundView.x.setText(typedArrayObtainStyledAttributes.getString(i19));
            }
            if (typedArrayObtainStyledAttributes.hasValue(i20) && !searchBarBackgroundView.K) {
                searchBarBackgroundView.x.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i20));
            }
            Resources resources3 = searchBarBackgroundView.getContext().getResources();
            int i24 = R$drawable.coui_search_view_icon;
            Resources.Theme theme2 = searchBarBackgroundView.getContext().getTheme();
            ThreadLocal threadLocal2 = m.f13107a;
            drawableA = t.h.a(resources3, i24, theme2);
            int i25 = R$styleable.COUISearchBar_couiSearchIcon;
            drawableA = typedArrayObtainStyledAttributes.hasValue(i25) ? typedArrayObtainStyledAttributes.getDrawable(i25) : drawableA;
            intrinsicWidth = drawableA.getIntrinsicWidth();
            i13 = searchBarBackgroundView.R;
            if (intrinsicWidth > i13) {
                int i26 = (int) (i13 * searchBarBackgroundView.getResources().getDisplayMetrics().density);
                int i27 = (int) (searchBarBackgroundView.S * searchBarBackgroundView.getResources().getDisplayMetrics().density);
                int intrinsicWidth2 = drawableA.getIntrinsicWidth();
                int intrinsicHeight = drawableA.getIntrinsicHeight();
                if (drawableA.getOpacity() != -1) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth2, intrinsicHeight, config);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                r12 = 0;
                drawableA.setBounds(0, 0, intrinsicWidth2, intrinsicHeight);
                drawableA.draw(canvas);
                drawableA = new BitmapDrawable(Bitmap.createScaledBitmap(bitmapCreateBitmap, i26, i27, true));
            } else {
                r12 = 0;
            }
            if (searchBarBackgroundView.f4690y == null) {
                ImageView imageViewB = searchBarBackgroundView.b(drawableA, r12, r12, r12);
                searchBarBackgroundView.f4690y = imageViewB;
                imageViewB.setId(R$id.animated_search_icon);
                searchBarBackgroundView.f4690y.setImportantForAccessibility(2);
            }
            imageView = searchBarBackgroundView.f4690y;
            i14 = searchBarBackgroundView.F;
            if (imageView != null) {
                imageView.setImageDrawable(drawableA);
                imageView.setClickable(true);
                int intrinsicWidth3 = (i14 - drawableA.getIntrinsicWidth()) / 2;
                imageView.setPadding(intrinsicWidth3, 0, intrinsicWidth3, 0);
            }
            i15 = R$styleable.COUISearchBar_searchHint;
            if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                searchBarBackgroundView.f4688v.setHint(typedArrayObtainStyledAttributes.getString(i15));
            }
            searchBarBackgroundView.J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUISearchBar_couiSearchClearSelector, R$drawable.ic_edit_text_delete_search_view);
            typedArrayObtainStyledAttributes.recycle();
            if (com.coui.appcompat.g.f()) {
                this.f4618t = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.f4616r);
            } else {
                this.f4618t = t.i.a(getContext().getResources(), R$color.coui_search_view_selector_color_normal, getContext().getTheme());
            }
            this.f4601g.setButtonDividerColor(a8.e.v(com.support.appcompat.R$attr.couiColorDivider, getContext()));
            this.f4601g.setCurrentBackgroundColor(this.f4618t);
            this.K = getResources().getString(R$string.coui_search_edit_box_description);
            this.L = getResources().getString(R$string.support_abc_searchview_description_search);
            this.f4600f0 = new ColorDrawable(this.f4618t);
            A();
            jVar3.b(this.f4602g0.a());
            jVar3.a(this.f4602g0.b());
            this.v0 = this.f4602g0.c();
            this.w0 = this.f4602g0.f();
            jVar.b(this.f4602g0.g());
            jVar.a(this.f4602g0.h());
            jVar2.b(this.f4602g0.i());
            jVar2.a(this.f4602g0.j());
            iVar = this.S;
            if (iVar != null) {
                iVar.h(this.f4602g0.d());
            }
            iVar2 = this.T;
            if (iVar2 != null) {
                iVar2.h(this.f4602g0.k());
            }
            iVar3 = this.U;
            if (iVar3 != null) {
                iVar3.h(this.f4602g0.e());
            }
            g1.i iVar7 = new g1.i(hVar);
            this.S = iVar7;
            iVar7.h(this.f4602g0.d());
            g1.i iVar8 = this.S;
            iVar8.x = jVar3;
            final int i28 = 0;
            iVar8.b(new g1.g(this) { // from class: m2.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11523b;

                {
                    this.f11523b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar8, float f3, float f10) {
                    switch (i28) {
                        case 0:
                            float f11 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar = this.f11523b;
                            if (cOUISearchBar.M == 0) {
                                if (cOUISearchBar.f4606i0) {
                                    cOUISearchBar.D(f11);
                                }
                                if (cOUISearchBar.f4608j0) {
                                    cOUISearchBar.E(f11);
                                }
                            }
                            SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                            float f12 = cOUISearchBar.f4598e0;
                            float f13 = cOUISearchBar.d0;
                            searchBarBackgroundView3.f4679j0 = true;
                            float f14 = (f13 - f12) * f11;
                            boolean zE = searchBarBackgroundView3.e();
                            RectF rectF = searchBarBackgroundView3.f4674h;
                            if (zE) {
                                rectF.left = (rectF.right - f12) - f14;
                            } else {
                                rectF.right = rectF.left + f12 + f14;
                            }
                            int i29 = searchBarBackgroundView3.V;
                            if (i29 > 0) {
                                int i30 = (int) (i29 + f14);
                                View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                                if (searchEditOrAnimationLayout != null && i30 > 0) {
                                    searchBarBackgroundView3.f4664a0 = i30;
                                    int i31 = searchBarBackgroundView3.W;
                                    if (i31 <= 0 || Math.abs(i30 - i31) >= 30) {
                                        int i32 = searchBarBackgroundView3.V;
                                        if (i32 > 0) {
                                            searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i32, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                            searchEditOrAnimationLayout.getMeasuredWidth();
                                            searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                        }
                                    } else {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                    }
                                    int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                    int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                    if (measuredWidth > 0 && measuredHeight > 0) {
                                        boolean zE2 = searchBarBackgroundView3.e();
                                        Rect rect = searchBarBackgroundView3.f4668e;
                                        if (zE2) {
                                            rect.set(measuredWidth - i30, 0, measuredWidth, measuredHeight);
                                        } else {
                                            rect.set(0, 0, i30, measuredHeight);
                                        }
                                        searchEditOrAnimationLayout.setClipBounds(rect);
                                    }
                                }
                            }
                            if (searchBarBackgroundView3.e()) {
                                float width = searchBarBackgroundView3.getWidth() - rectF.width();
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                    searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                    if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                        searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                    }
                                } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                ImageView imageView2 = searchBarBackgroundView3.A;
                                imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                ImageView imageView3 = searchBarBackgroundView3.f4691z;
                                imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                            }
                            searchBarBackgroundView3.invalidate();
                            break;
                        case 1:
                            COUISearchBar.b(this.f11523b, f3);
                            break;
                        case 2:
                            COUISearchBar.d(this.f11523b, f3);
                            break;
                        case 3:
                            COUISearchBar.c(this.f11523b, f3);
                            break;
                        default:
                            float f15 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar2 = this.f11523b;
                            float f16 = cOUISearchBar2.w0;
                            float f17 = 1.0f - f15;
                            float fA = androidx.view.e.a(1.0f, f16, f17, f16);
                            if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                                cOUISearchBar2.f4607j.setAlpha(f17);
                                cOUISearchBar2.f4607j.setScaleX(fA);
                                cOUISearchBar2.f4607j.setScaleY(fA);
                                cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                                cOUISearchBar2.f4613p.setAlpha(f17);
                                cOUISearchBar2.f4613p.setScaleX(fA);
                                cOUISearchBar2.f4613p.setScaleY(fA);
                                cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            break;
                    }
                }
            });
            this.S.a(new g1.f(this) { // from class: m2.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11525b;

                {
                    this.f11525b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                    switch (i28) {
                        case 0:
                            COUISearchBar cOUISearchBar = this.f11525b;
                            cOUISearchBar.f4595b0 = f3;
                            cOUISearchBar.V = true;
                            cOUISearchBar.i();
                            break;
                        case 1:
                            COUISearchBar.e(this.f11525b);
                            break;
                        case 2:
                            COUISearchBar.a(this.f11525b);
                            break;
                        case 3:
                            COUISearchBar cOUISearchBar2 = this.f11525b;
                            cOUISearchBar2.W = true;
                            cOUISearchBar2.i();
                            break;
                        default:
                            COUISearchBar cOUISearchBar3 = this.f11525b;
                            cOUISearchBar3.f4593a0 = true;
                            cOUISearchBar3.i();
                            break;
                    }
                }
            });
            g1.i iVar9 = new g1.i(hVar3);
            this.T = iVar9;
            iVar9.h(this.f4602g0.k());
            g1.i iVar10 = this.T;
            iVar10.x = jVar;
            final int i29 = 3;
            iVar10.b(new g1.g(this) { // from class: m2.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11523b;

                {
                    this.f11523b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar8, float f3, float f10) {
                    switch (i29) {
                        case 0:
                            float f11 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar = this.f11523b;
                            if (cOUISearchBar.M == 0) {
                                if (cOUISearchBar.f4606i0) {
                                    cOUISearchBar.D(f11);
                                }
                                if (cOUISearchBar.f4608j0) {
                                    cOUISearchBar.E(f11);
                                }
                            }
                            SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                            float f12 = cOUISearchBar.f4598e0;
                            float f13 = cOUISearchBar.d0;
                            searchBarBackgroundView3.f4679j0 = true;
                            float f14 = (f13 - f12) * f11;
                            boolean zE = searchBarBackgroundView3.e();
                            RectF rectF = searchBarBackgroundView3.f4674h;
                            if (zE) {
                                rectF.left = (rectF.right - f12) - f14;
                            } else {
                                rectF.right = rectF.left + f12 + f14;
                            }
                            int i210 = searchBarBackgroundView3.V;
                            if (i210 > 0) {
                                int i30 = (int) (i210 + f14);
                                View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                                if (searchEditOrAnimationLayout != null && i30 > 0) {
                                    searchBarBackgroundView3.f4664a0 = i30;
                                    int i31 = searchBarBackgroundView3.W;
                                    if (i31 <= 0 || Math.abs(i30 - i31) >= 30) {
                                        int i32 = searchBarBackgroundView3.V;
                                        if (i32 > 0) {
                                            searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i32, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                            searchEditOrAnimationLayout.getMeasuredWidth();
                                            searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                        }
                                    } else {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                    }
                                    int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                    int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                    if (measuredWidth > 0 && measuredHeight > 0) {
                                        boolean zE2 = searchBarBackgroundView3.e();
                                        Rect rect = searchBarBackgroundView3.f4668e;
                                        if (zE2) {
                                            rect.set(measuredWidth - i30, 0, measuredWidth, measuredHeight);
                                        } else {
                                            rect.set(0, 0, i30, measuredHeight);
                                        }
                                        searchEditOrAnimationLayout.setClipBounds(rect);
                                    }
                                }
                            }
                            if (searchBarBackgroundView3.e()) {
                                float width = searchBarBackgroundView3.getWidth() - rectF.width();
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                    searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                    if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                        searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                    }
                                } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                ImageView imageView2 = searchBarBackgroundView3.A;
                                imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                ImageView imageView3 = searchBarBackgroundView3.f4691z;
                                imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                            }
                            searchBarBackgroundView3.invalidate();
                            break;
                        case 1:
                            COUISearchBar.b(this.f11523b, f3);
                            break;
                        case 2:
                            COUISearchBar.d(this.f11523b, f3);
                            break;
                        case 3:
                            COUISearchBar.c(this.f11523b, f3);
                            break;
                        default:
                            float f15 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar2 = this.f11523b;
                            float f16 = cOUISearchBar2.w0;
                            float f17 = 1.0f - f15;
                            float fA = androidx.view.e.a(1.0f, f16, f17, f16);
                            if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                                cOUISearchBar2.f4607j.setAlpha(f17);
                                cOUISearchBar2.f4607j.setScaleX(fA);
                                cOUISearchBar2.f4607j.setScaleY(fA);
                                cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                                cOUISearchBar2.f4613p.setAlpha(f17);
                                cOUISearchBar2.f4613p.setScaleX(fA);
                                cOUISearchBar2.f4613p.setScaleY(fA);
                                cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            break;
                    }
                }
            });
            this.T.a(new g1.f(this) { // from class: m2.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11525b;

                {
                    this.f11525b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                    switch (i29) {
                        case 0:
                            COUISearchBar cOUISearchBar = this.f11525b;
                            cOUISearchBar.f4595b0 = f3;
                            cOUISearchBar.V = true;
                            cOUISearchBar.i();
                            break;
                        case 1:
                            COUISearchBar.e(this.f11525b);
                            break;
                        case 2:
                            COUISearchBar.a(this.f11525b);
                            break;
                        case 3:
                            COUISearchBar cOUISearchBar2 = this.f11525b;
                            cOUISearchBar2.W = true;
                            cOUISearchBar2.i();
                            break;
                        default:
                            COUISearchBar cOUISearchBar3 = this.f11525b;
                            cOUISearchBar3.f4593a0 = true;
                            cOUISearchBar3.i();
                            break;
                    }
                }
            });
            g1.i iVar11 = new g1.i(hVar4);
            this.U = iVar11;
            iVar11.h(this.f4602g0.e());
            g1.i iVar12 = this.U;
            iVar12.x = jVar2;
            final int i30 = 4;
            iVar12.b(new g1.g(this) { // from class: m2.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11523b;

                {
                    this.f11523b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar8, float f3, float f10) {
                    switch (i30) {
                        case 0:
                            float f11 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar = this.f11523b;
                            if (cOUISearchBar.M == 0) {
                                if (cOUISearchBar.f4606i0) {
                                    cOUISearchBar.D(f11);
                                }
                                if (cOUISearchBar.f4608j0) {
                                    cOUISearchBar.E(f11);
                                }
                            }
                            SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                            float f12 = cOUISearchBar.f4598e0;
                            float f13 = cOUISearchBar.d0;
                            searchBarBackgroundView3.f4679j0 = true;
                            float f14 = (f13 - f12) * f11;
                            boolean zE = searchBarBackgroundView3.e();
                            RectF rectF = searchBarBackgroundView3.f4674h;
                            if (zE) {
                                rectF.left = (rectF.right - f12) - f14;
                            } else {
                                rectF.right = rectF.left + f12 + f14;
                            }
                            int i210 = searchBarBackgroundView3.V;
                            if (i210 > 0) {
                                int i31 = (int) (i210 + f14);
                                View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                                if (searchEditOrAnimationLayout != null && i31 > 0) {
                                    searchBarBackgroundView3.f4664a0 = i31;
                                    int i32 = searchBarBackgroundView3.W;
                                    if (i32 <= 0 || Math.abs(i31 - i32) >= 30) {
                                        int i33 = searchBarBackgroundView3.V;
                                        if (i33 > 0) {
                                            searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i33, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                            searchEditOrAnimationLayout.getMeasuredWidth();
                                            searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                        }
                                    } else {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                    }
                                    int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                    int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                    if (measuredWidth > 0 && measuredHeight > 0) {
                                        boolean zE2 = searchBarBackgroundView3.e();
                                        Rect rect = searchBarBackgroundView3.f4668e;
                                        if (zE2) {
                                            rect.set(measuredWidth - i31, 0, measuredWidth, measuredHeight);
                                        } else {
                                            rect.set(0, 0, i31, measuredHeight);
                                        }
                                        searchEditOrAnimationLayout.setClipBounds(rect);
                                    }
                                }
                            }
                            if (searchBarBackgroundView3.e()) {
                                float width = searchBarBackgroundView3.getWidth() - rectF.width();
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                    searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                    if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                        searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                    }
                                } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                ImageView imageView2 = searchBarBackgroundView3.A;
                                imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                ImageView imageView3 = searchBarBackgroundView3.f4691z;
                                imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                            }
                            searchBarBackgroundView3.invalidate();
                            break;
                        case 1:
                            COUISearchBar.b(this.f11523b, f3);
                            break;
                        case 2:
                            COUISearchBar.d(this.f11523b, f3);
                            break;
                        case 3:
                            COUISearchBar.c(this.f11523b, f3);
                            break;
                        default:
                            float f15 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar2 = this.f11523b;
                            float f16 = cOUISearchBar2.w0;
                            float f17 = 1.0f - f15;
                            float fA = androidx.view.e.a(1.0f, f16, f17, f16);
                            if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                                cOUISearchBar2.f4607j.setAlpha(f17);
                                cOUISearchBar2.f4607j.setScaleX(fA);
                                cOUISearchBar2.f4607j.setScaleY(fA);
                                cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                                cOUISearchBar2.f4613p.setAlpha(f17);
                                cOUISearchBar2.f4613p.setScaleX(fA);
                                cOUISearchBar2.f4613p.setScaleY(fA);
                                cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            break;
                    }
                }
            });
            this.U.a(new g1.f(this) { // from class: m2.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11525b;

                {
                    this.f11525b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                    switch (i30) {
                        case 0:
                            COUISearchBar cOUISearchBar = this.f11525b;
                            cOUISearchBar.f4595b0 = f3;
                            cOUISearchBar.V = true;
                            cOUISearchBar.i();
                            break;
                        case 1:
                            COUISearchBar.e(this.f11525b);
                            break;
                        case 2:
                            COUISearchBar.a(this.f11525b);
                            break;
                        case 3:
                            COUISearchBar cOUISearchBar2 = this.f11525b;
                            cOUISearchBar2.W = true;
                            cOUISearchBar2.i();
                            break;
                        default:
                            COUISearchBar cOUISearchBar3 = this.f11525b;
                            cOUISearchBar3.f4593a0 = true;
                            cOUISearchBar3.i();
                            break;
                    }
                }
            });
            jVar4.b(this.f4604h0.a());
            jVar4.a(this.f4604h0.b());
            this.f4604h0.d();
            iVar4 = this.R;
            if (iVar4 != null) {
                iVar4.h(this.f4604h0.g());
            }
            g1.i iVar13 = new g1.i(hVar2);
            this.R = iVar13;
            iVar13.h(this.f4604h0.g());
            g1.i iVar14 = this.R;
            iVar14.x = jVar4;
            final int i31 = 1;
            iVar14.b(new s(this, i31));
            this.R.a(new g1.f(this) { // from class: m2.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11525b;

                {
                    this.f11525b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                    switch (i31) {
                        case 0:
                            COUISearchBar cOUISearchBar = this.f11525b;
                            cOUISearchBar.f4595b0 = f3;
                            cOUISearchBar.V = true;
                            cOUISearchBar.i();
                            break;
                        case 1:
                            COUISearchBar.e(this.f11525b);
                            break;
                        case 2:
                            COUISearchBar.a(this.f11525b);
                            break;
                        case 3:
                            COUISearchBar cOUISearchBar2 = this.f11525b;
                            cOUISearchBar2.W = true;
                            cOUISearchBar2.i();
                            break;
                        default:
                            COUISearchBar cOUISearchBar3 = this.f11525b;
                            cOUISearchBar3.f4593a0 = true;
                            cOUISearchBar3.i();
                            break;
                    }
                }
            });
            g1.i iVar15 = new g1.i(hVar5);
            this.P = iVar15;
            iVar15.h(this.f4604h0.i());
            this.P.x = jVar5;
            this.Q = new g1.i(hVar6);
            float fA = this.f4604h0.a();
            g1.j jVar7 = this.d;
            jVar7.b(fA);
            jVar7.a(this.f4604h0.b());
            this.s0 = this.f4604h0.c();
            float fH = this.f4604h0.h();
            g1.j jVar8 = this.f4597e;
            jVar8.a(fH);
            jVar8.b(this.f4604h0.e());
            if (this.Q == null) {
                this.Q = new g1.i(this.c);
            }
            this.Q.h(this.f4604h0.f());
            this.Q.x = jVar8;
            this.f4604h0.d();
            iVar5 = this.P;
            if (iVar5 != null) {
                iVar5.h(this.f4604h0.i());
            }
            final int i32 = 1;
            this.Q.b(new g1.g(this) { // from class: m2.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11523b;

                {
                    this.f11523b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar8, float f3, float f10) {
                    switch (i32) {
                        case 0:
                            float f11 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar = this.f11523b;
                            if (cOUISearchBar.M == 0) {
                                if (cOUISearchBar.f4606i0) {
                                    cOUISearchBar.D(f11);
                                }
                                if (cOUISearchBar.f4608j0) {
                                    cOUISearchBar.E(f11);
                                }
                            }
                            SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                            float f12 = cOUISearchBar.f4598e0;
                            float f13 = cOUISearchBar.d0;
                            searchBarBackgroundView3.f4679j0 = true;
                            float f14 = (f13 - f12) * f11;
                            boolean zE = searchBarBackgroundView3.e();
                            RectF rectF = searchBarBackgroundView3.f4674h;
                            if (zE) {
                                rectF.left = (rectF.right - f12) - f14;
                            } else {
                                rectF.right = rectF.left + f12 + f14;
                            }
                            int i210 = searchBarBackgroundView3.V;
                            if (i210 > 0) {
                                int i33 = (int) (i210 + f14);
                                View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                                if (searchEditOrAnimationLayout != null && i33 > 0) {
                                    searchBarBackgroundView3.f4664a0 = i33;
                                    int i34 = searchBarBackgroundView3.W;
                                    if (i34 <= 0 || Math.abs(i33 - i34) >= 30) {
                                        int i35 = searchBarBackgroundView3.V;
                                        if (i35 > 0) {
                                            searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i35, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                            searchEditOrAnimationLayout.getMeasuredWidth();
                                            searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                        }
                                    } else {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                    }
                                    int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                    int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                    if (measuredWidth > 0 && measuredHeight > 0) {
                                        boolean zE2 = searchBarBackgroundView3.e();
                                        Rect rect = searchBarBackgroundView3.f4668e;
                                        if (zE2) {
                                            rect.set(measuredWidth - i33, 0, measuredWidth, measuredHeight);
                                        } else {
                                            rect.set(0, 0, i33, measuredHeight);
                                        }
                                        searchEditOrAnimationLayout.setClipBounds(rect);
                                    }
                                }
                            }
                            if (searchBarBackgroundView3.e()) {
                                float width = searchBarBackgroundView3.getWidth() - rectF.width();
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                    searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                    if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                        searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                    }
                                } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                ImageView imageView2 = searchBarBackgroundView3.A;
                                imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                ImageView imageView3 = searchBarBackgroundView3.f4691z;
                                imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                            }
                            searchBarBackgroundView3.invalidate();
                            break;
                        case 1:
                            COUISearchBar.b(this.f11523b, f3);
                            break;
                        case 2:
                            COUISearchBar.d(this.f11523b, f3);
                            break;
                        case 3:
                            COUISearchBar.c(this.f11523b, f3);
                            break;
                        default:
                            float f15 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar2 = this.f11523b;
                            float f16 = cOUISearchBar2.w0;
                            float f17 = 1.0f - f15;
                            float fA2 = androidx.view.e.a(1.0f, f16, f17, f16);
                            if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                                cOUISearchBar2.f4607j.setAlpha(f17);
                                cOUISearchBar2.f4607j.setScaleX(fA2);
                                cOUISearchBar2.f4607j.setScaleY(fA2);
                                cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                                cOUISearchBar2.f4613p.setAlpha(f17);
                                cOUISearchBar2.f4613p.setScaleX(fA2);
                                cOUISearchBar2.f4613p.setScaleY(fA2);
                                cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            break;
                    }
                }
            });
            final int i33 = 2;
            this.P.b(new g1.g(this) { // from class: m2.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11523b;

                {
                    this.f11523b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar8, float f3, float f10) {
                    switch (i33) {
                        case 0:
                            float f11 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar = this.f11523b;
                            if (cOUISearchBar.M == 0) {
                                if (cOUISearchBar.f4606i0) {
                                    cOUISearchBar.D(f11);
                                }
                                if (cOUISearchBar.f4608j0) {
                                    cOUISearchBar.E(f11);
                                }
                            }
                            SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                            float f12 = cOUISearchBar.f4598e0;
                            float f13 = cOUISearchBar.d0;
                            searchBarBackgroundView3.f4679j0 = true;
                            float f14 = (f13 - f12) * f11;
                            boolean zE = searchBarBackgroundView3.e();
                            RectF rectF = searchBarBackgroundView3.f4674h;
                            if (zE) {
                                rectF.left = (rectF.right - f12) - f14;
                            } else {
                                rectF.right = rectF.left + f12 + f14;
                            }
                            int i210 = searchBarBackgroundView3.V;
                            if (i210 > 0) {
                                int i34 = (int) (i210 + f14);
                                View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                                if (searchEditOrAnimationLayout != null && i34 > 0) {
                                    searchBarBackgroundView3.f4664a0 = i34;
                                    int i35 = searchBarBackgroundView3.W;
                                    if (i35 <= 0 || Math.abs(i34 - i35) >= 30) {
                                        int i36 = searchBarBackgroundView3.V;
                                        if (i36 > 0) {
                                            searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i36, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                            searchEditOrAnimationLayout.getMeasuredWidth();
                                            searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                        }
                                    } else {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                    }
                                    int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                    int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                    if (measuredWidth > 0 && measuredHeight > 0) {
                                        boolean zE2 = searchBarBackgroundView3.e();
                                        Rect rect = searchBarBackgroundView3.f4668e;
                                        if (zE2) {
                                            rect.set(measuredWidth - i34, 0, measuredWidth, measuredHeight);
                                        } else {
                                            rect.set(0, 0, i34, measuredHeight);
                                        }
                                        searchEditOrAnimationLayout.setClipBounds(rect);
                                    }
                                }
                            }
                            if (searchBarBackgroundView3.e()) {
                                float width = searchBarBackgroundView3.getWidth() - rectF.width();
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                    searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                    if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                        searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                    }
                                } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                ImageView imageView2 = searchBarBackgroundView3.A;
                                imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                ImageView imageView3 = searchBarBackgroundView3.f4691z;
                                imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                            }
                            searchBarBackgroundView3.invalidate();
                            break;
                        case 1:
                            COUISearchBar.b(this.f11523b, f3);
                            break;
                        case 2:
                            COUISearchBar.d(this.f11523b, f3);
                            break;
                        case 3:
                            COUISearchBar.c(this.f11523b, f3);
                            break;
                        default:
                            float f15 = f3 / 1000.0f;
                            COUISearchBar cOUISearchBar2 = this.f11523b;
                            float f16 = cOUISearchBar2.w0;
                            float f17 = 1.0f - f15;
                            float fA2 = androidx.view.e.a(1.0f, f16, f17, f16);
                            if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                                cOUISearchBar2.f4607j.setAlpha(f17);
                                cOUISearchBar2.f4607j.setScaleX(fA2);
                                cOUISearchBar2.f4607j.setScaleY(fA2);
                                cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                                cOUISearchBar2.f4613p.setAlpha(f17);
                                cOUISearchBar2.f4613p.setScaleX(fA2);
                                cOUISearchBar2.f4613p.setScaleY(fA2);
                                cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                                if (!com.coui.appcompat.g.f()) {
                                    cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                                }
                            }
                            break;
                    }
                }
            });
            this.P.a(new g1.f(this) { // from class: m2.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ COUISearchBar f11525b;

                {
                    this.f11525b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                    switch (i33) {
                        case 0:
                            COUISearchBar cOUISearchBar = this.f11525b;
                            cOUISearchBar.f4595b0 = f3;
                            cOUISearchBar.V = true;
                            cOUISearchBar.i();
                            break;
                        case 1:
                            COUISearchBar.e(this.f11525b);
                            break;
                        case 2:
                            COUISearchBar.a(this.f11525b);
                            break;
                        case 3:
                            COUISearchBar cOUISearchBar2 = this.f11525b;
                            cOUISearchBar2.W = true;
                            cOUISearchBar2.i();
                            break;
                        default:
                            COUISearchBar cOUISearchBar3 = this.f11525b;
                            cOUISearchBar3.f4593a0 = true;
                            cOUISearchBar3.i();
                            break;
                    }
                }
            });
            b3.d.i(this, 120, 120, 120, 120);
            setForceDarkAllowed(false);
        }
        typedArrayObtainStyledAttributes3.recycle();
        searchBarBackgroundView = this.f4601g;
        searchBarBackgroundView.getClass();
        searchBarBackgroundView.R = context.getResources().getDimensionPixelSize(i18);
        searchBarBackgroundView.S = context.getResources().getDimensionPixelSize(i18);
        TypedArray typedArrayObtainStyledAttributes5 = context.obtainStyledAttributes(attributeSet, iArr, i9, i16);
        searchBarBackgroundView.K = typedArrayObtainStyledAttributes5.getBoolean(i17, false);
        typedArrayObtainStyledAttributes5.recycle();
        typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, i16);
        i10 = R$styleable.COUISearchBar_inputTextSize;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, 0);
            searchBarBackgroundView.f4688v.setTextSize(0, dimensionPixelSize);
            cOUIHintAnimationLayout2 = searchBarBackgroundView.f4689w;
            if (cOUIHintAnimationLayout2 != null) {
                cOUIHintAnimationLayout2.setTextSize(dimensionPixelSize);
            }
        }
        i11 = R$styleable.COUISearchBar_inputTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            searchBarBackgroundView.f4688v.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i11));
        }
        i12 = R$styleable.COUISearchBar_normalHintColor;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i12);
            searchBarBackgroundView.U = colorStateList;
            searchBarBackgroundView.f4688v.setHintTextColor(colorStateList);
            cOUIHintAnimationLayout = searchBarBackgroundView.f4689w;
            if (cOUIHintAnimationLayout != null) {
                cOUIHintAnimationLayout.setHintTextColor(colorStateList);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            searchBarBackgroundView.x.setText(typedArrayObtainStyledAttributes.getString(i19));
        }
        if (typedArrayObtainStyledAttributes.hasValue(i20)) {
            searchBarBackgroundView.x.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i20));
        }
        Resources resources4 = searchBarBackgroundView.getContext().getResources();
        int i210 = R$drawable.coui_search_view_icon;
        Resources.Theme theme3 = searchBarBackgroundView.getContext().getTheme();
        ThreadLocal threadLocal3 = m.f13107a;
        drawableA = t.h.a(resources4, i210, theme3);
        int i211 = R$styleable.COUISearchBar_couiSearchIcon;
        if (typedArrayObtainStyledAttributes.hasValue(i211)) {
        }
        intrinsicWidth = drawableA.getIntrinsicWidth();
        i13 = searchBarBackgroundView.R;
        if (intrinsicWidth > i13) {
            int i212 = (int) (i13 * searchBarBackgroundView.getResources().getDisplayMetrics().density);
            int i213 = (int) (searchBarBackgroundView.S * searchBarBackgroundView.getResources().getDisplayMetrics().density);
            int intrinsicWidth4 = drawableA.getIntrinsicWidth();
            int intrinsicHeight2 = drawableA.getIntrinsicHeight();
            if (drawableA.getOpacity() != -1) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(intrinsicWidth4, intrinsicHeight2, config);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            r12 = 0;
            drawableA.setBounds(0, 0, intrinsicWidth4, intrinsicHeight2);
            drawableA.draw(canvas2);
            drawableA = new BitmapDrawable(Bitmap.createScaledBitmap(bitmapCreateBitmap2, i212, i213, true));
        } else {
            r12 = 0;
        }
        if (searchBarBackgroundView.f4690y == null) {
            ImageView imageViewB2 = searchBarBackgroundView.b(drawableA, r12, r12, r12);
            searchBarBackgroundView.f4690y = imageViewB2;
            imageViewB2.setId(R$id.animated_search_icon);
            searchBarBackgroundView.f4690y.setImportantForAccessibility(2);
        }
        imageView = searchBarBackgroundView.f4690y;
        i14 = searchBarBackgroundView.F;
        if (imageView != null) {
            imageView.setImageDrawable(drawableA);
            imageView.setClickable(true);
            int intrinsicWidth5 = (i14 - drawableA.getIntrinsicWidth()) / 2;
            imageView.setPadding(intrinsicWidth5, 0, intrinsicWidth5, 0);
        }
        i15 = R$styleable.COUISearchBar_searchHint;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            searchBarBackgroundView.f4688v.setHint(typedArrayObtainStyledAttributes.getString(i15));
        }
        searchBarBackgroundView.J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUISearchBar_couiSearchClearSelector, R$drawable.ic_edit_text_delete_search_view);
        typedArrayObtainStyledAttributes.recycle();
        if (com.coui.appcompat.g.f()) {
            this.f4618t = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.f4616r);
        } else {
            this.f4618t = t.i.a(getContext().getResources(), R$color.coui_search_view_selector_color_normal, getContext().getTheme());
        }
        this.f4601g.setButtonDividerColor(a8.e.v(com.support.appcompat.R$attr.couiColorDivider, getContext()));
        this.f4601g.setCurrentBackgroundColor(this.f4618t);
        this.K = getResources().getString(R$string.coui_search_edit_box_description);
        this.L = getResources().getString(R$string.support_abc_searchview_description_search);
        this.f4600f0 = new ColorDrawable(this.f4618t);
        A();
        jVar3.b(this.f4602g0.a());
        jVar3.a(this.f4602g0.b());
        this.v0 = this.f4602g0.c();
        this.w0 = this.f4602g0.f();
        jVar.b(this.f4602g0.g());
        jVar.a(this.f4602g0.h());
        jVar2.b(this.f4602g0.i());
        jVar2.a(this.f4602g0.j());
        iVar = this.S;
        if (iVar != null) {
            iVar.h(this.f4602g0.d());
        }
        iVar2 = this.T;
        if (iVar2 != null) {
            iVar2.h(this.f4602g0.k());
        }
        iVar3 = this.U;
        if (iVar3 != null) {
            iVar3.h(this.f4602g0.e());
        }
        g1.i iVar16 = new g1.i(hVar);
        this.S = iVar16;
        iVar16.h(this.f4602g0.d());
        g1.i iVar17 = this.S;
        iVar17.x = jVar3;
        final int i214 = 0;
        iVar17.b(new g1.g(this) { // from class: m2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11523b;

            {
                this.f11523b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar8, float f3, float f10) {
                switch (i214) {
                    case 0:
                        float f11 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar = this.f11523b;
                        if (cOUISearchBar.M == 0) {
                            if (cOUISearchBar.f4606i0) {
                                cOUISearchBar.D(f11);
                            }
                            if (cOUISearchBar.f4608j0) {
                                cOUISearchBar.E(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                        float f12 = cOUISearchBar.f4598e0;
                        float f13 = cOUISearchBar.d0;
                        searchBarBackgroundView3.f4679j0 = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f4674h;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i215 = searchBarBackgroundView3.V;
                        if (i215 > 0) {
                            int i34 = (int) (i215 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i34 > 0) {
                                searchBarBackgroundView3.f4664a0 = i34;
                                int i35 = searchBarBackgroundView3.W;
                                if (i35 <= 0 || Math.abs(i34 - i35) >= 30) {
                                    int i36 = searchBarBackgroundView3.V;
                                    if (i36 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i36, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f4668e;
                                    if (zE2) {
                                        rect.set(measuredWidth - i34, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i34, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                            ImageView imageView2 = searchBarBackgroundView3.A;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                            ImageView imageView3 = searchBarBackgroundView3.f4691z;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(this.f11523b, f3);
                        break;
                    case 2:
                        COUISearchBar.d(this.f11523b, f3);
                        break;
                    case 3:
                        COUISearchBar.c(this.f11523b, f3);
                        break;
                    default:
                        float f15 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar2 = this.f11523b;
                        float f16 = cOUISearchBar2.w0;
                        float f17 = 1.0f - f15;
                        float fA2 = androidx.view.e.a(1.0f, f16, f17, f16);
                        if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                            cOUISearchBar2.f4607j.setAlpha(f17);
                            cOUISearchBar2.f4607j.setScaleX(fA2);
                            cOUISearchBar2.f4607j.setScaleY(fA2);
                            cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                            cOUISearchBar2.f4613p.setAlpha(f17);
                            cOUISearchBar2.f4613p.setScaleX(fA2);
                            cOUISearchBar2.f4613p.setScaleY(fA2);
                            cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        break;
                }
            }
        });
        this.S.a(new g1.f(this) { // from class: m2.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11525b;

            {
                this.f11525b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                switch (i214) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f11525b;
                        cOUISearchBar.f4595b0 = f3;
                        cOUISearchBar.V = true;
                        cOUISearchBar.i();
                        break;
                    case 1:
                        COUISearchBar.e(this.f11525b);
                        break;
                    case 2:
                        COUISearchBar.a(this.f11525b);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f11525b;
                        cOUISearchBar2.W = true;
                        cOUISearchBar2.i();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f11525b;
                        cOUISearchBar3.f4593a0 = true;
                        cOUISearchBar3.i();
                        break;
                }
            }
        });
        g1.i iVar18 = new g1.i(hVar3);
        this.T = iVar18;
        iVar18.h(this.f4602g0.k());
        g1.i iVar19 = this.T;
        iVar19.x = jVar;
        final int i215 = 3;
        iVar19.b(new g1.g(this) { // from class: m2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11523b;

            {
                this.f11523b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar8, float f3, float f10) {
                switch (i215) {
                    case 0:
                        float f11 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar = this.f11523b;
                        if (cOUISearchBar.M == 0) {
                            if (cOUISearchBar.f4606i0) {
                                cOUISearchBar.D(f11);
                            }
                            if (cOUISearchBar.f4608j0) {
                                cOUISearchBar.E(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                        float f12 = cOUISearchBar.f4598e0;
                        float f13 = cOUISearchBar.d0;
                        searchBarBackgroundView3.f4679j0 = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f4674h;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i216 = searchBarBackgroundView3.V;
                        if (i216 > 0) {
                            int i34 = (int) (i216 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i34 > 0) {
                                searchBarBackgroundView3.f4664a0 = i34;
                                int i35 = searchBarBackgroundView3.W;
                                if (i35 <= 0 || Math.abs(i34 - i35) >= 30) {
                                    int i36 = searchBarBackgroundView3.V;
                                    if (i36 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i36, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f4668e;
                                    if (zE2) {
                                        rect.set(measuredWidth - i34, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i34, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                            ImageView imageView2 = searchBarBackgroundView3.A;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                            ImageView imageView3 = searchBarBackgroundView3.f4691z;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(this.f11523b, f3);
                        break;
                    case 2:
                        COUISearchBar.d(this.f11523b, f3);
                        break;
                    case 3:
                        COUISearchBar.c(this.f11523b, f3);
                        break;
                    default:
                        float f15 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar2 = this.f11523b;
                        float f16 = cOUISearchBar2.w0;
                        float f17 = 1.0f - f15;
                        float fA2 = androidx.view.e.a(1.0f, f16, f17, f16);
                        if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                            cOUISearchBar2.f4607j.setAlpha(f17);
                            cOUISearchBar2.f4607j.setScaleX(fA2);
                            cOUISearchBar2.f4607j.setScaleY(fA2);
                            cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                            cOUISearchBar2.f4613p.setAlpha(f17);
                            cOUISearchBar2.f4613p.setScaleX(fA2);
                            cOUISearchBar2.f4613p.setScaleY(fA2);
                            cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        break;
                }
            }
        });
        this.T.a(new g1.f(this) { // from class: m2.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11525b;

            {
                this.f11525b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                switch (i215) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f11525b;
                        cOUISearchBar.f4595b0 = f3;
                        cOUISearchBar.V = true;
                        cOUISearchBar.i();
                        break;
                    case 1:
                        COUISearchBar.e(this.f11525b);
                        break;
                    case 2:
                        COUISearchBar.a(this.f11525b);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f11525b;
                        cOUISearchBar2.W = true;
                        cOUISearchBar2.i();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f11525b;
                        cOUISearchBar3.f4593a0 = true;
                        cOUISearchBar3.i();
                        break;
                }
            }
        });
        g1.i iVar110 = new g1.i(hVar4);
        this.U = iVar110;
        iVar110.h(this.f4602g0.e());
        g1.i iVar111 = this.U;
        iVar111.x = jVar2;
        final int i34 = 4;
        iVar111.b(new g1.g(this) { // from class: m2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11523b;

            {
                this.f11523b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar8, float f3, float f10) {
                switch (i34) {
                    case 0:
                        float f11 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar = this.f11523b;
                        if (cOUISearchBar.M == 0) {
                            if (cOUISearchBar.f4606i0) {
                                cOUISearchBar.D(f11);
                            }
                            if (cOUISearchBar.f4608j0) {
                                cOUISearchBar.E(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                        float f12 = cOUISearchBar.f4598e0;
                        float f13 = cOUISearchBar.d0;
                        searchBarBackgroundView3.f4679j0 = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f4674h;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i216 = searchBarBackgroundView3.V;
                        if (i216 > 0) {
                            int i35 = (int) (i216 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i35 > 0) {
                                searchBarBackgroundView3.f4664a0 = i35;
                                int i36 = searchBarBackgroundView3.W;
                                if (i36 <= 0 || Math.abs(i35 - i36) >= 30) {
                                    int i37 = searchBarBackgroundView3.V;
                                    if (i37 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i37, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f4668e;
                                    if (zE2) {
                                        rect.set(measuredWidth - i35, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i35, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                            ImageView imageView2 = searchBarBackgroundView3.A;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                            ImageView imageView3 = searchBarBackgroundView3.f4691z;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(this.f11523b, f3);
                        break;
                    case 2:
                        COUISearchBar.d(this.f11523b, f3);
                        break;
                    case 3:
                        COUISearchBar.c(this.f11523b, f3);
                        break;
                    default:
                        float f15 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar2 = this.f11523b;
                        float f16 = cOUISearchBar2.w0;
                        float f17 = 1.0f - f15;
                        float fA2 = androidx.view.e.a(1.0f, f16, f17, f16);
                        if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                            cOUISearchBar2.f4607j.setAlpha(f17);
                            cOUISearchBar2.f4607j.setScaleX(fA2);
                            cOUISearchBar2.f4607j.setScaleY(fA2);
                            cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                            cOUISearchBar2.f4613p.setAlpha(f17);
                            cOUISearchBar2.f4613p.setScaleX(fA2);
                            cOUISearchBar2.f4613p.setScaleY(fA2);
                            cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        break;
                }
            }
        });
        this.U.a(new g1.f(this) { // from class: m2.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11525b;

            {
                this.f11525b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                switch (i34) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f11525b;
                        cOUISearchBar.f4595b0 = f3;
                        cOUISearchBar.V = true;
                        cOUISearchBar.i();
                        break;
                    case 1:
                        COUISearchBar.e(this.f11525b);
                        break;
                    case 2:
                        COUISearchBar.a(this.f11525b);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f11525b;
                        cOUISearchBar2.W = true;
                        cOUISearchBar2.i();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f11525b;
                        cOUISearchBar3.f4593a0 = true;
                        cOUISearchBar3.i();
                        break;
                }
            }
        });
        jVar4.b(this.f4604h0.a());
        jVar4.a(this.f4604h0.b());
        this.f4604h0.d();
        iVar4 = this.R;
        if (iVar4 != null) {
            iVar4.h(this.f4604h0.g());
        }
        g1.i iVar112 = new g1.i(hVar2);
        this.R = iVar112;
        iVar112.h(this.f4604h0.g());
        g1.i iVar113 = this.R;
        iVar113.x = jVar4;
        final int i35 = 1;
        iVar113.b(new s(this, i35));
        this.R.a(new g1.f(this) { // from class: m2.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11525b;

            {
                this.f11525b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                switch (i35) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f11525b;
                        cOUISearchBar.f4595b0 = f3;
                        cOUISearchBar.V = true;
                        cOUISearchBar.i();
                        break;
                    case 1:
                        COUISearchBar.e(this.f11525b);
                        break;
                    case 2:
                        COUISearchBar.a(this.f11525b);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f11525b;
                        cOUISearchBar2.W = true;
                        cOUISearchBar2.i();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f11525b;
                        cOUISearchBar3.f4593a0 = true;
                        cOUISearchBar3.i();
                        break;
                }
            }
        });
        g1.i iVar114 = new g1.i(hVar5);
        this.P = iVar114;
        iVar114.h(this.f4604h0.i());
        this.P.x = jVar5;
        this.Q = new g1.i(hVar6);
        float fA2 = this.f4604h0.a();
        g1.j jVar9 = this.d;
        jVar9.b(fA2);
        jVar9.a(this.f4604h0.b());
        this.s0 = this.f4604h0.c();
        float fH2 = this.f4604h0.h();
        g1.j jVar10 = this.f4597e;
        jVar10.a(fH2);
        jVar10.b(this.f4604h0.e());
        if (this.Q == null) {
            this.Q = new g1.i(this.c);
        }
        this.Q.h(this.f4604h0.f());
        this.Q.x = jVar10;
        this.f4604h0.d();
        iVar5 = this.P;
        if (iVar5 != null) {
            iVar5.h(this.f4604h0.i());
        }
        final int i36 = 1;
        this.Q.b(new g1.g(this) { // from class: m2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11523b;

            {
                this.f11523b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar8, float f3, float f10) {
                switch (i36) {
                    case 0:
                        float f11 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar = this.f11523b;
                        if (cOUISearchBar.M == 0) {
                            if (cOUISearchBar.f4606i0) {
                                cOUISearchBar.D(f11);
                            }
                            if (cOUISearchBar.f4608j0) {
                                cOUISearchBar.E(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                        float f12 = cOUISearchBar.f4598e0;
                        float f13 = cOUISearchBar.d0;
                        searchBarBackgroundView3.f4679j0 = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f4674h;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i216 = searchBarBackgroundView3.V;
                        if (i216 > 0) {
                            int i37 = (int) (i216 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i37 > 0) {
                                searchBarBackgroundView3.f4664a0 = i37;
                                int i38 = searchBarBackgroundView3.W;
                                if (i38 <= 0 || Math.abs(i37 - i38) >= 30) {
                                    int i39 = searchBarBackgroundView3.V;
                                    if (i39 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i39, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f4668e;
                                    if (zE2) {
                                        rect.set(measuredWidth - i37, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i37, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                            ImageView imageView2 = searchBarBackgroundView3.A;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                            ImageView imageView3 = searchBarBackgroundView3.f4691z;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(this.f11523b, f3);
                        break;
                    case 2:
                        COUISearchBar.d(this.f11523b, f3);
                        break;
                    case 3:
                        COUISearchBar.c(this.f11523b, f3);
                        break;
                    default:
                        float f15 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar2 = this.f11523b;
                        float f16 = cOUISearchBar2.w0;
                        float f17 = 1.0f - f15;
                        float fA3 = androidx.view.e.a(1.0f, f16, f17, f16);
                        if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                            cOUISearchBar2.f4607j.setAlpha(f17);
                            cOUISearchBar2.f4607j.setScaleX(fA3);
                            cOUISearchBar2.f4607j.setScaleY(fA3);
                            cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                            cOUISearchBar2.f4613p.setAlpha(f17);
                            cOUISearchBar2.f4613p.setScaleX(fA3);
                            cOUISearchBar2.f4613p.setScaleY(fA3);
                            cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        break;
                }
            }
        });
        final int i37 = 2;
        this.P.b(new g1.g(this) { // from class: m2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11523b;

            {
                this.f11523b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar8, float f3, float f10) {
                switch (i37) {
                    case 0:
                        float f11 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar = this.f11523b;
                        if (cOUISearchBar.M == 0) {
                            if (cOUISearchBar.f4606i0) {
                                cOUISearchBar.D(f11);
                            }
                            if (cOUISearchBar.f4608j0) {
                                cOUISearchBar.E(f11);
                            }
                        }
                        SearchBarBackgroundView searchBarBackgroundView3 = cOUISearchBar.f4601g;
                        float f12 = cOUISearchBar.f4598e0;
                        float f13 = cOUISearchBar.d0;
                        searchBarBackgroundView3.f4679j0 = true;
                        float f14 = (f13 - f12) * f11;
                        boolean zE = searchBarBackgroundView3.e();
                        RectF rectF = searchBarBackgroundView3.f4674h;
                        if (zE) {
                            rectF.left = (rectF.right - f12) - f14;
                        } else {
                            rectF.right = rectF.left + f12 + f14;
                        }
                        int i216 = searchBarBackgroundView3.V;
                        if (i216 > 0) {
                            int i38 = (int) (i216 + f14);
                            View searchEditOrAnimationLayout = searchBarBackgroundView3.getSearchEditOrAnimationLayout();
                            if (searchEditOrAnimationLayout != null && i38 > 0) {
                                searchBarBackgroundView3.f4664a0 = i38;
                                int i39 = searchBarBackgroundView3.W;
                                if (i39 <= 0 || Math.abs(i38 - i39) >= 30) {
                                    int i310 = searchBarBackgroundView3.V;
                                    if (i310 > 0) {
                                        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i310, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                        searchEditOrAnimationLayout.getMeasuredWidth();
                                        searchBarBackgroundView3.g(searchBarBackgroundView3.V);
                                    }
                                } else {
                                    searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.W, 1073741824), View.MeasureSpec.makeMeasureSpec(searchBarBackgroundView3.E, Integer.MIN_VALUE));
                                    searchEditOrAnimationLayout.getMeasuredWidth();
                                    searchBarBackgroundView3.g(searchBarBackgroundView3.W);
                                }
                                int measuredWidth = searchEditOrAnimationLayout.getMeasuredWidth();
                                int measuredHeight = searchEditOrAnimationLayout.getMeasuredHeight();
                                if (measuredWidth > 0 && measuredHeight > 0) {
                                    boolean zE2 = searchBarBackgroundView3.e();
                                    Rect rect = searchBarBackgroundView3.f4668e;
                                    if (zE2) {
                                        rect.set(measuredWidth - i38, 0, measuredWidth, measuredHeight);
                                    } else {
                                        rect.set(0, 0, i38, measuredHeight);
                                    }
                                    searchEditOrAnimationLayout.setClipBounds(rect);
                                }
                            }
                        }
                        if (searchBarBackgroundView3.e()) {
                            float width = searchBarBackgroundView3.getWidth() - rectF.width();
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                                searchBarBackgroundView3.A.setX(searchBarBackgroundView3.D + width);
                                if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                    searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D + searchBarBackgroundView3.A.getMeasuredWidth());
                                }
                            } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(width + searchBarBackgroundView3.D);
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.A)) {
                            ImageView imageView2 = searchBarBackgroundView3.A;
                            imageView2.setX((rectF.right - searchBarBackgroundView3.D) - imageView2.getMeasuredWidth());
                            if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                                searchBarBackgroundView3.f4691z.setX(((rectF.right - searchBarBackgroundView3.D) - searchBarBackgroundView3.A.getMeasuredWidth()) - searchBarBackgroundView3.f4691z.getMeasuredWidth());
                            }
                        } else if (SearchBarBackgroundView.k(searchBarBackgroundView3.f4691z)) {
                            ImageView imageView3 = searchBarBackgroundView3.f4691z;
                            imageView3.setX((rectF.right - searchBarBackgroundView3.D) - imageView3.getMeasuredWidth());
                        }
                        searchBarBackgroundView3.invalidate();
                        break;
                    case 1:
                        COUISearchBar.b(this.f11523b, f3);
                        break;
                    case 2:
                        COUISearchBar.d(this.f11523b, f3);
                        break;
                    case 3:
                        COUISearchBar.c(this.f11523b, f3);
                        break;
                    default:
                        float f15 = f3 / 1000.0f;
                        COUISearchBar cOUISearchBar2 = this.f11523b;
                        float f16 = cOUISearchBar2.w0;
                        float f17 = 1.0f - f15;
                        float fA3 = androidx.view.e.a(1.0f, f16, f17, f16);
                        if (COUISearchBar.z(cOUISearchBar2.f4607j)) {
                            cOUISearchBar2.f4607j.setAlpha(f17);
                            cOUISearchBar2.f4607j.setScaleX(fA3);
                            cOUISearchBar2.f4607j.setScaleY(fA3);
                            cOUISearchBar2.B(cOUISearchBar2.f4607j, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4607j.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        if (COUISearchBar.z(cOUISearchBar2.f4613p)) {
                            cOUISearchBar2.f4613p.setAlpha(f17);
                            cOUISearchBar2.f4613p.setScaleX(fA3);
                            cOUISearchBar2.f4613p.setScaleY(fA3);
                            cOUISearchBar2.B(cOUISearchBar2.f4613p, f15);
                            if (!com.coui.appcompat.g.f()) {
                                cOUISearchBar2.f4613p.setTranslationX((-f15) * cOUISearchBar2.f4623x0);
                            }
                        }
                        break;
                }
            }
        });
        this.P.a(new g1.f(this) { // from class: m2.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchBar f11525b;

            {
                this.f11525b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar8, boolean z10, float f3, float f10) {
                switch (i37) {
                    case 0:
                        COUISearchBar cOUISearchBar = this.f11525b;
                        cOUISearchBar.f4595b0 = f3;
                        cOUISearchBar.V = true;
                        cOUISearchBar.i();
                        break;
                    case 1:
                        COUISearchBar.e(this.f11525b);
                        break;
                    case 2:
                        COUISearchBar.a(this.f11525b);
                        break;
                    case 3:
                        COUISearchBar cOUISearchBar2 = this.f11525b;
                        cOUISearchBar2.W = true;
                        cOUISearchBar2.i();
                        break;
                    default:
                        COUISearchBar cOUISearchBar3 = this.f11525b;
                        cOUISearchBar3.f4593a0 = true;
                        cOUISearchBar3.i();
                        break;
                }
            }
        });
        b3.d.i(this, 120, 120, 120, 120);
        setForceDarkAllowed(false);
    }
}
