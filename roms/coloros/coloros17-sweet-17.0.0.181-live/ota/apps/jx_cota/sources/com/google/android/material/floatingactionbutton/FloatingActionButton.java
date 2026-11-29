package com.google.android.material.floatingactionbutton;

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
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.i0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c6.e;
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
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.l;
import m6.a;
import n1.c;
import n6.g;
import n6.h;
import n6.k;
import n6.o;
import n6.q;
import r7.b;
import r8.y;
import w6.m;
import w6.x;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements a, x, v.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f4530p = R$style.Widget_Design_FloatingActionButton;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f4531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f4532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f4533c;
    public PorterDuff.Mode d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f4534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4538i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f4539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f4540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f4541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.appcompat.widget.a f4542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q f4543o;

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
        if (this.f4543o == null) {
            this.f4543o = new q(this, new c(11, this));
        }
        return this.f4543o;
    }

    public final void b(AnimatorListenerAdapter animatorListenerAdapter) {
        o impl = getImpl();
        if (impl.f7306t == null) {
            impl.f7306t = new ArrayList();
        }
        impl.f7306t.add(animatorListenerAdapter);
    }

    public final void c(com.google.android.material.bottomappbar.a aVar) {
        o impl = getImpl();
        if (impl.f7305s == null) {
            impl.f7305s = new ArrayList();
        }
        impl.f7305s.add(aVar);
    }

    public final void d(b bVar) {
        o impl = getImpl();
        g gVar = new g(this, bVar);
        if (impl.f7307u == null) {
            impl.f7307u = new ArrayList();
        }
        impl.f7307u.add(gVar);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final int e(int i7) {
        int i10 = this.f4536g;
        if (i10 != 0) {
            return i10;
        }
        Resources resources = getResources();
        if (i7 != -1) {
            return i7 != 1 ? resources.getDimensionPixelSize(R$dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R$dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? e(1) : e(0);
    }

    public final void f(d dVar, boolean z10) {
        o impl = getImpl();
        y yVar = dVar == null ? null : new y(10, this, dVar);
        if (impl.f7308v.getVisibility() == 0) {
            if (impl.f7304r == 1) {
                return;
            }
        } else if (impl.f7304r != 2) {
            return;
        }
        Animator animator = impl.f7298l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = o0.f6329a;
        FloatingActionButton floatingActionButton = impl.f7308v;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            floatingActionButton.internalSetVisibility(z10 ? 8 : 4, z10);
            if (yVar != null) {
                ((pa.d) yVar.f8691b).n((FloatingActionButton) yVar.f8692c);
                return;
            }
            return;
        }
        e eVar = impl.f7300n;
        AnimatorSet animatorSetB = eVar != null ? impl.b(eVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f);
        animatorSetB.addListener(new h(impl, z10, yVar));
        ArrayList arrayList = impl.f7306t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    public final boolean g() {
        o impl = getImpl();
        if (impl.f7308v.getVisibility() == 0) {
            if (impl.f7304r != 1) {
                return false;
            }
        } else if (impl.f7304r == 2) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f4531a;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f4532b;
    }

    @Override // v.a
    public v.b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f7296i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().j;
    }

    public Drawable getContentBackground() {
        return getImpl().f7292e;
    }

    public int getCustomSize() {
        return this.f4536g;
    }

    public int getExpandedComponentIdHint() {
        return this.f4542n.f641b;
    }

    public e getHideMotionSpec() {
        return getImpl().f7300n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f4534e;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f4534e;
    }

    public m getShapeAppearanceModel() {
        m mVar = getImpl().f7289a;
        mVar.getClass();
        return mVar;
    }

    public e getShowMotionSpec() {
        return getImpl().f7299m;
    }

    public int getSize() {
        return this.f4535f;
    }

    public int getSizeDimension() {
        return e(this.f4535f);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f4533c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.d;
    }

    public boolean getUseCompatPadding() {
        return this.j;
    }

    public final boolean h() {
        o impl = getImpl();
        if (impl.f7308v.getVisibility() != 0) {
            if (impl.f7304r != 2) {
                return false;
            }
        } else if (impl.f7304r == 1) {
            return false;
        }
        return true;
    }

    public final void i(Rect rect) {
        int i7 = rect.left;
        Rect rect2 = this.f4539k;
        rect.left = i7 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f4533c;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.d;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(f0.c(colorForState, mode));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void k(com.google.android.material.bottomappbar.c cVar, boolean z10) {
        o impl = getImpl();
        y yVar = cVar == null ? null : new y(10, this, cVar);
        if (impl.f7308v.getVisibility() != 0) {
            if (impl.f7304r == 2) {
                return;
            }
        } else if (impl.f7304r != 1) {
            return;
        }
        Animator animator = impl.f7298l;
        if (animator != null) {
            animator.cancel();
        }
        int i7 = 0;
        boolean z11 = impl.f7299m == null;
        WeakHashMap weakHashMap = o0.f6329a;
        FloatingActionButton floatingActionButton = impl.f7308v;
        boolean z12 = floatingActionButton.isLaidOut() && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.A;
        if (!z12) {
            floatingActionButton.internalSetVisibility(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f7302p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (yVar != null) {
                ((pa.d) yVar.f8691b).o();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z11 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z11 ? 0.4f : 0.0f);
            float f2 = z11 ? 0.4f : 0.0f;
            impl.f7302p = f2;
            impl.a(f2, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        e eVar = impl.f7299m;
        AnimatorSet animatorSetB = eVar != null ? impl.b(eVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new c7.b(impl, z10, yVar));
        ArrayList arrayList = impl.f7305s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o impl = getImpl();
        w6.h hVar = impl.f7290b;
        FloatingActionButton floatingActionButton = impl.f7308v;
        if (hVar != null) {
            t2.d.u(floatingActionButton, hVar);
        }
        if (impl instanceof q) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.B == null) {
            impl.B = new k(0, impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.B);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f7308v.getViewTreeObserver();
        k kVar = impl.B;
        if (kVar != null) {
            viewTreeObserver.removeOnPreDrawListener(kVar);
            impl.B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i7, int i10) {
        int sizeDimension = getSizeDimension();
        this.f4537h = (sizeDimension - this.f4538i) / 2;
        getImpl().r();
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(sizeDimension, size);
        } else if (mode == 0) {
            size = sizeDimension;
        } else if (mode != 1073741824) {
            throw new IllegalArgumentException();
        }
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode2 == Integer.MIN_VALUE) {
            sizeDimension = Math.min(sizeDimension, size2);
        } else if (mode2 != 0) {
            if (mode2 != 1073741824) {
                throw new IllegalArgumentException();
            }
            sizeDimension = size2;
        }
        int iMin = Math.min(size, sizeDimension);
        Rect rect = this.f4539k;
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
        Object orDefault = extendableSavedState.f4712a.getOrDefault("expandableWidgetHelper", null);
        orDefault.getClass();
        Bundle bundle = (Bundle) orDefault;
        androidx.appcompat.widget.a aVar = this.f4542n;
        aVar.getClass();
        aVar.f640a = bundle.getBoolean("expanded", false);
        aVar.f641b = bundle.getInt("expandedComponentIdHint", 0);
        if (aVar.f640a) {
            View view = (View) aVar.f642c;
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
        l lVar = extendableSavedState.f4712a;
        androidx.appcompat.widget.a aVar = this.f4542n;
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", aVar.f640a);
        bundle.putInt("expandedComponentIdHint", aVar.f641b);
        lVar.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (isLaidOut()) {
                int width = getWidth();
                int height = getHeight();
                Rect rect = this.f4540l;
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
    public void setBackgroundColor(int i7) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f4531a != colorStateList) {
            this.f4531a = colorStateList;
            o impl = getImpl();
            w6.h hVar = impl.f7290b;
            if (hVar != null) {
                hVar.setTintList(colorStateList);
            }
            n6.b bVar = impl.d;
            if (bVar != null) {
                if (colorStateList != null) {
                    bVar.f7256m = colorStateList.getColorForState(bVar.getState(), bVar.f7256m);
                }
                bVar.f7259p = colorStateList;
                bVar.f7257n = true;
                bVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f4532b != mode) {
            this.f4532b = mode;
            w6.h hVar = getImpl().f7290b;
            if (hVar != null) {
                hVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f2) {
        o impl = getImpl();
        if (impl.f7295h != f2) {
            impl.f7295h = f2;
            impl.k(f2, impl.f7296i, impl.j);
        }
    }

    public void setCompatElevationResource(int i7) {
        setCompatElevation(getResources().getDimension(i7));
    }

    public void setCompatHoveredFocusedTranslationZ(float f2) {
        o impl = getImpl();
        if (impl.f7296i != f2) {
            impl.f7296i = f2;
            impl.k(impl.f7295h, f2, impl.j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i7) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i7));
    }

    public void setCompatPressedTranslationZ(float f2) {
        o impl = getImpl();
        if (impl.j != f2) {
            impl.j = f2;
            impl.k(impl.f7295h, impl.f7296i, f2);
        }
    }

    public void setCompatPressedTranslationZResource(int i7) {
        setCompatPressedTranslationZ(getResources().getDimension(i7));
    }

    public void setCustomSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i7 != this.f4536g) {
            this.f4536g = i7;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        w6.h hVar = getImpl().f7290b;
        if (hVar != null) {
            hVar.k(f2);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f7293f) {
            getImpl().f7293f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i7) {
        this.f4542n.f641b = i7;
    }

    public void setHideMotionSpec(e eVar) {
        getImpl().f7300n = eVar;
    }

    public void setHideMotionSpecResource(int i7) {
        setHideMotionSpec(e.b(getContext(), i7));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            o impl = getImpl();
            float f2 = impl.f7302p;
            impl.f7302p = f2;
            Matrix matrix = impl.A;
            impl.a(f2, matrix);
            impl.f7308v.setImageMatrix(matrix);
            if (this.f4533c != null) {
                j();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        this.f4541m.c(i7);
        j();
    }

    public void setMaxImageSize(int i7) {
        this.f4538i = i7;
        o impl = getImpl();
        if (impl.f7303q != i7) {
            impl.f7303q = i7;
            float f2 = impl.f7302p;
            impl.f7302p = f2;
            Matrix matrix = impl.A;
            impl.a(f2, matrix);
            impl.f7308v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i7) {
        setRippleColor(ColorStateList.valueOf(i7));
    }

    @Override // android.view.View
    public void setScaleX(float f2) {
        super.setScaleX(f2);
        getImpl().l();
    }

    @Override // android.view.View
    public void setScaleY(float f2) {
        super.setScaleY(f2);
        getImpl().l();
    }

    public void setShadowPaddingEnabled(boolean z10) {
        o impl = getImpl();
        impl.f7294g = z10;
        impl.r();
    }

    @Override // w6.x
    public void setShapeAppearanceModel(m mVar) {
        getImpl().o(mVar);
    }

    public void setShowMotionSpec(e eVar) {
        getImpl().f7299m = eVar;
    }

    public void setShowMotionSpecResource(int i7) {
        setShowMotionSpec(e.b(getContext(), i7));
    }

    public void setSize(int i7) {
        this.f4536g = 0;
        if (i7 != this.f4535f) {
            this.f4535f = i7;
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
        if (this.f4533c != colorStateList) {
            this.f4533c = colorStateList;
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
    public void setTranslationX(float f2) {
        super.setTranslationX(f2);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationY(float f2) {
        super.setTranslationY(f2);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationZ(float f2) {
        super.setTranslationZ(f2);
        getImpl().m();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.j != z10) {
            this.j = z10;
            getImpl().i();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f4544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4545b;

        public BaseBehavior() {
            this.f4545b = true;
        }

        public final boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!(this.f4545b && ((v.e) floatingActionButton.getLayoutParams()).f9694f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (this.f4544a == null) {
                this.f4544a = new Rect();
            }
            Rect rect = this.f4544a;
            DescendantOffsetUtils.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.f(null, false);
            } else {
                floatingActionButton.k(null, false);
            }
            return true;
        }

        public final boolean b(View view, FloatingActionButton floatingActionButton) {
            if (!(this.f4545b && ((v.e) floatingActionButton.getLayoutParams()).f9694f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((v.e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.f(null, false);
            } else {
                floatingActionButton.k(null, false);
            }
            return true;
        }

        @Override // v.b
        public final boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f4539k;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // v.b
        public final void onAttachedToLayoutParams(v.e eVar) {
            if (eVar.f9696h == 0) {
                eVar.f9696h = 80;
            }
        }

        @Override // v.b
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                a(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof v.e ? ((v.e) layoutParams).f9690a instanceof BottomSheetBehavior : false) {
                    b(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // v.b
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListO = coordinatorLayout.o(floatingActionButton);
            int size = arrayListO.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = (View) arrayListO.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof v.e ? ((v.e) layoutParams).f9690a instanceof BottomSheetBehavior : false) && b(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (a(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.w(floatingActionButton, i7);
            Rect rect = floatingActionButton.f4539k;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                v.e eVar = (v.e) floatingActionButton.getLayoutParams();
                int i12 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) eVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) eVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) {
                    i10 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) eVar).topMargin) {
                    i10 = -rect.top;
                }
                if (i10 != 0) {
                    WeakHashMap weakHashMap = o0.f6329a;
                    floatingActionButton.offsetTopAndBottom(i10);
                }
                if (i12 != 0) {
                    WeakHashMap weakHashMap2 = o0.f6329a;
                    floatingActionButton.offsetLeftAndRight(i12);
                }
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FloatingActionButton_Behavior_Layout);
            this.f4545b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f4534e != colorStateList) {
            this.f4534e = colorStateList;
            getImpl().n(this.f4534e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4530p;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.f4539k = new Rect();
        this.f4540l = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.FloatingActionButton, i7, i10, new int[0]);
        this.f4531a = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_backgroundTint);
        this.f4532b = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(R$styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f4534e = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_rippleColor);
        this.f4535f = typedArrayObtainStyledAttributes.getInt(R$styleable.FloatingActionButton_fabSize, -1);
        this.f4536g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FloatingActionButton_fabCustomSize, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FloatingActionButton_maxImageSize, 0));
        e eVarA = e.a(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_showMotionSpec);
        e eVarA2 = e.a(context2, typedArrayObtainStyledAttributes, R$styleable.FloatingActionButton_hideMotionSpec);
        m mVarA = m.c(context2, attributeSet, i7, i10, m.f10098m).a();
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
        i0 i0Var = new i0(this);
        this.f4541m = i0Var;
        i0Var.b(attributeSet, i7);
        this.f4542n = new androidx.appcompat.widget.a(this);
        getImpl().o(mVarA);
        getImpl().g(this.f4531a, this.f4532b, this.f4534e, dimensionPixelSize);
        getImpl().f7297k = dimensionPixelSize2;
        o impl = getImpl();
        if (impl.f7295h != dimension) {
            impl.f7295h = dimension;
            impl.k(dimension, impl.f7296i, impl.j);
        }
        o impl2 = getImpl();
        if (impl2.f7296i != dimension2) {
            impl2.f7296i = dimension2;
            impl2.k(impl2.f7295h, dimension2, impl2.j);
        }
        o impl3 = getImpl();
        if (impl3.j != dimension3) {
            impl3.j = dimension3;
            impl3.k(impl3.f7295h, impl3.f7296i, dimension3);
        }
        getImpl().f7299m = eVarA;
        getImpl().f7300n = eVarA2;
        getImpl().f7293f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
