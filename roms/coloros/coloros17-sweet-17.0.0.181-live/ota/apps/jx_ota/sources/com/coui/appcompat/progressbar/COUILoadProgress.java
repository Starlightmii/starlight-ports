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
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.coui.appcompat.preference.COUILoadInstallProgressPreference;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadProgress extends AppCompatButton {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f4424w = {R$attr.coui_state_default};
    public static final int[] x = {R$attr.coui_state_wait};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4425y = {R$attr.coui_state_fail};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4426z = {R$attr.coui_state_ing};
    public final androidx.dynamicanimation.animation.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4432j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f4433p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f4434r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4435s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public m f4436t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public m f4437u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g1.i f4438v;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new n();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4440b;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CompoundButton.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" mState = ");
            sb2.append(this.f4439a);
            sb2.append(" mProgress = ");
            return dc.a.h(sb2, this.f4440b, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeValue(Integer.valueOf(this.f4439a));
            parcel.writeValue(Integer.valueOf(this.f4440b));
        }
    }

    public COUILoadProgress(Context context) {
        this(context, null);
    }

    public final void a() {
        g1.i iVar = this.f4438v;
        if (iVar == null || !iVar.f9042i) {
            return;
        }
        this.f4430h = false;
        if (iVar.l()) {
            this.f4438v.o();
        } else {
            this.f4438v.c();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f4433p != null) {
            this.f4433p.setState(getDrawableState());
            invalidate();
        }
    }

    public int getMax() {
        return this.f4429g;
    }

    public int getProgress() {
        return this.f4428f;
    }

    public int getState() {
        return this.f4427e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f4433p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (getState() == 0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4424w);
        }
        if (getState() == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4426z);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, x);
        }
        if (getState() == 3) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4425y);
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
        setState(savedState.f4439a);
        setProgress(savedState.f4440b);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        setFreezesText(true);
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4439a = getState();
        savedState.f4440b = this.f4428f;
        return savedState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        if (i9 == 8 || i9 == 4) {
            a();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        int i9 = this.f4427e;
        if (i9 == 0) {
            setState(1);
        } else if (i9 == 1) {
            setState(2);
        } else if (i9 == 2 || i9 == 3) {
            setState(1);
        }
        return super.performClick();
    }

    public void setButtonDrawable(int i9) {
        if (i9 == 0 || i9 != this.f4432j) {
            this.f4432j = i9;
            setButtonDrawable(i9 != 0 ? getResources().getDrawable(this.f4432j) : null);
        }
    }

    public void setMax(int i9) {
        if (i9 < 0) {
            i9 = 0;
        }
        if (i9 != this.f4429g) {
            this.f4429g = i9;
            if (this.f4428f > i9) {
                this.f4428f = i9;
            }
            invalidate();
        }
    }

    public void setOnStateChangeListener(m mVar) {
        this.f4436t = mVar;
    }

    public void setOnStateChangeWidgetListener(m mVar) {
        this.f4437u = mVar;
    }

    public void setProgress(int i9) {
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = this.f4429g;
        if (i9 > i10) {
            i9 = i10;
        }
        int i11 = this.f4428f;
        if (i9 != i11) {
            this.f4428f = i9;
        }
        if (this.f4438v == null) {
            this.f4438v = new g1.i(Float.valueOf(this.f4431i), this.d);
            g1.j jVar = new g1.j();
            jVar.a(0.0f);
            jVar.b(1.0f);
            g1.i iVar = this.f4438v;
            iVar.x = jVar;
            iVar.a(new k(this, 0));
        }
        g1.i iVar2 = this.f4438v;
        if (iVar2.f9042i) {
            this.f4430h = true;
            iVar2.k(this.f4428f * 1.0f);
            return;
        }
        float f3 = i11 * 1.0f;
        this.f4431i = f3;
        if (Math.abs(f3 - this.f4428f) <= 1.0E-7f) {
            this.f4430h = false;
            invalidate();
            return;
        }
        this.f4438v.j(this.f4431i);
        this.f4438v.k(this.f4428f * 1.0f);
        g1.i iVar3 = this.f4438v;
        iVar3.c = 0.0f;
        iVar3.p();
        this.f4430h = true;
    }

    public void setState(int i9) {
        if (this.f4427e != i9) {
            this.f4427e = i9;
            refreshDrawableState();
            if (this.f4435s) {
                return;
            }
            this.f4435s = true;
            m mVar = this.f4436t;
            if (mVar != null) {
                ((COUILoadInstallProgressPreference) ((j8.b) mVar).f10401b).getClass();
            }
            m mVar2 = this.f4437u;
            if (mVar2 != null) {
                ((COUILoadInstallProgressPreference) ((j8.b) mVar2).f10401b).getClass();
            }
            this.f4435s = false;
        }
    }

    public void setVisualProgressAnimationListener(l lVar) {
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4433p;
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLoadProgressStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUILoadProgress(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        int i10 = R$style.Widget_COUI_COUILoadProgress;
        this.d = new androidx.dynamicanimation.animation.f(this);
        this.f4430h = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i9, i10);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUILoadProgress_couiState, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setProgress(typedArrayObtainStyledAttributes.getInt(R$styleable.COUILoadProgress_couiProgress, this.f4428f));
        setState(integer);
        typedArrayObtainStyledAttributes.recycle();
        this.f4428f = 0;
        this.f4429g = 100;
        WeakHashMap weakHashMap = t0.f1408a;
        if (e0.c(this) == 0) {
            e0.s(this, 1);
        }
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.f4433p;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f4433p);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.f4433p = drawable;
            this.f4434r = drawable.getConstantState().newDrawable();
            this.f4433p.setState(null);
            setMinHeight(this.f4433p.getIntrinsicHeight());
            refreshDrawableState();
            return;
        }
        this.f4433p = null;
        this.f4434r = null;
        this.f4432j = 0;
    }
}
