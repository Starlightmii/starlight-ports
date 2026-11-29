package com.google.android.material.tabs;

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
import androidx.appcompat.widget.x3;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import e1.e;
import h0.d;
import i0.f0;
import i0.h0;
import i0.o0;
import i0.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p5.g;
import p5.i;
import w6.h;
import z6.f;

/* JADX INFO: loaded from: classes.dex */
@e
public class TabLayout extends HorizontalScrollView {
    public static final int P = R$style.Widget_Design_TabLayout;
    public static final d Q = new d(16);
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public a F;
    public z6.b G;
    public final ArrayList H;
    public f I;
    public ValueAnimator J;
    public ViewPager K;
    public i L;
    public g M;
    public boolean N;
    public final h0.c O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f4719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z6.e f4720c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f4725i;
    public ColorStateList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f4727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final PorterDuff.Mode f4729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f4730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f4731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4737v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4738w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4739x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4740y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4741z;

    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final /* synthetic */ int f4742l = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f4743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f4744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f4745c;
        public View d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d6.a f4746e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f4747f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TextView f4748g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f4749h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Drawable f4750i;
        public int j;

        public TabView(Context context) {
            super(context);
            this.j = 2;
            e(context);
            int i7 = TabLayout.this.d;
            WeakHashMap weakHashMap = o0.f6329a;
            setPaddingRelative(i7, TabLayout.this.f4721e, TabLayout.this.f4722f, TabLayout.this.f4723g);
            setGravity(17);
            setOrientation(!TabLayout.this.A ? 1 : 0);
            setClickable(true);
            h0.d(this, w.b(getContext(), 1002));
        }

        private d6.a getBadge() {
            return this.f4746e;
        }

        private d6.a getOrCreateBadge() {
            if (this.f4746e == null) {
                this.f4746e = new d6.a(getContext(), null);
            }
            b();
            d6.a aVar = this.f4746e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void a() {
            if (this.f4746e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.d;
                if (view != null) {
                    d6.a aVar = this.f4746e;
                    if (aVar != null) {
                        WeakReference weakReference = aVar.f5501m;
                        if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                            WeakReference weakReference2 = aVar.f5501m;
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
            if (this.f4746e != null) {
                if (this.f4747f != null) {
                    a();
                    return;
                }
                ImageView imageView = this.f4745c;
                if (imageView != null && (bVar = this.f4743a) != null && bVar.f4752a != null) {
                    if (this.d == imageView) {
                        c(imageView);
                        return;
                    }
                    a();
                    ImageView imageView2 = this.f4745c;
                    if (this.f4746e == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    d6.a aVar = this.f4746e;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.e(imageView2, null);
                    WeakReference weakReference = aVar.f5501m;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar.f5501m;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(aVar);
                    } else {
                        imageView2.getOverlay().add(aVar);
                    }
                    this.d = imageView2;
                    return;
                }
                TextView textView = this.f4744b;
                if (textView == null || this.f4743a == null) {
                    a();
                    return;
                }
                if (this.d == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.f4744b;
                if (this.f4746e == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                d6.a aVar2 = this.f4746e;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                aVar2.setBounds(rect2);
                aVar2.e(textView2, null);
                WeakReference weakReference3 = aVar2.f5501m;
                if ((weakReference3 != null ? (FrameLayout) weakReference3.get() : null) != null) {
                    WeakReference weakReference4 = aVar2.f5501m;
                    (weakReference4 != null ? (FrameLayout) weakReference4.get() : null).setForeground(aVar2);
                } else {
                    textView2.getOverlay().add(aVar2);
                }
                this.d = textView2;
            }
        }

        public final void c(View view) {
            d6.a aVar = this.f4746e;
            if (aVar == null || view != this.d) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.e(view, null);
        }

        public final void d() {
            b bVar = this.f4743a;
            View view = bVar != null ? bVar.f4755e : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    addView(view);
                }
                this.f4747f = view;
                TextView textView = this.f4744b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f4745c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f4745c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f4748g = textView2;
                if (textView2 != null) {
                    this.j = textView2.getMaxLines();
                }
                this.f4749h = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view2 = this.f4747f;
                if (view2 != null) {
                    removeView(view2);
                    this.f4747f = null;
                }
                this.f4748g = null;
                this.f4749h = null;
            }
            boolean z10 = false;
            if (this.f4747f == null) {
                if (this.f4745c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f4745c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f4744b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f4744b = textView3;
                    addView(textView3);
                    this.j = this.f4744b.getMaxLines();
                }
                TextView textView4 = this.f4744b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f4724h);
                ColorStateList colorStateList = tabLayout.f4725i;
                if (colorStateList != null) {
                    this.f4744b.setTextColor(colorStateList);
                }
                f(this.f4744b, this.f4745c);
                b();
                ImageView imageView3 = this.f4745c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new c(this, imageView3));
                }
                TextView textView5 = this.f4744b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new c(this, textView5));
                }
            } else {
                TextView textView6 = this.f4748g;
                if (textView6 != null || this.f4749h != null) {
                    f(textView6, this.f4749h);
                }
            }
            if (bVar != null && !TextUtils.isEmpty(bVar.f4754c)) {
                setContentDescription(bVar.f4754c);
            }
            if (bVar != null) {
                TabLayout tabLayout2 = bVar.f4756f;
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
            Drawable drawable = this.f4750i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f4750i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(Context context) {
            GradientDrawable gradientDrawable;
            TabLayout tabLayout = TabLayout.this;
            int i7 = tabLayout.f4732q;
            if (i7 != 0) {
                Drawable drawableN = pa.e.n(context, i7);
                this.f4750i = drawableN;
                if (drawableN != null && drawableN.isStateful()) {
                    this.f4750i.setState(getDrawableState());
                }
            } else {
                this.f4750i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable rippleDrawable = gradientDrawable2;
            if (tabLayout.f4726k != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateListA = u6.a.a(tabLayout.f4726k);
                boolean z10 = tabLayout.E;
                if (z10) {
                    gradientDrawable = gradientDrawable2;
                    gradientDrawable = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable, z10 ? null : gradientDrawable3);
            }
            WeakHashMap weakHashMap = o0.f6329a;
            setBackground(rippleDrawable);
            tabLayout.invalidate();
        }

        public final void f(TextView textView, ImageView imageView) {
            Drawable drawable;
            b bVar = this.f4743a;
            Drawable drawableMutate = (bVar == null || (drawable = bVar.f4752a) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                b0.a.h(drawableMutate, tabLayout.j);
                PorterDuff.Mode mode = tabLayout.f4729n;
                if (mode != null) {
                    b0.a.i(drawableMutate, mode);
                }
            }
            b bVar2 = this.f4743a;
            CharSequence charSequence = bVar2 != null ? bVar2.f4753b : null;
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
                    this.f4743a.getClass();
                    textView.setVisibility(0);
                    setVisibility(0);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iDpToPx = (zIsEmpty || imageView.getVisibility() != 0) ? 0 : (int) ViewUtils.dpToPx(getContext(), 8);
                if (tabLayout.A) {
                    if (iDpToPx != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iDpToPx);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iDpToPx != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iDpToPx;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            b bVar3 = this.f4743a;
            CharSequence charSequence2 = bVar3 != null ? bVar3.f4754c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            x3.a(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.f4744b, this.f4745c, this.f4747f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i7 = 0; i7 < 3; i7++) {
                View view = viewArr[i7];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f4744b, this.f4745c, this.f4747f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i7 = 0; i7 < 3; i7++) {
                View view = viewArr[i7];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public b getTab() {
            return this.f4743a;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            d6.a aVar = this.f4746e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f4746e.b()));
            }
            accessibilityNodeInfo.setCollectionItemInfo(j0.f.a(0, 1, this.f4743a.d, 1, isSelected()).f6406a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j0.b.f6395g.f6403a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i7, int i10) {
            int size = View.MeasureSpec.getSize(i7);
            int mode = View.MeasureSpec.getMode(i7);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i7 = View.MeasureSpec.makeMeasureSpec(tabLayout.f4733r, Integer.MIN_VALUE);
            }
            super.onMeasure(i7, i10);
            if (this.f4744b != null) {
                float f2 = tabLayout.f4730o;
                int i11 = this.j;
                ImageView imageView = this.f4745c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f4744b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f2 = tabLayout.f4731p;
                    }
                } else {
                    i11 = 1;
                }
                float textSize = this.f4744b.getTextSize();
                int lineCount = this.f4744b.getLineCount();
                int maxLines = this.f4744b.getMaxLines();
                if (f2 != textSize || (maxLines >= 0 && i11 != maxLines)) {
                    if (tabLayout.f4741z == 1 && f2 > textSize && lineCount == 1) {
                        Layout layout = this.f4744b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f2 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f4744b.setTextSize(0, f2);
                    this.f4744b.setMaxLines(i11);
                    super.onMeasure(i7, i10);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f4743a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            b bVar = this.f4743a;
            TabLayout tabLayout = bVar.f4756f;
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
            TextView textView = this.f4744b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f4745c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f4747f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(b bVar) {
            if (bVar != this.f4743a) {
                this.f4743a = bVar;
                d();
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f4718a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) arrayList.get(i7);
            if (bVar != null && bVar.f4752a != null && !TextUtils.isEmpty(bVar.f4753b)) {
                return !this.A ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i7 = this.f4734s;
        if (i7 != -1) {
            return i7;
        }
        int i10 = this.f4741z;
        if (i10 == 0 || i10 == 2) {
            return this.f4736u;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f4720c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i7) {
        z6.e eVar = this.f4720c;
        int childCount = eVar.getChildCount();
        if (i7 < childCount) {
            int i10 = 0;
            while (i10 < childCount) {
                View childAt = eVar.getChildAt(i10);
                boolean z10 = true;
                childAt.setSelected(i10 == i7);
                if (i10 != i7) {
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
        b bVar = (b) Q.a();
        if (bVar == null) {
            bVar = new b();
            bVar.d = -1;
        }
        bVar.f4756f = this;
        h0.c cVar = this.O;
        TabView tabView = cVar != null ? (TabView) cVar.a() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(bVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(bVar.f4754c)) {
            tabView.setContentDescription(bVar.f4753b);
        } else {
            tabView.setContentDescription(bVar.f4754c);
        }
        bVar.f4757g = tabView;
        CharSequence charSequence = tabItem.f4715a;
        if (charSequence != null) {
            if (TextUtils.isEmpty(bVar.f4754c) && !TextUtils.isEmpty(charSequence)) {
                bVar.f4757g.setContentDescription(charSequence);
            }
            bVar.f4753b = charSequence;
            TabView tabView2 = bVar.f4757g;
            if (tabView2 != null) {
                tabView2.d();
            }
        }
        Drawable drawable = tabItem.f4716b;
        if (drawable != null) {
            bVar.f4752a = drawable;
            TabLayout tabLayout = bVar.f4756f;
            if (tabLayout.f4738w == 1 || tabLayout.f4741z == 2) {
                tabLayout.j(true);
            }
            TabView tabView3 = bVar.f4757g;
            if (tabView3 != null) {
                tabView3.d();
            }
        }
        int i7 = tabItem.f4717c;
        if (i7 != 0) {
            bVar.f4755e = LayoutInflater.from(bVar.f4757g.getContext()).inflate(i7, (ViewGroup) bVar.f4757g, false);
            TabView tabView4 = bVar.f4757g;
            if (tabView4 != null) {
                tabView4.d();
            }
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            bVar.f4754c = tabItem.getContentDescription();
            TabView tabView5 = bVar.f4757g;
            if (tabView5 != null) {
                tabView5.d();
            }
        }
        ArrayList arrayList = this.f4718a;
        boolean zIsEmpty = arrayList.isEmpty();
        int size = arrayList.size();
        if (bVar.f4756f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        bVar.d = size;
        arrayList.add(size, bVar);
        int size2 = arrayList.size();
        for (int i10 = size + 1; i10 < size2; i10++) {
            ((b) arrayList.get(i10)).d = i10;
        }
        TabView tabView6 = bVar.f4757g;
        tabView6.setSelected(false);
        tabView6.setActivated(false);
        int i11 = bVar.d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.f4741z == 1 && this.f4738w == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f4720c.addView(tabView6, i11, layoutParams);
        if (zIsEmpty) {
            TabLayout tabLayout2 = bVar.f4756f;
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

    public final void b(int i7) {
        if (i7 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (isLaidOut()) {
                z6.e eVar = this.f4720c;
                int childCount = eVar.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    if (eVar.getChildAt(i10).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iD = d(0.0f, i7);
                if (scrollX != iD) {
                    e();
                    this.J.setIntValues(scrollX, iD);
                    this.J.start();
                }
                ValueAnimator valueAnimator = eVar.f11076a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    eVar.f11076a.cancel();
                }
                eVar.d(i7, this.f4739x, true);
                return;
            }
        }
        h(i7, 0.0f, true, true);
    }

    public final void c() {
        int i7 = this.f4741z;
        int iMax = (i7 == 0 || i7 == 2) ? Math.max(0, this.f4737v - this.d) : 0;
        WeakHashMap weakHashMap = o0.f6329a;
        z6.e eVar = this.f4720c;
        eVar.setPaddingRelative(iMax, 0, 0, 0);
        int i10 = this.f4741z;
        if (i10 == 0) {
            int i11 = this.f4738w;
            if (i11 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i11 == 1) {
                eVar.setGravity(1);
            } else if (i11 == 2) {
            }
            eVar.setGravity(8388611);
        } else if (i10 == 1 || i10 == 2) {
            if (this.f4738w == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            eVar.setGravity(1);
        }
        j(true);
    }

    public final int d(float f2, int i7) {
        z6.e eVar;
        View childAt;
        int i10 = this.f4741z;
        if ((i10 != 0 && i10 != 2) || (childAt = (eVar = this.f4720c).getChildAt(i7)) == null) {
            return 0;
        }
        int i11 = i7 + 1;
        View childAt2 = i11 < eVar.getChildCount() ? eVar.getChildAt(i11) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i12 = (int) ((width + width2) * 0.5f * f2);
        WeakHashMap weakHashMap = o0.f6329a;
        return getLayoutDirection() == 0 ? left + i12 : left - i12;
    }

    public final void e() {
        if (this.J == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.J = valueAnimator;
            valueAnimator.setInterpolator(c6.a.f2693b);
            this.J.setDuration(this.f4739x);
            this.J.addUpdateListener(new c7.c(8, this));
        }
    }

    public final void f() {
        z6.e eVar = this.f4720c;
        int childCount = eVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            TabView tabView = (TabView) eVar.getChildAt(childCount);
            eVar.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.O.c(tabView);
            }
            requestLayout();
        }
        Iterator it = this.f4718a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            it.remove();
            bVar.f4756f = null;
            bVar.f4757g = null;
            bVar.f4752a = null;
            bVar.f4753b = null;
            bVar.f4754c = null;
            bVar.d = -1;
            bVar.f4755e = null;
            Q.c(bVar);
        }
        this.f4719b = null;
    }

    public final void g(b bVar, boolean z10) {
        b bVar2 = this.f4719b;
        ArrayList arrayList = this.H;
        if (bVar2 == bVar) {
            if (bVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((z6.b) arrayList.get(size)).getClass();
                }
                b(bVar.d);
                return;
            }
            return;
        }
        int i7 = bVar != null ? bVar.d : -1;
        if (z10) {
            if ((bVar2 == null || bVar2.d == -1) && i7 != -1) {
                h(i7, 0.0f, true, true);
            } else {
                b(i7);
            }
            if (i7 != -1) {
                setSelectedTabView(i7);
            }
        }
        this.f4719b = bVar;
        if (bVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((z6.b) arrayList.get(size2)).getClass();
            }
        }
        if (bVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                f fVar = (f) ((z6.b) arrayList.get(size3));
                fVar.getClass();
                fVar.f11079a.setCurrentItem(bVar.d);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        b bVar = this.f4719b;
        if (bVar != null) {
            return bVar.d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f4718a.size();
    }

    public int getTabGravity() {
        return this.f4738w;
    }

    public ColorStateList getTabIconTint() {
        return this.j;
    }

    public int getTabIndicatorAnimationMode() {
        return this.D;
    }

    public int getTabIndicatorGravity() {
        return this.f4740y;
    }

    public int getTabMaxWidth() {
        return this.f4733r;
    }

    public int getTabMode() {
        return this.f4741z;
    }

    public ColorStateList getTabRippleColor() {
        return this.f4726k;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f4727l;
    }

    public ColorStateList getTabTextColors() {
        return this.f4725i;
    }

    public final void h(int i7, float f2, boolean z10, boolean z11) {
        int iRound = Math.round(i7 + f2);
        if (iRound >= 0) {
            z6.e eVar = this.f4720c;
            if (iRound >= eVar.getChildCount()) {
                return;
            }
            if (z11) {
                ValueAnimator valueAnimator = eVar.f11076a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    eVar.f11076a.cancel();
                }
                eVar.f11077b = i7;
                eVar.f11078c = f2;
                eVar.c(eVar.getChildAt(i7), eVar.getChildAt(eVar.f11077b + 1), eVar.f11078c);
            }
            ValueAnimator valueAnimator2 = this.J;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.J.cancel();
            }
            scrollTo(i7 < 0 ? 0 : d(f2, i7), 0);
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void i(ViewPager viewPager, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.K;
        if (viewPager2 != null) {
            i iVar = this.L;
            if (iVar != null && (arrayList2 = viewPager2.D) != null) {
                arrayList2.remove(iVar);
            }
            g gVar = this.M;
            if (gVar != null && (arrayList = this.K.G) != null) {
                arrayList.remove(gVar);
            }
        }
        f fVar = this.I;
        ArrayList arrayList3 = this.H;
        if (fVar != null) {
            arrayList3.remove(fVar);
            this.I = null;
        }
        if (viewPager != null) {
            this.K = viewPager;
            if (this.L == null) {
                this.L = new i(this);
            }
            i iVar2 = this.L;
            iVar2.d = 0;
            iVar2.f8216c = 0;
            if (viewPager.D == null) {
                viewPager.D = new ArrayList();
            }
            viewPager.D.add(iVar2);
            f fVar2 = new f(viewPager);
            this.I = fVar2;
            if (!arrayList3.contains(fVar2)) {
                arrayList3.add(fVar2);
            }
            viewPager.getAdapter();
            if (this.M == null) {
                this.M = new g(this, 1);
            }
            g gVar2 = this.M;
            gVar2.getClass();
            viewPager.a(gVar2);
            h(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.K = null;
            f();
        }
        this.N = z10;
    }

    public final void j(boolean z10) {
        int i7 = 0;
        while (true) {
            z6.e eVar = this.f4720c;
            if (i7 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i7);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f4741z == 1 && this.f4738w == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z10) {
                childAt.requestLayout();
            }
            i7++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2.d.v(this);
        if (this.K == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                i((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.N) {
            setupWithViewPager(null);
            this.N = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        int i7 = 0;
        while (true) {
            z6.e eVar = this.f4720c;
            if (i7 >= eVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = eVar.getChildAt(i7);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f4750i) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f4750i.draw(canvas);
            }
            i7++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r7.c.e(1, getTabCount(), 1).f8511a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int iRound = Math.round(ViewUtils.dpToPx(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i10 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i10) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i7);
        if (View.MeasureSpec.getMode(i7) != 0) {
            int iDpToPx = this.f4735t;
            if (iDpToPx <= 0) {
                iDpToPx = (int) (size - ViewUtils.dpToPx(getContext(), 56));
            }
            this.f4733r = iDpToPx;
        }
        super.onMeasure(i7, i10);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i11 = this.f4741z;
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
    public void setElevation(float f2) {
        super.setElevation(f2);
        t2.d.s(this, f2);
    }

    public void setInlineLabel(boolean z10) {
        if (this.A == z10) {
            return;
        }
        this.A = z10;
        int i7 = 0;
        while (true) {
            z6.e eVar = this.f4720c;
            if (i7 >= eVar.getChildCount()) {
                c();
                return;
            }
            View childAt = eVar.getChildAt(i7);
            if (childAt instanceof TabView) {
                TabView tabView = (TabView) childAt;
                tabView.setOrientation(!TabLayout.this.A ? 1 : 0);
                TextView textView = tabView.f4748g;
                if (textView == null && tabView.f4749h == null) {
                    tabView.f(tabView.f4744b, tabView.f4745c);
                } else {
                    tabView.f(textView, tabView.f4749h);
                }
            }
            i7++;
        }
    }

    public void setInlineLabelResource(int i7) {
        setInlineLabel(getResources().getBoolean(i7));
    }

    @Deprecated
    public void setOnTabSelectedListener(z6.c cVar) {
        setOnTabSelectedListener((z6.b) cVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        e();
        this.J.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f4727l != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f4727l = drawable;
            int intrinsicHeight = this.C;
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable.getIntrinsicHeight();
            }
            this.f4720c.b(intrinsicHeight);
        }
    }

    public void setSelectedTabIndicatorColor(int i7) {
        this.f4728m = i7;
        j(false);
    }

    public void setSelectedTabIndicatorGravity(int i7) {
        if (this.f4740y != i7) {
            this.f4740y = i7;
            WeakHashMap weakHashMap = o0.f6329a;
            this.f4720c.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i7) {
        this.C = i7;
        this.f4720c.b(i7);
    }

    public void setTabGravity(int i7) {
        if (this.f4738w != i7) {
            this.f4738w = i7;
            c();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            ArrayList arrayList = this.f4718a;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                TabView tabView = ((b) arrayList.get(i7)).f4757g;
                if (tabView != null) {
                    tabView.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i7) {
        setTabIconTint(x1.d.q(getContext(), i7));
    }

    public void setTabIndicatorAnimationMode(int i7) {
        this.D = i7;
        if (i7 == 0) {
            this.F = new a();
            return;
        }
        if (i7 == 1) {
            this.F = new z6.a(0);
        } else {
            if (i7 == 2) {
                this.F = new z6.a(1);
                return;
            }
            throw new IllegalArgumentException(i7 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.B = z10;
        int i7 = z6.e.f11075e;
        z6.e eVar = this.f4720c;
        eVar.a();
        WeakHashMap weakHashMap = o0.f6329a;
        eVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i7) {
        if (i7 != this.f4741z) {
            this.f4741z = i7;
            c();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f4726k == colorStateList) {
            return;
        }
        this.f4726k = colorStateList;
        int i7 = 0;
        while (true) {
            z6.e eVar = this.f4720c;
            if (i7 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i7);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i10 = TabView.f4742l;
                ((TabView) childAt).e(context);
            }
            i7++;
        }
    }

    public void setTabRippleColorResource(int i7) {
        setTabRippleColor(x1.d.q(getContext(), i7));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f4725i != colorStateList) {
            this.f4725i = colorStateList;
            ArrayList arrayList = this.f4718a;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                TabView tabView = ((b) arrayList.get(i7)).f4757g;
                if (tabView != null) {
                    tabView.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(e1.a aVar) {
        f();
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.E == z10) {
            return;
        }
        this.E = z10;
        int i7 = 0;
        while (true) {
            z6.e eVar = this.f4720c;
            if (i7 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i7);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i10 = TabView.f4742l;
                ((TabView) childAt).e(context);
            }
            i7++;
        }
    }

    public void setUnboundedRippleResource(int i7) {
        setUnboundedRipple(getResources().getBoolean(i7));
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
    public final void addView(View view, int i7) {
        a(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(z6.b bVar) {
        z6.b bVar2 = this.G;
        ArrayList arrayList = this.H;
        if (bVar2 != null) {
            arrayList.remove(bVar2);
        }
        this.G = bVar;
        if (bVar == null || arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i7) {
        int i10 = P;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.f4718a = new ArrayList();
        this.f4727l = new GradientDrawable();
        this.f4728m = 0;
        this.f4733r = Integer.MAX_VALUE;
        this.C = -1;
        this.H = new ArrayList();
        this.O = new h0.c(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        z6.e eVar = new z6.e(this, context2);
        this.f4720c = eVar;
        super.addView(eVar, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = R$styleable.TabLayout;
        int i11 = R$styleable.TabLayout_tabTextAppearance;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, iArr, i7, i10, i11);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            h hVar = new h();
            hVar.l(ColorStateList.valueOf(colorDrawable.getColor()));
            hVar.j(context2);
            WeakHashMap weakHashMap = o0.f6329a;
            hVar.k(f0.i(this));
            setBackground(hVar);
        }
        setSelectedTabIndicator(z7.d.i(context2, typedArrayObtainStyledAttributes, R$styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayObtainStyledAttributes.getColor(R$styleable.TabLayout_tabIndicatorColor, 0));
        eVar.b(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayObtainStyledAttributes.getBoolean(R$styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPadding, 0);
        this.f4723g = dimensionPixelSize;
        this.f4722f = dimensionPixelSize;
        this.f4721e = dimensionPixelSize;
        this.d = dimensionPixelSize;
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f4721e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingTop, dimensionPixelSize);
        this.f4722f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingEnd, dimensionPixelSize);
        this.f4723g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingBottom, dimensionPixelSize);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, R$style.TextAppearance_Design_Tab);
        this.f4724h = resourceId;
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R$styleable.TextAppearance);
        try {
            this.f4730o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R$styleable.TextAppearance_android_textSize, 0);
            this.f4725i = z7.d.e(context2, typedArrayObtainStyledAttributes2, androidx.appcompat.R$styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            int i12 = R$styleable.TabLayout_tabTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                this.f4725i = z7.d.e(context2, typedArrayObtainStyledAttributes, i12);
            }
            int i13 = R$styleable.TabLayout_tabSelectedTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                this.f4725i = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayObtainStyledAttributes.getColor(i13, 0), this.f4725i.getDefaultColor()});
            }
            this.j = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.TabLayout_tabIconTint);
            this.f4729n = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIconTintMode, -1), null);
            this.f4726k = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.TabLayout_tabRippleColor);
            this.f4739x = typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f4734s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabMinWidth, -1);
            this.f4735t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabMaxWidth, -1);
            this.f4732q = typedArrayObtainStyledAttributes.getResourceId(R$styleable.TabLayout_tabBackground, 0);
            this.f4737v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TabLayout_tabContentStart, 0);
            this.f4741z = typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabMode, 1);
            this.f4738w = typedArrayObtainStyledAttributes.getInt(R$styleable.TabLayout_tabGravity, 0);
            this.A = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TabLayout_tabInlineLabel, false);
            this.E = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.f4731p = resources.getDimensionPixelSize(R$dimen.design_tab_text_size_2line);
            this.f4736u = resources.getDimensionPixelSize(R$dimen.design_tab_scrollable_min_width);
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
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    public void setSelectedTabIndicator(int i7) {
        if (i7 != 0) {
            setSelectedTabIndicator(pa.e.n(getContext(), i7));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
