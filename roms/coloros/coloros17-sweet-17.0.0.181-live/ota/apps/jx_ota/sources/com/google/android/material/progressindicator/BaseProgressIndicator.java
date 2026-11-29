package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import e6.a;
import e6.b;
import e6.c;
import e6.d;
import e6.i;
import e6.k;
import e6.l;
import e6.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends d> extends ProgressBar {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f5666r = R$style.Widget_MaterialComponents_ProgressIndicator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5668b;
    public final boolean c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f5669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f5672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f5673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f5674j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f5675p;

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(m6.a.a(context, attributeSet, i9, f5666r), attributeSet, i9);
        this.f5670f = false;
        this.f5671g = 4;
        this.f5672h = new b(this, 0);
        this.f5673i = new b(this, 1);
        this.f5674j = new c(this, 0);
        this.f5675p = new c(this, 1);
        Context context2 = getContext();
        this.f5667a = a(context2, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.BaseProgressIndicator, i9, i10, new int[0]);
        typedArrayObtainStyledAttributes.getInt(R$styleable.BaseProgressIndicator_showDelay, -1);
        this.d = Math.min(typedArrayObtainStyledAttributes.getInt(R$styleable.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayObtainStyledAttributes.recycle();
        this.f5669e = new a();
        this.c = true;
    }

    private l getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f8680r;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f8662r;
    }

    public abstract d a(Context context, AttributeSet attributeSet);

    public void b(int i9) {
        if (!isIndeterminate()) {
            super.setProgress(i9);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.f5668b = i9;
            this.f5670f = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f5669e;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().f8681s.s();
                    return;
                }
            }
            getIndeterminateDrawable();
            this.f5674j.a();
        }
    }

    public final boolean c() {
        WeakHashMap weakHashMap = t0.f1408a;
        if (h0.b(this) && getWindowVisibility() == 0) {
            View view = this;
            while (view.getVisibility() == 0) {
                Object parent = view.getParent();
                if (parent == null) {
                    if (getWindowVisibility() == 0) {
                    }
                } else if (parent instanceof View) {
                    view = (View) parent;
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f5667a.f8641f;
    }

    public int[] getIndicatorColor() {
        return this.f5667a.c;
    }

    public int getShowAnimationBehavior() {
        return this.f5667a.f8640e;
    }

    public int getTrackColor() {
        return this.f5667a.d;
    }

    public int getTrackCornerRadius() {
        return this.f5667a.f8639b;
    }

    public int getTrackThickness() {
        return this.f5667a.f8638a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f8681s.r(this.f5674j);
        }
        i progressDrawable = getProgressDrawable();
        c cVar = this.f5675p;
        if (progressDrawable != null) {
            i progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f8673f == null) {
                progressDrawable2.f8673f = new ArrayList();
            }
            if (!progressDrawable2.f8673f.contains(cVar)) {
                progressDrawable2.f8673f.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            m indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f8673f == null) {
                indeterminateDrawable.f8673f = new ArrayList();
            }
            if (!indeterminateDrawable.f8673f.contains(cVar)) {
                indeterminateDrawable.f8673f.add(cVar);
            }
        }
        if (c()) {
            if (this.d > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f5673i);
        removeCallbacks(this.f5672h);
        ((k) getCurrentDrawable()).e(false, false, false);
        m indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.f5675p;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().g(cVar);
            getIndeterminateDrawable().f8681s.v();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().g(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i9, int i10) {
        try {
            super.onMeasure(i9, i10);
            l currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            int iE = currentDrawingDelegate.e();
            int iD = currentDrawingDelegate.d();
            setMeasuredDimension(iE < 0 ? getMeasuredWidth() : iE + getPaddingLeft() + getPaddingRight(), iD < 0 ? getMeasuredHeight() : iD + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        boolean z10 = i9 == 0;
        if (this.c) {
            ((k) getCurrentDrawable()).e(c(), false, z10);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        if (this.c) {
            ((k) getCurrentDrawable()).e(c(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(a aVar) {
        this.f5669e = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i9) {
        this.f5667a.f8641f = i9;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            k kVar = (k) getCurrentDrawable();
            if (kVar != null) {
                kVar.e(false, false, false);
            }
            super.setIndeterminate(z10);
            k kVar2 = (k) getCurrentDrawable();
            if (kVar2 != null) {
                kVar2.e(c(), false, false);
            }
            if ((kVar2 instanceof m) && c()) {
                ((m) kVar2).f8681s.t();
            }
            this.f5670f = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof m)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((k) drawable).e(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{e9.a.x(getContext(), R$attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f5667a.c = iArr;
        getIndeterminateDrawable().f8681s.n();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i9) {
        if (isIndeterminate()) {
            return;
        }
        b(i9);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof i)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            i iVar = (i) drawable;
            iVar.e(false, false, false);
            super.setProgressDrawable(iVar);
            iVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i9) {
        this.f5667a.f8640e = i9;
        invalidate();
    }

    public void setTrackColor(int i9) {
        d dVar = this.f5667a;
        if (dVar.d != i9) {
            dVar.d = i9;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i9) {
        d dVar = this.f5667a;
        if (dVar.f8639b != i9) {
            dVar.f8639b = Math.min(i9, dVar.f8638a / 2);
        }
    }

    public void setTrackThickness(int i9) {
        d dVar = this.f5667a;
        if (dVar.f8638a != i9) {
            dVar.f8638a = i9;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i9) {
        if (i9 != 0 && i9 != 4 && i9 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f5671g = i9;
    }

    @Override // android.widget.ProgressBar
    public m getIndeterminateDrawable() {
        return (m) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public i getProgressDrawable() {
        return (i) super.getProgressDrawable();
    }
}
