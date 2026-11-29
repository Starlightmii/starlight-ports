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
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import i0.o0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import pa.e;
import s6.a;
import s6.b;
import s6.c;
import s6.d;
import s6.i;
import s6.k;
import s6.l;
import s6.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends d> extends ProgressBar {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f4645l = R$style.Widget_MaterialComponents_ProgressIndicator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4648c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f4652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4653i;
    public final c j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f4654k;

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(a7.a.a(context, attributeSet, i7, f4645l), attributeSet, i7);
        this.f4650f = false;
        this.f4651g = 4;
        this.f4652h = new b(this, 0);
        this.f4653i = new b(this, 1);
        this.j = new c(this, 0);
        this.f4654k = new c(this, 1);
        Context context2 = getContext();
        this.f4646a = a(context2, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.BaseProgressIndicator, i7, i10, new int[0]);
        typedArrayObtainStyledAttributes.getInt(R$styleable.BaseProgressIndicator_showDelay, -1);
        this.d = Math.min(typedArrayObtainStyledAttributes.getInt(R$styleable.BaseProgressIndicator_minHideDelay, -1), TarArchiveEntry.MILLIS_PER_SECOND);
        typedArrayObtainStyledAttributes.recycle();
        this.f4649e = new a();
        this.f4648c = true;
    }

    private l getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f9021l;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f9003l;
    }

    public abstract d a(Context context, AttributeSet attributeSet);

    public void b(int i7) {
        if (!isIndeterminate()) {
            super.setProgress(i7);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.f4647b = i7;
            this.f4650f = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f4649e;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().f9022m.n();
                    return;
                }
            }
            getIndeterminateDrawable();
            this.j.a();
        }
    }

    public final boolean c() {
        WeakHashMap weakHashMap = o0.f6329a;
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f4646a.f8982f;
    }

    public int[] getIndicatorColor() {
        return this.f4646a.f8980c;
    }

    public int getShowAnimationBehavior() {
        return this.f4646a.f8981e;
    }

    public int getTrackColor() {
        return this.f4646a.d;
    }

    public int getTrackCornerRadius() {
        return this.f4646a.f8979b;
    }

    public int getTrackThickness() {
        return this.f4646a.f8978a;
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
            getIndeterminateDrawable().f9022m.m(this.j);
        }
        i progressDrawable = getProgressDrawable();
        c cVar = this.f4654k;
        if (progressDrawable != null) {
            i progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f9015f == null) {
                progressDrawable2.f9015f = new ArrayList();
            }
            if (!progressDrawable2.f9015f.contains(cVar)) {
                progressDrawable2.f9015f.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            m indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f9015f == null) {
                indeterminateDrawable.f9015f = new ArrayList();
            }
            if (!indeterminateDrawable.f9015f.contains(cVar)) {
                indeterminateDrawable.f9015f.add(cVar);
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
        removeCallbacks(this.f4653i);
        removeCallbacks(this.f4652h);
        ((k) getCurrentDrawable()).e(false, false, false);
        m indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.f4654k;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().g(cVar);
            getIndeterminateDrawable().f9022m.r();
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
    public final synchronized void onMeasure(int i7, int i10) {
        try {
            super.onMeasure(i7, i10);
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
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        boolean z10 = i7 == 0;
        if (this.f4648c) {
            ((k) getCurrentDrawable()).e(c(), false, z10);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (this.f4648c) {
            ((k) getCurrentDrawable()).e(c(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(a aVar) {
        this.f4649e = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f9013c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f9013c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i7) {
        this.f4646a.f8982f = i7;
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
                ((m) kVar2).f9022m.p();
            }
            this.f4650f = false;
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
            iArr = new int[]{e.j(getContext(), R$attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f4646a.f8980c = iArr;
        getIndeterminateDrawable().f9022m.l();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i7) {
        if (isIndeterminate()) {
            return;
        }
        b(i7);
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

    public void setShowAnimationBehavior(int i7) {
        this.f4646a.f8981e = i7;
        invalidate();
    }

    public void setTrackColor(int i7) {
        d dVar = this.f4646a;
        if (dVar.d != i7) {
            dVar.d = i7;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i7) {
        d dVar = this.f4646a;
        if (dVar.f8979b != i7) {
            dVar.f8979b = Math.min(i7, dVar.f8978a / 2);
        }
    }

    public void setTrackThickness(int i7) {
        d dVar = this.f4646a;
        if (dVar.f8978a != i7) {
            dVar.f8978a = i7;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i7) {
        if (i7 != 0 && i7 != 4 && i7 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f4651g = i7;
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
