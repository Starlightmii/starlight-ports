package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import i0.o0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import w6.l;
import w6.m;
import w6.x;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f4302q = {R.attr.state_checkable};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f4303r = {R.attr.state_checked};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f4304s = R$style.Widget_MaterialComponents_Button;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f4305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f4306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f4307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f4308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f4309i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4312m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4315p;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4316a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f4316a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f4316a ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private String getA11yClassName() {
        c cVar = this.d;
        return ((cVar == null || !cVar.f4340q) ? Button.class : CompoundButton.class).getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    public final boolean a() {
        c cVar = this.d;
        return (cVar == null || cVar.f4338o) ? false : true;
    }

    public final void b() {
        int i7 = this.f4315p;
        boolean z10 = true;
        if (i7 != 1 && i7 != 2) {
            z10 = false;
        }
        if (z10) {
            setCompoundDrawablesRelative(this.f4309i, null, null, null);
            return;
        }
        if (i7 == 3 || i7 == 4) {
            setCompoundDrawablesRelative(null, null, this.f4309i, null);
        } else if (i7 == 16 || i7 == 32) {
            setCompoundDrawablesRelative(null, this.f4309i, null, null);
        }
    }

    public final void c(boolean z10) {
        Drawable drawable = this.f4309i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f4309i = drawableMutate;
            b0.a.h(drawableMutate, this.f4308h);
            PorterDuff.Mode mode = this.f4307g;
            if (mode != null) {
                b0.a.i(this.f4309i, mode);
            }
            int intrinsicWidth = this.j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f4309i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f4309i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f4309i;
            int i7 = this.f4310k;
            int i10 = this.f4311l;
            drawable2.setBounds(i7, i10, intrinsicWidth + i7, intrinsicHeight + i10);
            this.f4309i.setVisible(true, z10);
        }
        if (z10) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i11 = this.f4315p;
        if (((i11 == 1 || i11 == 2) && drawable3 != this.f4309i) || (((i11 == 3 || i11 == 4) && drawable5 != this.f4309i) || ((i11 == 16 || i11 == 32) && drawable4 != this.f4309i))) {
            b();
        }
    }

    public final void d(int i7, int i10) {
        if (this.f4309i == null || getLayout() == null) {
            return;
        }
        int i11 = this.f4315p;
        if (!(i11 == 1 || i11 == 2) && i11 != 3 && i11 != 4) {
            if (i11 == 16 || i11 == 32) {
                this.f4310k = 0;
                if (i11 == 16) {
                    this.f4311l = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.j;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f4309i.getIntrinsicHeight();
                }
                int textHeight = (((((i10 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f4312m) - getPaddingBottom()) / 2;
                if (this.f4311l != textHeight) {
                    this.f4311l = textHeight;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f4311l = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f4315p;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f4310k = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f4309i.getIntrinsicWidth();
        }
        int textWidth = i7 - getTextWidth();
        WeakHashMap weakHashMap = o0.f6329a;
        int paddingEnd = (((textWidth - getPaddingEnd()) - intrinsicWidth) - this.f4312m) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f4315p == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f4310k != paddingEnd) {
            this.f4310k = paddingEnd;
            c(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.d.f4331g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f4309i;
    }

    public int getIconGravity() {
        return this.f4315p;
    }

    public int getIconPadding() {
        return this.f4312m;
    }

    public int getIconSize() {
        return this.j;
    }

    public ColorStateList getIconTint() {
        return this.f4308h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f4307g;
    }

    public int getInsetBottom() {
        return this.d.f4330f;
    }

    public int getInsetTop() {
        return this.d.f4329e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.d.f4335l;
        }
        return null;
    }

    public m getShapeAppearanceModel() {
        if (a()) {
            return this.d.f4327b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.d.f4334k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.d.f4332h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.d.j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.d.f4333i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f4313n;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            t2.d.u(this, this.d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        c cVar = this.d;
        if (cVar != null && cVar.f4340q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4302q);
        }
        if (this.f4313n) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4303r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f4313n);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.d;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f4340q);
        accessibilityNodeInfo.setChecked(this.f4313n);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.f4316a);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4316a = this.f4313n;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        super.onTextChanged(charSequence, i7, i10, i11);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f4309i != null) {
            if (this.f4309i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        if (!a()) {
            super.setBackgroundColor(i7);
            return;
        }
        c cVar = this.d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i7);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.d;
        cVar.f4338o = true;
        ColorStateList colorStateList = cVar.j;
        MaterialButton materialButton = cVar.f4326a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(cVar.f4333i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i7) {
        setBackgroundDrawable(i7 != 0 ? pa.e.n(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (a()) {
            this.d.f4340q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        c cVar = this.d;
        if (cVar == null || !cVar.f4340q || !isEnabled() || this.f4313n == z10) {
            return;
        }
        this.f4313n = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z11 = this.f4313n;
            if (!materialButtonToggleGroup.f4322f) {
                materialButtonToggleGroup.b(getId(), z11);
            }
        }
        if (this.f4314o) {
            return;
        }
        this.f4314o = true;
        Iterator it = this.f4305e.iterator();
        if (it.hasNext()) {
            throw okio.a.e(it);
        }
        this.f4314o = false;
    }

    public void setCornerRadius(int i7) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f4339p && cVar.f4331g == i7) {
                return;
            }
            cVar.f4331g = i7;
            cVar.f4339p = true;
            l lVarF = cVar.f4327b.f();
            lVarF.c(i7);
            cVar.c(lVarF.a());
        }
    }

    public void setCornerRadiusResource(int i7) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        if (a()) {
            this.d.b(false).k(f2);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f4309i != drawable) {
            this.f4309i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i7) {
        if (this.f4315p != i7) {
            this.f4315p = i7;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i7) {
        if (this.f4312m != i7) {
            this.f4312m = i7;
            setCompoundDrawablePadding(i7);
        }
    }

    public void setIconResource(int i7) {
        setIcon(i7 != 0 ? pa.e.n(getContext(), i7) : null);
    }

    public void setIconSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.j != i7) {
            this.j = i7;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f4308h != colorStateList) {
            this.f4308h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f4307g != mode) {
            this.f4307g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i7) {
        setIconTint(x1.d.q(getContext(), i7));
    }

    public void setInsetBottom(int i7) {
        c cVar = this.d;
        cVar.d(cVar.f4329e, i7);
    }

    public void setInsetTop(int i7) {
        c cVar = this.d;
        cVar.d(i7, cVar.f4330f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f4306f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        a aVar = this.f4306f;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((r7.c) aVar).f8511a).invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f4335l != colorStateList) {
                cVar.f4335l = colorStateList;
                MaterialButton materialButton = cVar.f4326a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(u6.a.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i7) {
        if (a()) {
            setRippleColor(x1.d.q(getContext(), i7));
        }
    }

    @Override // w6.x
    public void setShapeAppearanceModel(m mVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.d.c(mVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (a()) {
            c cVar = this.d;
            cVar.f4337n = z10;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f4334k != colorStateList) {
                cVar.f4334k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i7) {
        if (a()) {
            setStrokeColor(x1.d.q(getContext(), i7));
        }
    }

    public void setStrokeWidth(int i7) {
        if (a()) {
            c cVar = this.d;
            if (cVar.f4332h != i7) {
                cVar.f4332h = i7;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i7) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.d;
        if (cVar.j != colorStateList) {
            cVar.j = colorStateList;
            if (cVar.b(false) != null) {
                b0.a.h(cVar.b(false), cVar.j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.d;
        if (cVar.f4333i != mode) {
            cVar.f4333i = mode;
            if (cVar.b(false) == null || cVar.f4333i == null) {
                return;
            }
            b0.a.i(cVar.b(false), cVar.f4333i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i7) {
        super.setTextAlignment(i7);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f4313n);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4304s;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.f4305e = new LinkedHashSet();
        this.f4313n = false;
        this.f4314o = false;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialButton, i7, i10, new int[0]);
        this.f4312m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_iconPadding, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.MaterialButton_iconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f4307g = ViewUtils.parseTintMode(i11, mode);
        this.f4308h = z7.d.e(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_iconTint);
        this.f4309i = z7.d.i(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_icon);
        this.f4315p = typedArrayObtainStyledAttributes.getInteger(R$styleable.MaterialButton_iconGravity, 1);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_iconSize, 0);
        c cVar = new c(this, m.b(context2, attributeSet, i7, i10).a());
        this.d = cVar;
        cVar.f4328c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        cVar.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        cVar.f4329e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        cVar.f4330f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        int i12 = R$styleable.MaterialButton_cornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, -1);
            cVar.f4331g = dimensionPixelSize;
            l lVarF = cVar.f4327b.f();
            lVarF.c(dimensionPixelSize);
            cVar.c(lVarF.a());
            cVar.f4339p = true;
        }
        cVar.f4332h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        cVar.f4333i = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), mode);
        cVar.j = z7.d.e(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_backgroundTint);
        cVar.f4334k = z7.d.e(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_strokeColor);
        cVar.f4335l = z7.d.e(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_rippleColor);
        cVar.f4340q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        cVar.f4342s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        WeakHashMap weakHashMap = o0.f6329a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.MaterialButton_android_background)) {
            cVar.f4338o = true;
            setSupportBackgroundTintList(cVar.j);
            setSupportBackgroundTintMode(cVar.f4333i);
        } else {
            cVar.e();
        }
        setPaddingRelative(paddingStart + cVar.f4328c, paddingTop + cVar.f4329e, paddingEnd + cVar.d, paddingBottom + cVar.f4330f);
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(this.f4312m);
        c(this.f4309i != null);
    }
}
