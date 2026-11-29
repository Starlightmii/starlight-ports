package com.google.android.material.tabs;

import a2.d;
import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.z3;
import androidx.core.util.f;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.k;
import androidx.core.view.k0;
import androidx.core.view.m0;
import androidx.core.view.t0;
import androidx.core.view.y;
import androidx.core.widget.p;
import androidx.viewpager.widget.ViewPager;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.progressbar.o;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import l6.g;
import l6.h;
import l6.i;
import p0.e;

/* JADX INFO: loaded from: classes.dex */
@e
public class TabLayout extends HorizontalScrollView {
    public static final int V = R$style.Widget_Design_TabLayout;
    public static final f W = new f(16);
    public final int A;
    public final int B;
    public int C;
    public final int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public a L;
    public l6.c M;
    public final ArrayList N;
    public i O;
    public ValueAnimator P;
    public ViewPager Q;
    public h R;
    public l6.b S;
    public boolean T;
    public final androidx.core.util.e U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f5732b;
    public final g c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f5737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f5738j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f5739p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f5740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final PorterDuff.Mode f5742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f5743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f5744v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5745w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5746y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f5747z;

    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final /* synthetic */ int f5748r = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f5749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f5750b;
        public ImageView c;
        public View d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o5.a f5751e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f5752f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TextView f5753g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f5754h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Drawable f5755i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5756j;

        public TabView(Context context) {
            super(context);
            this.f5756j = 2;
            e(context);
            int i9 = TabLayout.this.d;
            WeakHashMap weakHashMap = t0.f1408a;
            f0.k(this, i9, TabLayout.this.f5733e, TabLayout.this.f5734f, TabLayout.this.f5735g);
            setGravity(17);
            setOrientation(!TabLayout.this.G ? 1 : 0);
            setClickable(true);
            m0.d(this, y.b(getContext(), 1002));
        }

        private o5.a getBadge() {
            return this.f5751e;
        }

        private o5.a getOrCreateBadge() {
            if (this.f5751e == null) {
                this.f5751e = new o5.a(getContext(), o5.a.f11996u, o5.a.f11995t, null);
            }
            b();
            o5.a aVar = this.f5751e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void a() {
            if (this.f5751e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.d;
                if (view != null) {
                    o5.a aVar = this.f5751e;
                    if (aVar != null) {
                        WeakReference weakReference = aVar.f12007s;
                        if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                            WeakReference weakReference2 = aVar.f12007s;
                            (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                        } else {
                            view.getOverlay().remove(aVar);
                        }
                    }
                    this.d = null;
                }
            }
        }

        public final void b() {
            b bVar;
            if (this.f5751e != null) {
                if (this.f5752f != null) {
                    a();
                    return;
                }
                ImageView imageView = this.c;
                if (imageView != null && (bVar = this.f5749a) != null && bVar.f5758a != null) {
                    if (this.d == imageView) {
                        c(imageView);
                        return;
                    }
                    a();
                    ImageView imageView2 = this.c;
                    if (this.f5751e == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    o5.a aVar = this.f5751e;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.e(imageView2, null);
                    WeakReference weakReference = aVar.f12007s;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar.f12007s;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(aVar);
                    } else {
                        imageView2.getOverlay().add(aVar);
                    }
                    this.d = imageView2;
                    return;
                }
                TextView textView = this.f5750b;
                if (textView == null || this.f5749a == null) {
                    a();
                    return;
                }
                if (this.d == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.f5750b;
                if (this.f5751e == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                o5.a aVar2 = this.f5751e;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                aVar2.setBounds(rect2);
                aVar2.e(textView2, null);
                WeakReference weakReference3 = aVar2.f12007s;
                if ((weakReference3 != null ? (FrameLayout) weakReference3.get() : null) != null) {
                    WeakReference weakReference4 = aVar2.f12007s;
                    (weakReference4 != null ? (FrameLayout) weakReference4.get() : null).setForeground(aVar2);
                } else {
                    textView2.getOverlay().add(aVar2);
                }
                this.d = textView2;
            }
        }

        public final void c(View view) {
            o5.a aVar = this.f5751e;
            if (aVar == null || view != this.d) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.e(view, null);
        }

        public final void d() {
            b bVar = this.f5749a;
            View view = bVar != null ? bVar.f5760e : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    addView(view);
                }
                this.f5752f = view;
                TextView textView = this.f5750b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f5753g = textView2;
                if (textView2 != null) {
                    this.f5756j = p.b(textView2);
                }
                this.f5754h = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view2 = this.f5752f;
                if (view2 != null) {
                    removeView(view2);
                    this.f5752f = null;
                }
                this.f5753g = null;
                this.f5754h = null;
            }
            boolean z10 = false;
            if (this.f5752f == null) {
                if (this.c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f5750b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f5750b = textView3;
                    addView(textView3);
                    this.f5756j = p.b(this.f5750b);
                }
                TextView textView4 = this.f5750b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f5736h);
                ColorStateList colorStateList = tabLayout.f5737i;
                if (colorStateList != null) {
                    this.f5750b.setTextColor(colorStateList);
                }
                f(this.f5750b, this.c);
                b();
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new c(this, imageView3));
                }
                TextView textView5 = this.f5750b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new c(this, textView5));
                }
            } else {
                TextView textView6 = this.f5753g;
                if (textView6 != null || this.f5754h != null) {
                    f(textView6, this.f5754h);
                }
            }
            if (bVar != null && !TextUtils.isEmpty(bVar.c)) {
                setContentDescription(bVar.c);
            }
            if (bVar != null) {
                TabLayout tabLayout2 = bVar.f5761f;
                if (tabLayout2 == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                int selectedTabPosition = tabLayout2.getSelectedTabPosition();
                if (selectedTabPosition != -1 && selectedTabPosition == bVar.d) {
                    z10 = true;
                }
            }
            setSelected(z10);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f5755i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f5755i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(Context context) {
            GradientDrawable gradientDrawable;
            TabLayout tabLayout = TabLayout.this;
            int i9 = tabLayout.f5745w;
            if (i9 != 0) {
                Drawable drawableS = hg.c.s(context, i9);
                this.f5755i = drawableS;
                if (drawableS != null && drawableS.isStateful()) {
                    this.f5755i.setState(getDrawableState());
                }
            } else {
                this.f5755i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable rippleDrawable = gradientDrawable2;
            if (tabLayout.f5739p != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateListA = g6.a.a(tabLayout.f5739p);
                boolean z10 = tabLayout.K;
                if (z10) {
                    gradientDrawable = gradientDrawable2;
                    gradientDrawable = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable, z10 ? null : gradientDrawable3);
            }
            WeakHashMap weakHashMap = t0.f1408a;
            e0.q(this, rippleDrawable);
            tabLayout.invalidate();
        }

        public final void f(TextView textView, ImageView imageView) {
            Drawable drawable;
            b bVar = this.f5749a;
            Drawable drawableMutate = (bVar == null || (drawable = bVar.f5758a) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                v.b.h(drawableMutate, tabLayout.f5738j);
                PorterDuff.Mode mode = tabLayout.f5742t;
                if (mode != null) {
                    v.b.i(drawableMutate, mode);
                }
            }
            b bVar2 = this.f5749a;
            CharSequence charSequence = bVar2 != null ? bVar2.f5759b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (zIsEmpty) {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                } else {
                    textView.setText(charSequence);
                    this.f5749a.getClass();
                    textView.setVisibility(0);
                    setVisibility(0);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iDpToPx = (zIsEmpty || imageView.getVisibility() != 0) ? 0 : (int) ViewUtils.dpToPx(getContext(), 8);
                if (tabLayout.G) {
                    if (iDpToPx != k.b(marginLayoutParams)) {
                        k.g(marginLayoutParams, iDpToPx);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iDpToPx != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iDpToPx;
                    k.g(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            b bVar3 = this.f5749a;
            CharSequence charSequence2 = bVar3 != null ? bVar3.c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            z3.a(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.f5750b, this.c, this.f5752f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i9 = 0; i9 < 3; i9++) {
                View view = viewArr[i9];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f5750b, this.c, this.f5752f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i9 = 0; i9 < 3; i9++) {
                View view = viewArr[i9];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public b getTab() {
            return this.f5749a;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            o5.a aVar = this.f5751e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f5751e.b()));
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) o.g(0, 1, this.f5749a.d, 1, isSelected()).f4501b);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) a0.c.f20g.f29a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i9, int i10) {
            int size = View.MeasureSpec.getSize(i9);
            int mode = View.MeasureSpec.getMode(i9);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i9 = View.MeasureSpec.makeMeasureSpec(tabLayout.x, Integer.MIN_VALUE);
            }
            super.onMeasure(i9, i10);
            if (this.f5750b != null) {
                float f3 = tabLayout.f5743u;
                int i11 = this.f5756j;
                ImageView imageView = this.c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f5750b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f3 = tabLayout.f5744v;
                    }
                } else {
                    i11 = 1;
                }
                float textSize = this.f5750b.getTextSize();
                int lineCount = this.f5750b.getLineCount();
                int iB = p.b(this.f5750b);
                if (f3 != textSize || (iB >= 0 && i11 != iB)) {
                    if (tabLayout.F == 1 && f3 > textSize && lineCount == 1) {
                        Layout layout = this.f5750b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f3 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f5750b.setTextSize(0, f3);
                    this.f5750b.setMaxLines(i11);
                    super.onMeasure(i9, i10);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f5749a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            b bVar = this.f5749a;
            TabLayout tabLayout = bVar.f5761f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.g(bVar, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f5750b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f5752f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(b bVar) {
            if (bVar != this.f5749a) {
                this.f5749a = bVar;
                d();
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f5731a;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar = (b) arrayList.get(i9);
            if (bVar != null && bVar.f5758a != null && !TextUtils.isEmpty(bVar.f5759b)) {
                if (!this.G) {
                    return 72;
                }
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i9 = this.f5746y;
        if (i9 != -1) {
            return i9;
        }
        int i10 = this.F;
        if (i10 == 0 || i10 == 2) {
            return this.A;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i9) {
        g gVar = this.c;
        int childCount = gVar.getChildCount();
        if (i9 < childCount) {
            int i10 = 0;
            while (i10 < childCount) {
                View childAt = gVar.getChildAt(i10);
                boolean z10 = true;
                childAt.setSelected(i10 == i9);
                if (i10 != i9) {
                    z10 = false;
                }
                childAt.setActivated(z10);
                i10++;
            }
        }
    }

    public final void a(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        b bVar = (b) W.b();
        if (bVar == null) {
            bVar = new b();
            bVar.d = -1;
            bVar.f5763h = -1;
        }
        bVar.f5761f = this;
        androidx.core.util.e eVar = this.U;
        TabView tabView = eVar != null ? (TabView) eVar.b() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(bVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(bVar.c)) {
            tabView.setContentDescription(bVar.f5759b);
        } else {
            tabView.setContentDescription(bVar.c);
        }
        bVar.f5762g = tabView;
        int i9 = bVar.f5763h;
        if (i9 != -1) {
            tabView.setId(i9);
        }
        CharSequence charSequence = tabItem.f5729a;
        if (charSequence != null) {
            if (TextUtils.isEmpty(bVar.c) && !TextUtils.isEmpty(charSequence)) {
                bVar.f5762g.setContentDescription(charSequence);
            }
            bVar.f5759b = charSequence;
            TabView tabView2 = bVar.f5762g;
            if (tabView2 != null) {
                tabView2.d();
            }
        }
        Drawable drawable = tabItem.f5730b;
        if (drawable != null) {
            bVar.f5758a = drawable;
            TabLayout tabLayout = bVar.f5761f;
            if (tabLayout.C == 1 || tabLayout.F == 2) {
                tabLayout.j(true);
            }
            TabView tabView3 = bVar.f5762g;
            if (tabView3 != null) {
                tabView3.d();
            }
        }
        int i10 = tabItem.c;
        if (i10 != 0) {
            bVar.f5760e = LayoutInflater.from(bVar.f5762g.getContext()).inflate(i10, (ViewGroup) bVar.f5762g, false);
            TabView tabView4 = bVar.f5762g;
            if (tabView4 != null) {
                tabView4.d();
            }
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            bVar.c = tabItem.getContentDescription();
            TabView tabView5 = bVar.f5762g;
            if (tabView5 != null) {
                tabView5.d();
            }
        }
        ArrayList arrayList = this.f5731a;
        boolean zIsEmpty = arrayList.isEmpty();
        int size = arrayList.size();
        if (bVar.f5761f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        bVar.d = size;
        arrayList.add(size, bVar);
        int size2 = arrayList.size();
        for (int i11 = size + 1; i11 < size2; i11++) {
            ((b) arrayList.get(i11)).d = i11;
        }
        TabView tabView6 = bVar.f5762g;
        tabView6.setSelected(false);
        tabView6.setActivated(false);
        int i12 = bVar.d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.F == 1 && this.C == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.c.addView(tabView6, i12, layoutParams);
        if (zIsEmpty) {
            TabLayout tabLayout2 = bVar.f5761f;
            if (tabLayout2 == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout2.g(bVar, true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        a(view);
    }

    public final void b(int i9) {
        if (i9 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.c(this)) {
                g gVar = this.c;
                int childCount = gVar.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    if (gVar.getChildAt(i10).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iD = d(0.0f, i9);
                if (scrollX != iD) {
                    e();
                    this.P.setIntValues(scrollX, iD);
                    this.P.start();
                }
                ValueAnimator valueAnimator = gVar.f11355a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    gVar.f11355a.cancel();
                }
                gVar.d(i9, this.D, true);
                return;
            }
        }
        h(i9, 0.0f, true, true);
    }

    public final void c() {
        int i9 = this.F;
        int iMax = (i9 == 0 || i9 == 2) ? Math.max(0, this.B - this.d) : 0;
        WeakHashMap weakHashMap = t0.f1408a;
        g gVar = this.c;
        f0.k(gVar, iMax, 0, 0, 0);
        int i10 = this.F;
        if (i10 == 0) {
            int i11 = this.C;
            if (i11 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i11 == 1) {
                gVar.setGravity(1);
            } else if (i11 == 2) {
            }
            gVar.setGravity(8388611);
        } else if (i10 == 1 || i10 == 2) {
            if (this.C == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            gVar.setGravity(1);
        }
        j(true);
    }

    public final int d(float f3, int i9) {
        g gVar;
        View childAt;
        int i10 = this.F;
        if ((i10 != 0 && i10 != 2) || (childAt = (gVar = this.c).getChildAt(i9)) == null) {
            return 0;
        }
        int i11 = i9 + 1;
        View childAt2 = i11 < gVar.getChildCount() ? gVar.getChildAt(i11) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i12 = (int) ((width + width2) * 0.5f * f3);
        WeakHashMap weakHashMap = t0.f1408a;
        return f0.d(this) == 0 ? left + i12 : left - i12;
    }

    public final void e() {
        if (this.P == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.P = valueAnimator;
            valueAnimator.setInterpolator(n5.a.f11831b);
            this.P.setDuration(this.D);
            this.P.addUpdateListener(new d(this, 6));
        }
    }

    public final void f() {
        g gVar = this.c;
        int childCount = gVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            TabView tabView = (TabView) gVar.getChildAt(childCount);
            gVar.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.U.a(tabView);
            }
            requestLayout();
        }
        Iterator it = this.f5731a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            it.remove();
            bVar.f5761f = null;
            bVar.f5762g = null;
            bVar.f5758a = null;
            bVar.f5763h = -1;
            bVar.f5759b = null;
            bVar.c = null;
            bVar.d = -1;
            bVar.f5760e = null;
            W.a(bVar);
        }
        this.f5732b = null;
    }

    public final void g(b bVar, boolean z10) {
        b bVar2 = this.f5732b;
        ArrayList arrayList = this.N;
        if (bVar2 == bVar) {
            if (bVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((l6.c) arrayList.get(size)).getClass();
                }
                b(bVar.d);
                return;
            }
            return;
        }
        int i9 = bVar != null ? bVar.d : -1;
        if (z10) {
            if ((bVar2 == null || bVar2.d == -1) && i9 != -1) {
                h(i9, 0.0f, true, true);
            } else {
                b(i9);
            }
            if (i9 != -1) {
                setSelectedTabView(i9);
            }
        }
        this.f5732b = bVar;
        if (bVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((l6.c) arrayList.get(size2)).getClass();
            }
        }
        if (bVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                i iVar = (i) ((l6.c) arrayList.get(size3));
                iVar.getClass();
                iVar.f11359a.setCurrentItem(bVar.d);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        b bVar = this.f5732b;
        if (bVar != null) {
            return bVar.d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f5731a.size();
    }

    public int getTabGravity() {
        return this.C;
    }

    public ColorStateList getTabIconTint() {
        return this.f5738j;
    }

    public int getTabIndicatorAnimationMode() {
        return this.J;
    }

    public int getTabIndicatorGravity() {
        return this.E;
    }

    public int getTabMaxWidth() {
        return this.x;
    }

    public int getTabMode() {
        return this.F;
    }

    public ColorStateList getTabRippleColor() {
        return this.f5739p;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f5740r;
    }

    public ColorStateList getTabTextColors() {
        return this.f5737i;
    }

    public final void h(int i9, float f3, boolean z10, boolean z11) {
        int iRound = Math.round(i9 + f3);
        if (iRound >= 0) {
            g gVar = this.c;
            if (iRound >= gVar.getChildCount()) {
                return;
            }
            if (z11) {
                ValueAnimator valueAnimator = gVar.f11355a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    gVar.f11355a.cancel();
                }
                gVar.f11356b = i9;
                gVar.c = f3;
                gVar.c(gVar.getChildAt(i9), gVar.getChildAt(gVar.f11356b + 1), gVar.c);
            }
            ValueAnimator valueAnimator2 = this.P;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.P.cancel();
            }
            scrollTo(i9 < 0 ? 0 : d(f3, i9), 0);
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void i(ViewPager viewPager, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.Q;
        if (viewPager2 != null) {
            h hVar = this.R;
            if (hVar != null && (arrayList2 = viewPager2.J) != null) {
                arrayList2.remove(hVar);
            }
            l6.b bVar = this.S;
            if (bVar != null && (arrayList = this.Q.M) != null) {
                arrayList.remove(bVar);
            }
        }
        i iVar = this.O;
        ArrayList arrayList3 = this.N;
        if (iVar != null) {
            arrayList3.remove(iVar);
            this.O = null;
        }
        if (viewPager != null) {
            this.Q = viewPager;
            if (this.R == null) {
                this.R = new h(this);
            }
            h hVar2 = this.R;
            hVar2.c = 0;
            hVar2.f11358b = 0;
            if (viewPager.J == null) {
                viewPager.J = new ArrayList();
            }
            viewPager.J.add(hVar2);
            i iVar2 = new i(viewPager);
            this.O = iVar2;
            if (!arrayList3.contains(iVar2)) {
                arrayList3.add(iVar2);
            }
            viewPager.getAdapter();
            if (this.S == null) {
                this.S = new l6.b(this);
            }
            l6.b bVar2 = this.S;
            bVar2.getClass();
            if (viewPager.M == null) {
                viewPager.M = new ArrayList();
            }
            viewPager.M.add(bVar2);
            h(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.Q = null;
            f();
        }
        this.T = z10;
    }

    public final void j(boolean z10) {
        int i9 = 0;
        while (true) {
            g gVar = this.c;
            if (i9 >= gVar.getChildCount()) {
                return;
            }
            View childAt = gVar.getChildAt(i9);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.F == 1 && this.C == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z10) {
                childAt.requestLayout();
            }
            i9++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a.O(this);
        if (this.Q == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                i((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.T) {
            setupWithViewPager(null);
            this.T = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        int i9 = 0;
        while (true) {
            g gVar = this.c;
            if (i9 >= gVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = gVar.getChildAt(i9);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f5755i) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f5755i.draw(canvas);
            }
            i9++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a0.d.o(1, getTabCount(), 1).f31a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int iRound = Math.round(ViewUtils.dpToPx(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i10 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i10) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i9);
        if (View.MeasureSpec.getMode(i9) != 0) {
            int iDpToPx = this.f5747z;
            if (iDpToPx <= 0) {
                iDpToPx = (int) (size - ViewUtils.dpToPx(getContext(), 56));
            }
            this.x = iDpToPx;
        }
        super.onMeasure(i9, i10);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i11 = this.F;
            if (i11 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        a.a.M(this, f3);
    }

    public void setInlineLabel(boolean z10) {
        if (this.G == z10) {
            return;
        }
        this.G = z10;
        int i9 = 0;
        while (true) {
            g gVar = this.c;
            if (i9 >= gVar.getChildCount()) {
                c();
                return;
            }
            View childAt = gVar.getChildAt(i9);
            if (childAt instanceof TabView) {
                TabView tabView = (TabView) childAt;
                tabView.setOrientation(!TabLayout.this.G ? 1 : 0);
                TextView textView = tabView.f5753g;
                if (textView == null && tabView.f5754h == null) {
                    tabView.f(tabView.f5750b, tabView.c);
                } else {
                    tabView.f(textView, tabView.f5754h);
                }
            }
            i9++;
        }
    }

    public void setInlineLabelResource(int i9) {
        setInlineLabel(getResources().getBoolean(i9));
    }

    @Deprecated
    public void setOnTabSelectedListener(l6.d dVar) {
        setOnTabSelectedListener((l6.c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        e();
        this.P.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f5740r != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f5740r = drawable;
            int intrinsicHeight = this.I;
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable.getIntrinsicHeight();
            }
            this.c.b(intrinsicHeight);
        }
    }

    public void setSelectedTabIndicatorColor(int i9) {
        this.f5741s = i9;
        j(false);
    }

    public void setSelectedTabIndicatorGravity(int i9) {
        if (this.E != i9) {
            this.E = i9;
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this.c);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i9) {
        this.I = i9;
        this.c.b(i9);
    }

    public void setTabGravity(int i9) {
        if (this.C != i9) {
            this.C = i9;
            c();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f5738j != colorStateList) {
            this.f5738j = colorStateList;
            ArrayList arrayList = this.f5731a;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                TabView tabView = ((b) arrayList.get(i9)).f5762g;
                if (tabView != null) {
                    tabView.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i9) {
        setTabIconTint(r.g.c(i9, getContext()));
    }

    public void setTabIndicatorAnimationMode(int i9) {
        this.J = i9;
        if (i9 == 0) {
            this.L = new a();
            return;
        }
        if (i9 == 1) {
            this.L = new l6.a(0);
        } else {
            if (i9 == 2) {
                this.L = new l6.a(1);
                return;
            }
            throw new IllegalArgumentException(i9 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.H = z10;
        int i9 = g.f11354e;
        g gVar = this.c;
        gVar.a();
        WeakHashMap weakHashMap = t0.f1408a;
        e0.k(gVar);
    }

    public void setTabMode(int i9) {
        if (i9 != this.F) {
            this.F = i9;
            c();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f5739p == colorStateList) {
            return;
        }
        this.f5739p = colorStateList;
        int i9 = 0;
        while (true) {
            g gVar = this.c;
            if (i9 >= gVar.getChildCount()) {
                return;
            }
            View childAt = gVar.getChildAt(i9);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i10 = TabView.f5748r;
                ((TabView) childAt).e(context);
            }
            i9++;
        }
    }

    public void setTabRippleColorResource(int i9) {
        setTabRippleColor(r.g.c(i9, getContext()));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f5737i != colorStateList) {
            this.f5737i = colorStateList;
            ArrayList arrayList = this.f5731a;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                TabView tabView = ((b) arrayList.get(i9)).f5762g;
                if (tabView != null) {
                    tabView.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(p0.a aVar) {
        f();
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.K == z10) {
            return;
        }
        this.K = z10;
        int i9 = 0;
        while (true) {
            g gVar = this.c;
            if (i9 >= gVar.getChildCount()) {
                return;
            }
            View childAt = gVar.getChildAt(i9);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i10 = TabView.f5748r;
                ((TabView) childAt).e(context);
            }
            i9++;
        }
    }

    public void setUnboundedRippleResource(int i9) {
        setUnboundedRipple(getResources().getBoolean(i9));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        i(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i9) {
        a(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(l6.c cVar) {
        l6.c cVar2 = this.M;
        ArrayList arrayList = this.N;
        if (cVar2 != null) {
            arrayList.remove(cVar2);
        }
        this.M = cVar;
        if (cVar == null || arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i9) {
        int i10 = V;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5731a = new ArrayList();
        this.f5740r = new GradientDrawable();
        this.f5741s = 0;
        this.x = CborTagType.MAX_VALUE;
        this.I = -1;
        this.N = new ArrayList();
        this.U = new androidx.core.util.e(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        g gVar = new g(this, context2);
        this.c = gVar;
        super.addView(gVar, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = R$styleable.TabLayout;
        int i11 = R$styleable.TabLayout_tabTextAppearance;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, iArr, i9, i10, i11);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            i6.h hVar = new i6.h();
            hVar.m(ColorStateList.valueOf(colorDrawable.getColor()));
            hVar.j(context2);
            WeakHashMap weakHashMap = t0.f1408a;
            hVar.l(k0.i(this));
            e0.q(this, hVar);
        }
        setSelectedTabIndicator(hg.c.t(context2, typedArrayObtainStyledAttributes, R$styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayObtainStyledAttributes.getColor(R$styleable.TabLayout_tabIndicatorColor, 0));
        gVar.b(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayObtainStyledAttributes.getBoolean(R$styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPadding, 0);
        this.f5735g = dimensionPixelSize;
        this.f5734f = dimensionPixelSize;
        this.f5733e = dimensionPixelSize;
        this.d = dimensionPixelSize;
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f5733e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingTop, dimensionPixelSize);
        this.f5734f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingEnd, dimensionPixelSize);
        this.f5735g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingBottom, dimensionPixelSize);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, R$style.TextAppearance_Design_Tab);
        this.f5736h = resourceId;
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R$styleable.TextAppearance);
        try {
            this.f5743u = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R$styleable.TextAppearance_android_textSize, 0);
            this.f5737i = hg.c.p(context2, typedArrayObtainStyledAttributes2, androidx.appcompat.R$styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            int i12 = R$styleable.TabLayout_tabTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                this.f5737i = hg.c.p(context2, typedArrayObtainStyledAttributes, i12);
            }
            int i13 = R$styleable.TabLayout_tabSelectedTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                this.f5737i = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayObtainStyledAttributes.getColor(i13, 0), this.f5737i.getDefaultColor()});
            }
            this.f5738j = hg.c.p(context2, typedArrayObtainStyledAttributes, R$styleable.TabLayout_tabIconTint);
            this.f5742t = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIconTintMode, -1), null);
            this.f5739p = hg.c.p(context2, typedArrayObtainStyledAttributes, R$styleable.TabLayout_tabRippleColor);
            this.D = typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f5746y = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabMinWidth, -1);
            this.f5747z = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabMaxWidth, -1);
            this.f5745w = typedArrayObtainStyledAttributes.getResourceId(R$styleable.TabLayout_tabBackground, 0);
            this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabContentStart, 0);
            this.F = typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabMode, 1);
            this.C = typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabGravity, 0);
            this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TabLayout_tabInlineLabel, false);
            this.K = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.f5744v = resources.getDimensionPixelSize(R$dimen.design_tab_text_size_2line);
            this.A = resources.getDimensionPixelSize(R$dimen.design_tab_scrollable_min_width);
            c();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    public void setSelectedTabIndicator(int i9) {
        if (i9 != 0) {
            setSelectedTabIndicator(hg.c.s(getContext(), i9));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
