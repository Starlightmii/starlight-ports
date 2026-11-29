package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadProgress extends AppCompatButton {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f3604o = {R$attr.coui_state_default};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f3605p = {R$attr.coui_state_wait};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f3606q = {R$attr.coui_state_fail};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f3607r = {R$attr.coui_state_ing};
    public final l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3612i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f3613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f3614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3615m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y3.h f3616n;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3618b;

        public final String toString() {
            StringBuilder sb = new StringBuilder("CompoundButton.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" mState = ");
            sb.append(this.f3617a);
            sb.append(" mProgress = ");
            return okio.a.l(sb, this.f3618b, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeValue(Integer.valueOf(this.f3617a));
            parcel.writeValue(Integer.valueOf(this.f3618b));
        }
    }

    public COUILoadProgress(Context context) {
        this(context, null);
    }

    public final void a() {
        y3.h hVar = this.f3616n;
        if (hVar == null || !hVar.f10770h) {
            return;
        }
        this.f3611h = false;
        if (hVar.l()) {
            this.f3616n.o();
        } else {
            this.f3616n.c();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f3613k != null) {
            this.f3613k.setState(getDrawableState());
            invalidate();
        }
    }

    public int getMax() {
        return this.f3610g;
    }

    public int getProgress() {
        return this.f3609f;
    }

    public int getState() {
        return this.f3608e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3613k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        if (getState() == 0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3604o);
        }
        if (getState() == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3607r);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3605p);
        }
        if (getState() == 3) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3606q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        a();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.f3617a);
        setProgress(savedState.f3618b);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        setFreezesText(true);
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3617a = getState();
        savedState.f3618b = this.f3609f;
        return savedState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 == 8 || i7 == 4) {
            a();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        int i7 = this.f3608e;
        if (i7 == 0) {
            setState(1);
        } else if (i7 == 1) {
            setState(2);
        } else if (i7 == 2 || i7 == 3) {
            setState(1);
        }
        return super.performClick();
    }

    public void setButtonDrawable(int i7) {
        if (i7 == 0 || i7 != this.j) {
            this.j = i7;
            setButtonDrawable(i7 != 0 ? getResources().getDrawable(this.j) : null);
        }
    }

    public void setMax(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 != this.f3610g) {
            this.f3610g = i7;
            if (this.f3609f > i7) {
                this.f3609f = i7;
            }
            invalidate();
        }
    }

    public void setOnStateChangeListener(o oVar) {
    }

    public void setOnStateChangeWidgetListener(o oVar) {
    }

    public void setProgress(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        int i10 = this.f3610g;
        if (i7 > i10) {
            i7 = i10;
        }
        int i11 = this.f3609f;
        if (i7 != i11) {
            this.f3609f = i7;
        }
        if (this.f3616n == null) {
            this.f3616n = new y3.h(Float.valueOf(this.f3612i), this.d);
            y3.i iVar = new y3.i();
            iVar.a(0.0f);
            iVar.b(1.0f);
            y3.h hVar = this.f3616n;
            hVar.f10778y = iVar;
            hVar.a(new m(0, this));
        }
        y3.h hVar2 = this.f3616n;
        if (hVar2.f10770h) {
            this.f3611h = true;
            hVar2.k(this.f3609f * 1.0f);
            return;
        }
        float f2 = i11 * 1.0f;
        this.f3612i = f2;
        if (Math.abs(f2 - this.f3609f) <= 1.0E-7f) {
            this.f3611h = false;
            invalidate();
            return;
        }
        this.f3616n.j(this.f3612i);
        this.f3616n.k(this.f3609f * 1.0f);
        y3.h hVar3 = this.f3616n;
        hVar3.f10766c = 0.0f;
        hVar3.p();
        this.f3611h = true;
    }

    public void setState(int i7) {
        if (this.f3608e != i7) {
            this.f3608e = i7;
            refreshDrawableState();
            if (this.f3615m) {
                return;
            }
            this.f3615m = false;
        }
    }

    public void setVisualProgressAnimationListener(n nVar) {
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3613k;
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLoadProgressStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUILoadProgress(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        int i10 = R$style.Widget_COUI_COUILoadProgress;
        this.d = new l(this, 0);
        this.f3611h = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i7, i10);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUILoadProgress_couiState, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setProgress(typedArrayObtainStyledAttributes.getInt(R$styleable.COUILoadProgress_couiProgress, this.f3609f));
        setState(integer);
        typedArrayObtainStyledAttributes.recycle();
        this.f3609f = 0;
        this.f3610g = 100;
        WeakHashMap weakHashMap = o0.f6329a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.f3613k;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f3613k);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.f3613k = drawable;
            this.f3614l = drawable.getConstantState().newDrawable();
            this.f3613k.setState(null);
            setMinHeight(this.f3613k.getIntrinsicHeight());
            refreshDrawableState();
            return;
        }
        this.f3613k = null;
        this.f3614l = null;
        this.j = 0;
    }
}
