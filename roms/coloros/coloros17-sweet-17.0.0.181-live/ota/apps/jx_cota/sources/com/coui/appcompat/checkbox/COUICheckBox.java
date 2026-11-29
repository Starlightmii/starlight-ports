package com.coui.appcompat.checkbox;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.activity.f;
import androidx.appcompat.app.g0;
import androidx.appcompat.widget.AppCompatButton;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.util.concurrent.atomic.AtomicBoolean;
import l5.c;
import z.h;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public class COUICheckBox extends AppCompatButton implements Checkable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f3102o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f3103p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f3104q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Rect f3105r;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f3108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l5.b f3109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3110i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f3111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f3112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AccessibilityManager f3113m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3114n;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3115a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("CompoundButton.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" state=");
            return okio.a.l(sb, this.f3115a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeValue(Integer.valueOf(this.f3115a));
        }
    }

    static {
        f3102o = w4.a.f10032b || Log.isLoggable("COUICheckBox", 3);
        f3103p = new int[]{R$attr.coui_state_allSelect};
        f3104q = new int[]{R$attr.coui_state_partSelect};
        f3105r = new Rect();
    }

    public COUICheckBox(Context context) {
        this(context, null);
    }

    public static void a(COUICheckBox cOUICheckBox, Drawable drawable) {
        cOUICheckBox.setButtonDrawable(drawable);
        int i7 = cOUICheckBox.f3106e;
        if (i7 == 1) {
            drawable.setState(f3104q);
        } else if (i7 == 2) {
            drawable.setState(f3103p);
        }
        drawable.jumpToCurrentState();
        int i10 = cOUICheckBox.f3106e;
        cOUICheckBox.f3106e = -1;
        cOUICheckBox.setState(i10);
    }

    private CharSequence getButtonStateDescription() {
        int i7 = this.d;
        if (i7 == 2) {
            return getContext().getResources().getString(R$string.coui_accessibility_checked);
        }
        return i7 == 0 ? getContext().getResources().getString(R$string.coui_accessibility_unchecked) : getContext().getResources().getString(R$string.coui_accessibility_partchecked);
    }

    public final void b(int i7) {
        int i10;
        if (i7 == 0) {
            i10 = isEnabled() ? R$drawable.coui_btn_check_off_normal : R$drawable.coui_btn_check_off_disabled;
        } else if (i7 == 1) {
            i10 = isEnabled() ? R$drawable.coui_btn_part_check_on_normal : R$drawable.coui_btn_part_check_on_disabled;
        } else if (i7 != 2) {
            i10 = -1;
        } else {
            i10 = isEnabled() ? R$drawable.coui_btn_check_on_normal : R$drawable.coui_btn_check_on_disabled;
        }
        if (i10 != -1) {
            setButtonDrawable(i10);
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            setHovered(true);
        }
        if (motionEvent.getActionMasked() == 10) {
            setHovered(false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        Drawable drawable = this.f3111k;
        Rect rect = f3105r;
        if (drawable != null) {
            int gravity = getGravity() & 112;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (gravity != 16) {
                height = gravity != 80 ? 0 : getHeight() - intrinsicHeight;
            } else {
                height = (getHeight() - intrinsicHeight) / 2;
            }
            rect.set(getLayoutDirection() == 1 ? (getWidth() - intrinsicWidth) - getPaddingRight() : getPaddingLeft(), height, getLayoutDirection() == 1 ? getWidth() - getPaddingRight() : intrinsicWidth + getPaddingLeft(), intrinsicHeight + height);
        }
        if (isFocusable() || isClickable()) {
            this.f3109h.f6968a.f6990f = true;
        } else {
            this.f3109h.f6968a.f6990f = false;
        }
        this.f3108g.setBounds(rect);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f3111k != null) {
            this.f3111k.setState(getDrawableState());
            invalidate();
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.CompoundButton";
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawable;
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (getLayoutDirection() == 1 || (drawable = this.f3111k) == null) {
            return compoundPaddingLeft;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() + compoundPaddingLeft;
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.f3114n : intrinsicWidth;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable;
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (getLayoutDirection() != 1 || (drawable = this.f3111k) == null) {
            return compoundPaddingRight;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() + compoundPaddingRight;
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.f3114n : intrinsicWidth;
    }

    @ViewDebug.ExportedProperty
    public int getState() {
        return this.d;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return getState() == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3111k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        if (getState() == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3104q);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3103p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.f3111k;
        if (drawable != null) {
            Rect rect = f3105r;
            drawable.setBounds(rect);
            drawable.draw(canvas);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.d == 2) {
            accessibilityEvent.setChecked(true);
        } else {
            accessibilityEvent.setChecked(false);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        if (this.d == 2) {
            accessibilityNodeInfo.setChecked(true);
        } else {
            accessibilityNodeInfo.setChecked(false);
        }
        accessibilityNodeInfo.setClassName("android.widget.CompoundButton");
        accessibilityNodeInfo.setStateDescription(getButtonStateDescription());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.f3115a);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3115a = 0;
        savedState.f3115a = getState();
        return savedState;
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.f3108g;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.f(new ColorDrawable(0));
        } else {
            cVar.f(drawable);
        }
    }

    public void setButtonDrawable(int i7) {
        Drawable drawableA;
        if (i7 == 0 || i7 != this.f3107f) {
            this.f3107f = i7;
            if (i7 != 0) {
                Resources resources = getResources();
                int i10 = this.f3107f;
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = n.f10869a;
                drawableA = h.a(resources, i10, theme);
            } else {
                drawableA = null;
            }
            setButtonDrawable(drawableA);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (z10) {
            setState(2);
        } else {
            setState(0);
        }
    }

    public void setOnStateChangeListener(a aVar) {
        this.f3112l = aVar;
    }

    public void setState(int i7) {
        if (this.f3106e != -1) {
            this.f3106e = i7;
            b(i7);
            return;
        }
        if (this.d != i7) {
            this.d = i7;
            refreshDrawableState();
            if (this.j) {
                return;
            }
            this.j = true;
            a aVar = this.f3112l;
            if (aVar != null) {
                aVar.f(this.d);
            }
            this.j = false;
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
            if (this.f3113m == null) {
                this.f3113m = (AccessibilityManager) getContext().getSystemService("accessibility");
            }
            if (this.f3113m.isEnabled()) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(2048);
                accessibilityEventObtain.setContentChangeTypes(64);
                sendAccessibilityEventUnchecked(accessibilityEventObtain);
            }
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setState(this.d >= 2 ? 0 : 2);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3111k;
    }

    public COUICheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCheckBoxStyle);
    }

    public COUICheckBox(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3110i = new AtomicBoolean(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBox, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICheckBox_couiAsyncLoad, false);
        int i10 = R$styleable.COUICheckBox_couiButton;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICheckBox_couiCheckBoxState, 0);
        this.f3106e = integer;
        if (f3102o) {
            StringBuilder sb = new StringBuilder("asyncLoad = ");
            sb.append(z10);
            sb.append(" drawable check = ");
            sb.append(resourceId == R$drawable.coui_checkbox_state);
            sb.append(" thread check = ");
            sb.append(Looper.getMainLooper() == Looper.myLooper());
            Log.d("COUICheckBox", sb.toString());
        }
        if (z10 && resourceId == R$drawable.coui_checkbox_state && Looper.getMainLooper() == Looper.myLooper()) {
            Runnable fVar = new f(this, attributeSet, i7);
            g0.d(0).o(fVar);
            postDelayed(fVar, 100L);
            b(this.f3106e);
        } else {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i10);
            if (drawable != null) {
                setButtonDrawable(drawable);
                this.f3106e = -1;
                setState(integer);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        l5.b bVar = new l5.b(getContext());
        this.f3109h = bVar;
        bVar.i(l5.b.h(getContext(), 1));
        c cVar = new c(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.f3109h});
        this.f3108g = cVar;
        super.setBackground(cVar);
        setForceDarkAllowed(false);
        this.f3114n = getContext().getResources().getDimensionPixelSize(R$dimen.coui_checkbox_margin_between_text_drawable);
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.f3111k;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f3111k);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.f3111k = drawable;
            drawable.setState(null);
            setMinHeight(this.f3111k.getIntrinsicHeight());
        }
        refreshDrawableState();
    }
}
