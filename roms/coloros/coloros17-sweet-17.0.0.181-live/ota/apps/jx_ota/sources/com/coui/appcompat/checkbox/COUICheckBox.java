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
import androidx.appcompat.app.a0;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.c4;
import androidx.view.f;
import com.oplus.otaui.questionnaire.QuestionnaireEntryActivity;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import s2.c;
import t.h;
import t.m;

/* JADX INFO: loaded from: classes.dex */
public class COUICheckBox extends AppCompatButton implements Checkable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f3406u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f3407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f3408w;
    public static final Rect x;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f3411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s2.b f3412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3414j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f3415p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f3416r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AccessibilityManager f3417s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3418t;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3419a;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CompoundButton.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" state=");
            return dc.a.h(sb2, this.f3419a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeValue(Integer.valueOf(this.f3419a));
        }
    }

    static {
        f3406u = e2.a.f8630b || Log.isLoggable("COUICheckBox", 3);
        f3407v = new int[]{R$attr.coui_state_allSelect};
        f3408w = new int[]{R$attr.coui_state_partSelect};
        x = new Rect();
    }

    public COUICheckBox(Context context) {
        this(context, null);
    }

    public static void a(COUICheckBox cOUICheckBox, Drawable drawable) {
        cOUICheckBox.setButtonDrawable(drawable);
        int i9 = cOUICheckBox.f3409e;
        if (i9 == 1) {
            drawable.setState(f3408w);
        } else if (i9 == 2) {
            drawable.setState(f3407v);
        }
        drawable.jumpToCurrentState();
        int i10 = cOUICheckBox.f3409e;
        cOUICheckBox.f3409e = -1;
        cOUICheckBox.setState(i10);
    }

    private CharSequence getButtonStateDescription() {
        int i9 = this.d;
        if (i9 == 2) {
            return getContext().getResources().getString(R$string.coui_accessibility_checked);
        }
        return i9 == 0 ? getContext().getResources().getString(R$string.coui_accessibility_unchecked) : getContext().getResources().getString(R$string.coui_accessibility_partchecked);
    }

    public final void b(int i9) {
        int i10;
        if (i9 == 0) {
            i10 = isEnabled() ? R$drawable.coui_btn_check_off_normal : R$drawable.coui_btn_check_off_disabled;
        } else if (i9 == 1) {
            i10 = isEnabled() ? R$drawable.coui_btn_part_check_on_normal : R$drawable.coui_btn_part_check_on_disabled;
        } else if (i9 != 2) {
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
        Drawable drawable = this.f3415p;
        Rect rect = x;
        if (drawable != null) {
            int gravity = getGravity() & 112;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (gravity != 16) {
                height = gravity != 80 ? 0 : getHeight() - intrinsicHeight;
            } else {
                height = (getHeight() - intrinsicHeight) / 2;
            }
            rect.set(c4.a(this) ? (getWidth() - intrinsicWidth) - getPaddingRight() : getPaddingLeft(), height, c4.a(this) ? getWidth() - getPaddingRight() : intrinsicWidth + getPaddingLeft(), intrinsicHeight + height);
        }
        if (isFocusable() || isClickable()) {
            this.f3412h.f12937a.f12956f = true;
        } else {
            this.f3412h.f12937a.f12956f = false;
        }
        this.f3411g.setBounds(rect);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f3415p != null) {
            this.f3415p.setState(getDrawableState());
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
        if (c4.a(this) || (drawable = this.f3415p) == null) {
            return compoundPaddingLeft;
        }
        int intrinsicWidth = compoundPaddingLeft + drawable.getIntrinsicWidth();
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.f3418t : intrinsicWidth;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable;
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (!c4.a(this) || (drawable = this.f3415p) == null) {
            return compoundPaddingRight;
        }
        int intrinsicWidth = compoundPaddingRight + drawable.getIntrinsicWidth();
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.f3418t : intrinsicWidth;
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
        Drawable drawable = this.f3415p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (getState() == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3408w);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3407v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.f3415p;
        if (drawable != null) {
            Rect rect = x;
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
        setState(savedState.f3419a);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3419a = 0;
        savedState.f3419a = getState();
        return savedState;
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.f3411g;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.e(new ColorDrawable(0));
        } else {
            cVar.e(drawable);
        }
    }

    public void setButtonDrawable(int i9) {
        Drawable drawableA;
        if (i9 == 0 || i9 != this.f3410f) {
            this.f3410f = i9;
            if (i9 != 0) {
                Resources resources = getResources();
                int i10 = this.f3410f;
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = m.f13107a;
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
        this.f3416r = aVar;
    }

    public void setState(int i9) {
        if (this.f3409e != -1) {
            this.f3409e = i9;
            b(i9);
            return;
        }
        if (this.d != i9) {
            this.d = i9;
            refreshDrawableState();
            if (this.f3414j) {
                return;
            }
            this.f3414j = true;
            a aVar = this.f3416r;
            if (aVar != null) {
                Pattern pattern = QuestionnaireEntryActivity.f8293f0;
                ((QuestionnaireEntryActivity) ((ra.a) aVar).f12797a).u0();
            }
            this.f3414j = false;
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
            if (this.f3417s == null) {
                this.f3417s = (AccessibilityManager) getContext().getSystemService("accessibility");
            }
            if (this.f3417s.isEnabled()) {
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
        return super.verifyDrawable(drawable) || drawable == this.f3415p;
    }

    public COUICheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCheckBoxStyle);
    }

    public COUICheckBox(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3413i = new AtomicBoolean(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBox, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICheckBox_couiAsyncLoad, false);
        int i10 = R$styleable.COUICheckBox_couiButton;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICheckBox_couiCheckBoxState, 0);
        this.f3409e = integer;
        if (f3406u) {
            StringBuilder sb2 = new StringBuilder("asyncLoad = ");
            sb2.append(z10);
            sb2.append(" drawable check = ");
            sb2.append(resourceId == R$drawable.coui_checkbox_state);
            sb2.append(" thread check = ");
            sb2.append(Looper.getMainLooper() == Looper.myLooper());
            Log.d("COUICheckBox", sb2.toString());
        }
        if (z10 && resourceId == R$drawable.coui_checkbox_state && Looper.getMainLooper() == Looper.myLooper()) {
            Runnable fVar = new f(this, attributeSet, i9);
            a0.e(0).n(fVar);
            postDelayed(fVar, 100L);
            b(this.f3409e);
        } else {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i10);
            if (drawable != null) {
                setButtonDrawable(drawable);
                this.f3409e = -1;
                setState(integer);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        s2.b bVar = new s2.b(getContext());
        this.f3412h = bVar;
        bVar.j(s2.b.i(1, getContext()));
        c cVar = new c(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.f3412h});
        this.f3411g = cVar;
        super.setBackground(cVar);
        setForceDarkAllowed(false);
        this.f3418t = getContext().getResources().getDimensionPixelSize(R$dimen.coui_checkbox_margin_between_text_drawable);
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.f3415p;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f3415p);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.f3415p = drawable;
            drawable.setState(null);
            setMinHeight(this.f3415p.getIntrinsicHeight());
        }
        refreshDrawableState();
    }
}
