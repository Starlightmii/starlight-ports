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
import androidx.appcompat.widget.t3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.e0;
import androidx.core.view.h0;
import androidx.core.view.t0;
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
import i6.k;
import i6.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements p.a {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f5317z = R$style.Widget_MaterialComponents_BottomAppBar;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f5318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5319b;
    public final i6.h c;
    public AnimatorSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AnimatorSet f5320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5325j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5326p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5328s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Behavior f5329t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5330u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5331v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5332w;
    public final a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.core.view.h f5333y;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5339b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5338a = parcel.readInt();
            this.f5339b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f5338a);
            parcel.writeInt(this.f5339b ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    private ActionMenuView getActionMenuView() {
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f5330u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return r(this.f5321f);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().f5355h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f5332w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f5331v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i getTopEdgeTreatment() {
        return (i) this.c.f9808a.f9792a.f9845i;
    }

    public ColorStateList getBackgroundTint() {
        return this.c.f9808a.f9794e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f5355h;
    }

    public int getFabAlignmentMode() {
        return this.f5321f;
    }

    public int getFabAnimationMode() {
        return this.f5322g;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f5353f;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f5352e;
    }

    public boolean getHideOnScroll() {
        return this.f5323h;
    }

    public final FloatingActionButton o() {
        View viewP = p();
        if (viewP instanceof FloatingActionButton) {
            return (FloatingActionButton) viewP;
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a.N(this, this.c);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (z10) {
            AnimatorSet animatorSet = this.f5320e;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            u();
        }
        t();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f5321f = savedState.f5338a;
        this.f5328s = savedState.f5339b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5338a = this.f5321f;
        savedState.f5339b = this.f5328s;
        return savedState;
    }

    public final View p() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).p(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int q(ActionMenuView actionMenuView, int i9, boolean z10) {
        if (i9 != 1 || !z10) {
            return 0;
        }
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        int measuredWidth = zIsLayoutRtl ? getMeasuredWidth() : 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if ((childAt.getLayoutParams() instanceof t3) && (((t3) childAt.getLayoutParams()).gravity & 8388615) == 8388611) {
                measuredWidth = zIsLayoutRtl ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zIsLayoutRtl ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zIsLayoutRtl ? this.f5331v : -this.f5332w));
    }

    public final float r(int i9) {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        if (i9 == 1) {
            return ((getMeasuredWidth() / 2) - (this.f5319b + (zIsLayoutRtl ? this.f5332w : this.f5331v))) * (zIsLayoutRtl ? -1 : 1);
        }
        return 0.0f;
    }

    public final void s(int i9, boolean z10) {
        WeakHashMap weakHashMap = t0.f1408a;
        if (!h0.c(this)) {
            this.f5327r = false;
            return;
        }
        AnimatorSet animatorSet = this.f5320e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        FloatingActionButton floatingActionButtonO = o();
        if (floatingActionButtonO == null || !floatingActionButtonO.h()) {
            i9 = 0;
            z10 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - q(actionMenuView, i9, z10)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.addListener(new e(this, actionMenuView, i9, z10));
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
        this.f5320e = animatorSet3;
        animatorSet3.addListener(new a(this, 2));
        this.f5320e.start();
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        v.b.h(this.c, colorStateList);
    }

    public void setCradleVerticalOffset(float f3) {
        if (f3 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().s(f3);
            this.c.invalidateSelf();
            u();
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        i6.h hVar = this.c;
        hVar.l(f3);
        int iG = hVar.f9808a.f9804o - hVar.g();
        Behavior behavior = getBehavior();
        behavior.c = iG;
        if (behavior.f5312b == 1) {
            setTranslationY(behavior.f5311a + iG);
        }
    }

    public void setFabAlignmentMode(int i9) {
        int i10 = 1;
        this.f5327r = true;
        s(i9, this.f5328s);
        if (this.f5321f != i9) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.c(this)) {
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f5322g == 1) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(o(), "translationX", r(i9));
                    objectAnimatorOfFloat.setDuration(300L);
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    FloatingActionButton floatingActionButtonO = o();
                    if (floatingActionButtonO != null && !floatingActionButtonO.g()) {
                        floatingActionButtonO.f(new d(this, i9), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                this.d = animatorSet2;
                animatorSet2.addListener(new a(this, i10));
                this.d.start();
            }
        }
        this.f5321f = i9;
    }

    public void setFabAnimationMode(int i9) {
        this.f5322g = i9;
    }

    public void setFabCornerSize(float f3) {
        if (f3 != getTopEdgeTreatment().f5357j) {
            getTopEdgeTreatment().f5357j = f3;
            this.c.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f3) {
        if (f3 != getFabCradleMargin()) {
            getTopEdgeTreatment().f5353f = f3;
            this.c.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f3) {
        if (f3 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f5352e = f3;
            this.c.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f5323h = z10;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f5318a != null) {
            drawable = drawable.mutate();
            v.b.g(drawable, this.f5318a.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i9) {
        this.f5318a = Integer.valueOf(i9);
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

    public final void t() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f5320e != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        FloatingActionButton floatingActionButtonO = o();
        if (floatingActionButtonO != null && floatingActionButtonO.h()) {
            w(actionMenuView, this.f5321f, this.f5328s, false);
        } else {
            w(actionMenuView, 0, false, false);
        }
    }

    public final void u() {
        FloatingActionButton floatingActionButtonO;
        getTopEdgeTreatment().f5356i = getFabTranslationX();
        View viewP = p();
        this.c.n((this.f5328s && (floatingActionButtonO = o()) != null && floatingActionButtonO.h()) ? 1.0f : 0.0f);
        if (viewP != null) {
            viewP.setTranslationY(getFabTranslationY());
            viewP.setTranslationX(getFabTranslationX());
        }
    }

    public final void v(int i9) {
        float f3 = i9;
        if (f3 != getTopEdgeTreatment().f5354g) {
            getTopEdgeTreatment().f5354g = f3;
            this.c.invalidateSelf();
        }
    }

    public final void w(ActionMenuView actionMenuView, int i9, boolean z10, boolean z11) {
        f fVar = new f(this, actionMenuView, i9, z10);
        if (z11) {
            actionMenuView.post(fVar);
        } else {
            fVar.run();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.bottomAppBarStyle);
    }

    @Override // p.a
    public Behavior getBehavior() {
        if (this.f5329t == null) {
            this.f5329t = new Behavior();
        }
        return this.f5329t;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rect f5334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference f5335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final g f5337h;

        public Behavior() {
            this.f5337h = new g(this);
            this.f5334e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, p.b
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f5335f = new WeakReference(bottomAppBar);
            int i10 = BottomAppBar.f5317z;
            View viewP = bottomAppBar.p();
            if (viewP != null) {
                WeakHashMap weakHashMap = t0.f1408a;
                if (!h0.c(viewP)) {
                    p.e eVar = (p.e) viewP.getLayoutParams();
                    eVar.d = 49;
                    this.f5336g = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    if (viewP instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewP;
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R$animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R$animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.addOnLayoutChangeListener(this.f5337h);
                        floatingActionButton.b(bottomAppBar.x);
                        floatingActionButton.c(new a(bottomAppBar, 3));
                        floatingActionButton.d(bottomAppBar.f5333y);
                    }
                    bottomAppBar.u();
                }
            }
            coordinatorLayout.w(bottomAppBar, i9);
            super.onLayoutChild(coordinatorLayout, bottomAppBar, i9);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, p.b
        public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i9, int i10) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view2, view3, i9, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5337h = new g(this);
            this.f5334e = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5317z;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        i6.h hVar = new i6.h();
        this.c = hVar;
        int i11 = 0;
        this.f5327r = false;
        this.f5328s = true;
        this.x = new a(this, i11);
        this.f5333y = new androidx.core.view.h(this);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.BottomAppBar, i9, i10, new int[0]);
        ColorStateList colorStateListP = hg.c.p(context2, typedArrayObtainStyledAttributes, R$styleable.BottomAppBar_backgroundTint);
        int i12 = R$styleable.BottomAppBar_navigationIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            setNavigationIconTint(typedArrayObtainStyledAttributes.getColor(i12, -1));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomAppBar_elevation, 0);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleMargin, 0);
        float dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleVerticalOffset, 0);
        this.f5321f = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomAppBar_fabAlignmentMode, 0);
        this.f5322g = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomAppBar_fabAnimationMode, 0);
        this.f5323h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_hideOnScroll, false);
        this.f5324i = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.f5325j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.f5326p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f5319b = getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fabOffsetEndMode);
        i iVar = new i(i11);
        iVar.f5357j = -1.0f;
        iVar.f5353f = dimensionPixelOffset;
        iVar.f5352e = dimensionPixelOffset2;
        iVar.s(dimensionPixelOffset3);
        iVar.f5356i = 0.0f;
        k kVar = new k();
        k kVar2 = new k();
        k kVar3 = new k();
        k kVar4 = new k();
        i6.a aVar = new i6.a(0.0f);
        i6.a aVar2 = new i6.a(0.0f);
        i6.a aVar3 = new i6.a(0.0f);
        i6.a aVar4 = new i6.a(0.0f);
        int i13 = 0;
        i6.e eVar = new i6.e(i13);
        i6.e eVar2 = new i6.e(i13);
        i6.e eVar3 = new i6.e(i13);
        m mVar = new m();
        mVar.f9839a = kVar;
        mVar.f9840b = kVar2;
        mVar.c = kVar3;
        mVar.d = kVar4;
        mVar.f9841e = aVar;
        mVar.f9842f = aVar2;
        mVar.f9843g = aVar3;
        mVar.f9844h = aVar4;
        mVar.f9845i = iVar;
        mVar.f9846j = eVar;
        mVar.f9847k = eVar2;
        mVar.f9848l = eVar3;
        hVar.setShapeAppearanceModel(mVar);
        hVar.q();
        hVar.o(Paint.Style.FILL);
        hVar.j(context2);
        setElevation(dimensionPixelSize);
        v.b.h(hVar, colorStateListP);
        WeakHashMap weakHashMap = t0.f1408a;
        e0.q(this, hVar);
        ViewUtils.doOnApplyWindowInsets(this, attributeSet, i9, i10, new b(this));
    }
}
