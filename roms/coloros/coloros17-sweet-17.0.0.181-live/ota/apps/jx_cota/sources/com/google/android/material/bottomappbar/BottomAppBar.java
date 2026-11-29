package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.r3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$animator;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import i0.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import w6.k;
import w6.m;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements v.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f4237t = R$style.Widget_MaterialComponents_BottomAppBar;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f4238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w6.h f4240c;
    public AnimatorSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AnimatorSet f4241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4245i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Behavior f4249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f4253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r7.b f4254s;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4260b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4259a = parcel.readInt();
            this.f4260b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f4259a);
            parcel.writeInt(this.f4260b ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    private ActionMenuView getActionMenuView() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f4250o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return q(this.f4242f);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().f4277g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f4252q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f4251p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i getTopEdgeTreatment() {
        return (i) this.f4240c.f10065a.f10048a.f10106i;
    }

    public ColorStateList getBackgroundTint() {
        return this.f4240c.f10065a.f10051e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f4277g;
    }

    public int getFabAlignmentMode() {
        return this.f4242f;
    }

    public int getFabAnimationMode() {
        return this.f4243g;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f4275e;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().d;
    }

    public boolean getHideOnScroll() {
        return this.f4244h;
    }

    public final View o() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        ArrayList arrayListP = ((CoordinatorLayout) getParent()).p(this);
        int size = arrayListP.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListP.get(i7);
            i7++;
            View view = (View) obj;
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2.d.u(this, this.f4240c);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        if (z10) {
            AnimatorSet animatorSet = this.f4241e;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            t();
        }
        s();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f4242f = savedState.f4259a;
        this.f4248m = savedState.f4260b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4259a = this.f4242f;
        savedState.f4260b = this.f4248m;
        return savedState;
    }

    public final int p(ActionMenuView actionMenuView, int i7, boolean z10) {
        if (i7 != 1 || !z10) {
            return 0;
        }
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        int measuredWidth = zIsLayoutRtl ? getMeasuredWidth() : 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if ((childAt.getLayoutParams() instanceof r3) && (((r3) childAt.getLayoutParams()).gravity & 8388615) == 8388611) {
                measuredWidth = zIsLayoutRtl ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zIsLayoutRtl ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zIsLayoutRtl ? this.f4251p : -this.f4252q));
    }

    public final float q(int i7) {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        if (i7 == 1) {
            return ((getMeasuredWidth() / 2) - (this.f4239b + (zIsLayoutRtl ? this.f4252q : this.f4251p))) * (zIsLayoutRtl ? -1 : 1);
        }
        return 0.0f;
    }

    public final void r(int i7, boolean z10) {
        WeakHashMap weakHashMap = o0.f6329a;
        if (!isLaidOut()) {
            this.f4247l = false;
            return;
        }
        AnimatorSet animatorSet = this.f4241e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        View viewO = o();
        FloatingActionButton floatingActionButton = viewO instanceof FloatingActionButton ? (FloatingActionButton) viewO : null;
        if (floatingActionButton == null || !floatingActionButton.h()) {
            i7 = 0;
            z10 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - p(actionMenuView, i7, z10)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.addListener(new e(this, actionMenuView, i7, z10));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(150L);
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f4241e = animatorSet3;
        animatorSet3.addListener(new a(this, 2));
        this.f4241e.start();
    }

    public final void s() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f4241e != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        View viewO = o();
        FloatingActionButton floatingActionButton = viewO instanceof FloatingActionButton ? (FloatingActionButton) viewO : null;
        if (floatingActionButton != null && floatingActionButton.h()) {
            v(actionMenuView, this.f4242f, this.f4248m, false);
        } else {
            v(actionMenuView, 0, false, false);
        }
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        b0.a.h(this.f4240c, colorStateList);
    }

    public void setCradleVerticalOffset(float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().F(f2);
            this.f4240c.invalidateSelf();
            t();
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        w6.h hVar = this.f4240c;
        hVar.k(f2);
        int iG = hVar.f10065a.f10060o - hVar.g();
        Behavior behavior = getBehavior();
        behavior.f4231c = iG;
        if (behavior.f4230b == 1) {
            setTranslationY(behavior.f4229a + iG);
        }
    }

    public void setFabAlignmentMode(int i7) {
        int i10 = 1;
        this.f4247l = true;
        r(i7, this.f4248m);
        if (this.f4242f != i7) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (isLaidOut()) {
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f4243g == 1) {
                    View viewO = o();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewO instanceof FloatingActionButton ? (FloatingActionButton) viewO : null, "translationX", q(i7));
                    objectAnimatorOfFloat.setDuration(300L);
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    View viewO2 = o();
                    FloatingActionButton floatingActionButton = viewO2 instanceof FloatingActionButton ? (FloatingActionButton) viewO2 : null;
                    if (floatingActionButton != null && !floatingActionButton.g()) {
                        floatingActionButton.f(new d(this, i7), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                this.d = animatorSet2;
                animatorSet2.addListener(new a(this, i10));
                this.d.start();
            }
        }
        this.f4242f = i7;
    }

    public void setFabAnimationMode(int i7) {
        this.f4243g = i7;
    }

    public void setFabCornerSize(float f2) {
        if (f2 != getTopEdgeTreatment().f4279i) {
            getTopEdgeTreatment().f4279i = f2;
            this.f4240c.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().f4275e = f2;
            this.f4240c.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().d = f2;
            this.f4240c.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f4244h = z10;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f4238a != null) {
            drawable = drawable.mutate();
            b0.a.g(drawable, this.f4238a.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i7) {
        this.f4238a = Integer.valueOf(i7);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void t() {
        float f2;
        getTopEdgeTreatment().f4278h = getFabTranslationX();
        View viewO = o();
        w6.h hVar = this.f4240c;
        if (this.f4248m) {
            View viewO2 = o();
            FloatingActionButton floatingActionButton = viewO2 instanceof FloatingActionButton ? (FloatingActionButton) viewO2 : null;
            if (floatingActionButton == null || !floatingActionButton.h()) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
        } else {
            f2 = 0.0f;
        }
        hVar.m(f2);
        if (viewO != null) {
            viewO.setTranslationY(getFabTranslationY());
            viewO.setTranslationX(getFabTranslationX());
        }
    }

    public final void u(int i7) {
        float f2 = i7;
        if (f2 != getTopEdgeTreatment().f4276f) {
            getTopEdgeTreatment().f4276f = f2;
            this.f4240c.invalidateSelf();
        }
    }

    public final void v(ActionMenuView actionMenuView, int i7, boolean z10, boolean z11) {
        f fVar = new f(this, actionMenuView, i7, z10);
        if (z11) {
            actionMenuView.post(fVar);
        } else {
            fVar.run();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.bottomAppBarStyle);
    }

    @Override // v.a
    public Behavior getBehavior() {
        if (this.f4249n == null) {
            this.f4249n = new Behavior();
        }
        return this.f4249n;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rect f4255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference f4256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final g f4258h;

        public Behavior() {
            this.f4258h = new g(this);
            this.f4255e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, v.b
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f4256f = new WeakReference(bottomAppBar);
            int i10 = BottomAppBar.f4237t;
            View viewO = bottomAppBar.o();
            if (viewO != null) {
                WeakHashMap weakHashMap = o0.f6329a;
                if (!viewO.isLaidOut()) {
                    v.e eVar = (v.e) viewO.getLayoutParams();
                    eVar.d = 49;
                    this.f4257g = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    if (viewO instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewO;
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R$animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R$animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.addOnLayoutChangeListener(this.f4258h);
                        floatingActionButton.b(bottomAppBar.f4253r);
                        floatingActionButton.c(new a(bottomAppBar, 3));
                        floatingActionButton.d(bottomAppBar.f4254s);
                    }
                    bottomAppBar.t();
                }
            }
            coordinatorLayout.w(bottomAppBar, i7);
            super.onLayoutChild(coordinatorLayout, bottomAppBar, i7);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, v.b
        public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i10) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view2, view3, i7, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4258h = new g(this);
            this.f4255e = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4237t;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        w6.h hVar = new w6.h();
        this.f4240c = hVar;
        int i11 = 0;
        this.f4247l = false;
        this.f4248m = true;
        this.f4253r = new a(this, i11);
        this.f4254s = new r7.b(this);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.BottomAppBar, i7, i10, new int[0]);
        ColorStateList colorStateListE = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.BottomAppBar_backgroundTint);
        int i12 = R$styleable.BottomAppBar_navigationIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            setNavigationIconTint(typedArrayObtainStyledAttributes.getColor(i12, -1));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomAppBar_elevation, 0);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleMargin, 0);
        float dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleVerticalOffset, 0);
        this.f4242f = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomAppBar_fabAlignmentMode, 0);
        this.f4243g = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomAppBar_fabAnimationMode, 0);
        this.f4244h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_hideOnScroll, false);
        this.f4245i = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.f4246k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f4239b = getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fabOffsetEndMode);
        i iVar = new i(i11);
        iVar.f4279i = -1.0f;
        iVar.f4275e = dimensionPixelOffset;
        iVar.d = dimensionPixelOffset2;
        iVar.F(dimensionPixelOffset3);
        iVar.f4278h = 0.0f;
        k kVar = new k();
        k kVar2 = new k();
        k kVar3 = new k();
        k kVar4 = new k();
        w6.a aVar = new w6.a(0.0f);
        w6.a aVar2 = new w6.a(0.0f);
        w6.a aVar3 = new w6.a(0.0f);
        w6.a aVar4 = new w6.a(0.0f);
        int i13 = 0;
        w6.e eVar = new w6.e(i13);
        w6.e eVar2 = new w6.e(i13);
        w6.e eVar3 = new w6.e(i13);
        m mVar = new m();
        mVar.f10099a = kVar;
        mVar.f10100b = kVar2;
        mVar.f10101c = kVar3;
        mVar.d = kVar4;
        mVar.f10102e = aVar;
        mVar.f10103f = aVar2;
        mVar.f10104g = aVar3;
        mVar.f10105h = aVar4;
        mVar.f10106i = iVar;
        mVar.j = eVar;
        mVar.f10107k = eVar2;
        mVar.f10108l = eVar3;
        hVar.setShapeAppearanceModel(mVar);
        hVar.p();
        Paint.Style style = Paint.Style.FILL;
        hVar.n();
        hVar.j(context2);
        setElevation(dimensionPixelSize);
        b0.a.h(hVar, colorStateListE);
        WeakHashMap weakHashMap = o0.f6329a;
        setBackground(hVar);
        ViewUtils.doOnApplyWindowInsets(this, attributeSet, i7, i10, new b(this));
    }
}
