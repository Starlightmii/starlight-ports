package com.google.android.material.floatingactionbutton;

import aa.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.g0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.h;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.coui.appcompat.poplist.e1;
import com.coui.appcompat.poplist.v;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.stateful.ExtendableSavedState;
import hg.c;
import i6.m;
import i6.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k.j;
import n5.e;
import p.b;
import y5.a;
import z5.i;
import z5.o;
import z5.q;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements a, w, p.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f5567v = R$style.Widget_Design_FloatingActionButton;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f5568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f5569b;
    public ColorStateList c;
    public PorterDuff.Mode d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f5570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5575j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f5576p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f5577r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g0 f5578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e1 f5579t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public q f5580u;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private o getImpl() {
        if (this.f5580u == null) {
            this.f5580u = new q(this, new com.coui.appcompat.progressbar.o(this, 13));
        }
        return this.f5580u;
    }

    public static int k(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i9, size);
        }
        if (mode == 0) {
            return i9;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    public final void b(AnimatorListenerAdapter animatorListenerAdapter) {
        o impl = getImpl();
        if (impl.f13776t == null) {
            impl.f13776t = new ArrayList();
        }
        impl.f13776t.add(animatorListenerAdapter);
    }

    public final void c(com.google.android.material.bottomappbar.a aVar) {
        o impl = getImpl();
        if (impl.f13775s == null) {
            impl.f13775s = new ArrayList();
        }
        impl.f13775s.add(aVar);
    }

    public final void d(h hVar) {
        o impl = getImpl();
        z5.h hVar2 = new z5.h(this, hVar);
        if (impl.f13777u == null) {
            impl.f13777u = new ArrayList();
        }
        impl.f13777u.add(hVar2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final int e(int i9) {
        int i10 = this.f5572g;
        if (i10 != 0) {
            return i10;
        }
        Resources resources = getResources();
        if (i9 != -1) {
            return i9 != 1 ? resources.getDimensionPixelSize(R$dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R$dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? e(1) : e(0);
    }

    public final void f(d dVar, boolean z10) {
        o impl = getImpl();
        g gVar = dVar == null ? null : new g(19, this, dVar);
        if (impl.f13778v.getVisibility() == 0) {
            if (impl.f13774r == 1) {
                return;
            }
        } else if (impl.f13774r != 2) {
            return;
        }
        Animator animator = impl.f13768l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = t0.f1408a;
        FloatingActionButton floatingActionButton = impl.f13778v;
        if (!h0.c(floatingActionButton) || floatingActionButton.isInEditMode()) {
            floatingActionButton.internalSetVisibility(z10 ? 8 : 4, z10);
            if (gVar != null) {
                ((c) gVar.f195b).J((FloatingActionButton) gVar.c);
                return;
            }
            return;
        }
        e eVar = impl.f13770n;
        AnimatorSet animatorSetB = eVar != null ? impl.b(eVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f);
        animatorSetB.addListener(new i(impl, z10, gVar));
        ArrayList arrayList = impl.f13776t;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetB.start();
    }

    public final boolean g() {
        o impl = getImpl();
        if (impl.f13778v.getVisibility() == 0) {
            if (impl.f13774r != 1) {
                return false;
            }
        } else if (impl.f13774r == 2) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f5568a;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f5569b;
    }

    @Override // p.a
    public b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f13765i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f13766j;
    }

    public Drawable getContentBackground() {
        return getImpl().f13761e;
    }

    public int getCustomSize() {
        return this.f5572g;
    }

    public int getExpandedComponentIdHint() {
        return this.f5579t.c;
    }

    public e getHideMotionSpec() {
        return getImpl().f13770n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f5570e;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f5570e;
    }

    public m getShapeAppearanceModel() {
        m mVar = getImpl().f13759a;
        mVar.getClass();
        return mVar;
    }

    public e getShowMotionSpec() {
        return getImpl().f13769m;
    }

    public int getSize() {
        return this.f5571f;
    }

    public int getSizeDimension() {
        return e(this.f5571f);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.d;
    }

    public boolean getUseCompatPadding() {
        return this.f5575j;
    }

    public final boolean h() {
        o impl = getImpl();
        if (impl.f13778v.getVisibility() != 0) {
            if (impl.f13774r != 2) {
                return false;
            }
        } else if (impl.f13774r == 1) {
            return false;
        }
        return true;
    }

    public final void i(Rect rect) {
        int i9 = rect.left;
        Rect rect2 = this.f5576p;
        rect.left = i9 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.c;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.d;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(d0.c(colorForState, mode));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void l(com.google.android.material.bottomappbar.c cVar, boolean z10) {
        o impl = getImpl();
        g gVar = cVar == null ? null : new g(19, this, cVar);
        if (impl.f13778v.getVisibility() != 0) {
            if (impl.f13774r == 2) {
                return;
            }
        } else if (impl.f13774r != 1) {
            return;
        }
        Animator animator = impl.f13768l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = impl.f13769m == null;
        WeakHashMap weakHashMap = t0.f1408a;
        FloatingActionButton floatingActionButton = impl.f13778v;
        boolean z12 = h0.c(floatingActionButton) && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.A;
        if (!z12) {
            floatingActionButton.internalSetVisibility(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f13772p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (gVar != null) {
                ((c) gVar.f195b).K();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z11 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z11 ? 0.4f : 0.0f);
            float f3 = z11 ? 0.4f : 0.0f;
            impl.f13772p = f3;
            impl.a(f3, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        e eVar = impl.f13769m;
        AnimatorSet animatorSetB = eVar != null ? impl.b(eVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new o6.b(impl, z10, gVar));
        ArrayList arrayList = impl.f13775s;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o impl = getImpl();
        i6.h hVar = impl.f13760b;
        FloatingActionButton floatingActionButton = impl.f13778v;
        if (hVar != null) {
            a.a.N(floatingActionButton, hVar);
        }
        if (impl instanceof q) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.B == null) {
            impl.B = new v(impl, 3);
        }
        viewTreeObserver.addOnPreDrawListener(impl.B);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f13778v.getViewTreeObserver();
        v vVar = impl.B;
        if (vVar != null) {
            viewTreeObserver.removeOnPreDrawListener(vVar);
            impl.B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i9, int i10) {
        int sizeDimension = getSizeDimension();
        this.f5573h = (sizeDimension - this.f5574i) / 2;
        getImpl().r();
        int iMin = Math.min(k(sizeDimension, i9), k(sizeDimension, i10));
        Rect rect = this.f5576p;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        Object orDefault = extendableSavedState.f5723a.getOrDefault("expandableWidgetHelper", null);
        orDefault.getClass();
        Bundle bundle = (Bundle) orDefault;
        e1 e1Var = this.f5579t;
        e1Var.getClass();
        e1Var.f3977b = bundle.getBoolean("expanded", false);
        e1Var.c = bundle.getInt("expandedComponentIdHint", 0);
        if (e1Var.f3977b) {
            View view = e1Var.f3976a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).m(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        j jVar = extendableSavedState.f5723a;
        e1 e1Var = this.f5579t;
        e1Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", e1Var.f3977b);
        bundle.putInt("expandedComponentIdHint", e1Var.c);
        jVar.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.c(this)) {
                int width = getWidth();
                int height = getHeight();
                Rect rect = this.f5577r;
                rect.set(0, 0, width, height);
                i(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f5568a != colorStateList) {
            this.f5568a = colorStateList;
            o impl = getImpl();
            i6.h hVar = impl.f13760b;
            if (hVar != null) {
                hVar.setTintList(colorStateList);
            }
            z5.c cVar = impl.d;
            if (cVar != null) {
                if (colorStateList != null) {
                    cVar.f13732m = colorStateList.getColorForState(cVar.getState(), cVar.f13732m);
                }
                cVar.f13735p = colorStateList;
                cVar.f13733n = true;
                cVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f5569b != mode) {
            this.f5569b = mode;
            i6.h hVar = getImpl().f13760b;
            if (hVar != null) {
                hVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f3) {
        o impl = getImpl();
        if (impl.f13764h != f3) {
            impl.f13764h = f3;
            impl.k(f3, impl.f13765i, impl.f13766j);
        }
    }

    public void setCompatElevationResource(int i9) {
        setCompatElevation(getResources().getDimension(i9));
    }

    public void setCompatHoveredFocusedTranslationZ(float f3) {
        o impl = getImpl();
        if (impl.f13765i != f3) {
            impl.f13765i = f3;
            impl.k(impl.f13764h, f3, impl.f13766j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i9) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i9));
    }

    public void setCompatPressedTranslationZ(float f3) {
        o impl = getImpl();
        if (impl.f13766j != f3) {
            impl.f13766j = f3;
            impl.k(impl.f13764h, impl.f13765i, f3);
        }
    }

    public void setCompatPressedTranslationZResource(int i9) {
        setCompatPressedTranslationZ(getResources().getDimension(i9));
    }

    public void setCustomSize(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i9 != this.f5572g) {
            this.f5572g = i9;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        i6.h hVar = getImpl().f13760b;
        if (hVar != null) {
            hVar.l(f3);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f13762f) {
            getImpl().f13762f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i9) {
        this.f5579t.c = i9;
    }

    public void setHideMotionSpec(e eVar) {
        getImpl().f13770n = eVar;
    }

    public void setHideMotionSpecResource(int i9) {
        setHideMotionSpec(e.b(i9, getContext()));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            o impl = getImpl();
            float f3 = impl.f13772p;
            impl.f13772p = f3;
            Matrix matrix = impl.A;
            impl.a(f3, matrix);
            impl.f13778v.setImageMatrix(matrix);
            if (this.c != null) {
                j();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        this.f5578s.c(i9);
        j();
    }

    public void setMaxImageSize(int i9) {
        this.f5574i = i9;
        o impl = getImpl();
        if (impl.f13773q != i9) {
            impl.f13773q = i9;
            float f3 = impl.f13772p;
            impl.f13772p = f3;
            Matrix matrix = impl.A;
            impl.a(f3, matrix);
            impl.f13778v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i9) {
        setRippleColor(ColorStateList.valueOf(i9));
    }

    @Override // android.view.View
    public void setScaleX(float f3) {
        super.setScaleX(f3);
        getImpl().l();
    }

    @Override // android.view.View
    public void setScaleY(float f3) {
        super.setScaleY(f3);
        getImpl().l();
    }

    public void setShadowPaddingEnabled(boolean z10) {
        o impl = getImpl();
        impl.f13763g = z10;
        impl.r();
    }

    @Override // i6.w
    public void setShapeAppearanceModel(m mVar) {
        getImpl().o(mVar);
    }

    public void setShowMotionSpec(e eVar) {
        getImpl().f13769m = eVar;
    }

    public void setShowMotionSpecResource(int i9) {
        setShowMotionSpec(e.b(i9, getContext()));
    }

    public void setSize(int i9) {
        this.f5572g = 0;
        if (i9 != this.f5571f) {
            this.f5571f = i9;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.c != colorStateList) {
            this.c = colorStateList;
            j();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.d != mode) {
            this.d = mode;
            j();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f3) {
        super.setTranslationX(f3);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationY(float f3) {
        super.setTranslationY(f3);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationZ(float f3) {
        super.setTranslationZ(f3);
        getImpl().m();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f5575j != z10) {
            this.f5575j = z10;
            getImpl().i();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f5581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5582b;

        public BaseBehavior() {
            this.f5582b = true;
        }

        public final boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!(this.f5582b && ((p.e) floatingActionButton.getLayoutParams()).f12477f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (this.f5581a == null) {
                this.f5581a = new Rect();
            }
            Rect rect = this.f5581a;
            DescendantOffsetUtils.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.f(null, false);
            } else {
                floatingActionButton.l(null, false);
            }
            return true;
        }

        public final boolean b(View view, FloatingActionButton floatingActionButton) {
            if (!(this.f5582b && ((p.e) floatingActionButton.getLayoutParams()).f12477f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((p.e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.f(null, false);
            } else {
                floatingActionButton.l(null, false);
            }
            return true;
        }

        @Override // p.b
        public final boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f5576p;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // p.b
        public final void onAttachedToLayoutParams(p.e eVar) {
            if (eVar.f12479h == 0) {
                eVar.f12479h = 80;
            }
        }

        @Override // p.b
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                a(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof p.e ? ((p.e) layoutParams).f12474a instanceof BottomSheetBehavior : false) {
                    b(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // p.b
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListO = coordinatorLayout.o(floatingActionButton);
            int size = arrayListO.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = (View) arrayListO.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof p.e ? ((p.e) layoutParams).f12474a instanceof BottomSheetBehavior : false) && b(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (a(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.w(floatingActionButton, i9);
            Rect rect = floatingActionButton.f5576p;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                p.e eVar = (p.e) floatingActionButton.getLayoutParams();
                int i12 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) eVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) eVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) {
                    i10 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) eVar).topMargin) {
                    i10 = -rect.top;
                }
                if (i10 != 0) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    floatingActionButton.offsetTopAndBottom(i10);
                }
                if (i12 != 0) {
                    WeakHashMap weakHashMap2 = t0.f1408a;
                    floatingActionButton.offsetLeftAndRight(i12);
                }
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FloatingActionButton_Behavior_Layout);
            this.f5582b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f5570e != colorStateList) {
            this.f5570e = colorStateList;
            getImpl().n(this.f5570e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5567v;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5576p = new Rect();
        this.f5577r = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.FloatingActionButton, i9, i10, new int[0]);
        this.f5568a = c.p(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_backgroundTint);
        this.f5569b = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(R$styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f5570e = c.p(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_rippleColor);
        this.f5571f = typedArrayObtainStyledAttributes.getInt(R$styleable.FloatingActionButton_fabSize, -1);
        this.f5572g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FloatingActionButton_fabCustomSize, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f5575j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FloatingActionButton_maxImageSize, 0));
        e eVarA = e.a(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_showMotionSpec);
        e eVarA2 = e.a(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_hideMotionSpec);
        m mVarA = m.c(context2, attributeSet, i9, i10, m.f9838m).a();
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
        g0 g0Var = new g0(this);
        this.f5578s = g0Var;
        g0Var.b(attributeSet, i9);
        this.f5579t = new e1(this);
        getImpl().o(mVarA);
        getImpl().g(this.f5568a, this.f5569b, this.f5570e, dimensionPixelSize);
        getImpl().f13767k = dimensionPixelSize2;
        o impl = getImpl();
        if (impl.f13764h != dimension) {
            impl.f13764h = dimension;
            impl.k(dimension, impl.f13765i, impl.f13766j);
        }
        o impl2 = getImpl();
        if (impl2.f13765i != dimension2) {
            impl2.f13765i = dimension2;
            impl2.k(impl2.f13764h, dimension2, impl2.f13766j);
        }
        o impl3 = getImpl();
        if (impl3.f13766j != dimension3) {
            impl3.f13766j = dimension3;
            impl3.k(impl3.f13764h, impl3.f13765i, dimension3);
        }
        getImpl().f13769m = eVarA;
        getImpl().f13770n = eVarA2;
        getImpl().f13762f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
