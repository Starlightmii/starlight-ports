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
import androidx.core.view.f0;
import androidx.core.view.t0;
import androidx.core.widget.q;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import i6.l;
import i6.m;
import i6.w;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import r.g;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, w {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f5386w = {R.attr.state_checkable};
    public static final int[] x = {R.attr.state_checked};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f5387y = R$style.Widget_MaterialComponents_Button;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f5388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f5389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f5390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f5391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f5392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5393j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5394p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5397t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5399v;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5400a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f5400a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f5400a ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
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
        return cVar != null && cVar.f5424q;
    }

    public final boolean b() {
        c cVar = this.d;
        return (cVar == null || cVar.f5422o) ? false : true;
    }

    public final void c() {
        int i9 = this.f5399v;
        boolean z10 = true;
        if (i9 != 1 && i9 != 2) {
            z10 = false;
        }
        if (z10) {
            q.e(this, this.f5392i, null, null, null);
            return;
        }
        if (i9 == 3 || i9 == 4) {
            q.e(this, null, null, this.f5392i, null);
        } else if (i9 == 16 || i9 == 32) {
            q.e(this, null, this.f5392i, null, null);
        }
    }

    public final void d(boolean z10) {
        Drawable drawable = this.f5392i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f5392i = drawableMutate;
            v.b.h(drawableMutate, this.f5391h);
            PorterDuff.Mode mode = this.f5390g;
            if (mode != null) {
                v.b.i(this.f5392i, mode);
            }
            int intrinsicWidth = this.f5393j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f5392i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f5393j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f5392i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f5392i;
            int i9 = this.f5394p;
            int i10 = this.f5395r;
            drawable2.setBounds(i9, i10, intrinsicWidth + i9, intrinsicHeight + i10);
            this.f5392i.setVisible(true, z10);
        }
        if (z10) {
            c();
            return;
        }
        Drawable[] drawableArrA = q.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        int i11 = this.f5399v;
        if (((i11 == 1 || i11 == 2) && drawable3 != this.f5392i) || (((i11 == 3 || i11 == 4) && drawable5 != this.f5392i) || ((i11 == 16 || i11 == 32) && drawable4 != this.f5392i))) {
            c();
        }
    }

    public final void e(int i9, int i10) {
        if (this.f5392i == null || getLayout() == null) {
            return;
        }
        int i11 = this.f5399v;
        if (!(i11 == 1 || i11 == 2) && i11 != 3 && i11 != 4) {
            if (i11 == 16 || i11 == 32) {
                this.f5394p = 0;
                if (i11 == 16) {
                    this.f5395r = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.f5393j;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f5392i.getIntrinsicHeight();
                }
                int textHeight = (((((i10 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f5396s) - getPaddingBottom()) / 2;
                if (this.f5395r != textHeight) {
                    this.f5395r = textHeight;
                    d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f5395r = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f5399v;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f5394p = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.f5393j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f5392i.getIntrinsicWidth();
        }
        int textWidth = i9 - getTextWidth();
        WeakHashMap weakHashMap = t0.f1408a;
        int iE = (((textWidth - f0.e(this)) - intrinsicWidth) - this.f5396s) - f0.f(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            iE /= 2;
        }
        if ((f0.d(this) == 1) != (this.f5399v == 4)) {
            iE = -iE;
        }
        if (this.f5394p != iE) {
            this.f5394p = iE;
            d(false);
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
        if (b()) {
            return this.d.f5414g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f5392i;
    }

    public int getIconGravity() {
        return this.f5399v;
    }

    public int getIconPadding() {
        return this.f5396s;
    }

    public int getIconSize() {
        return this.f5393j;
    }

    public ColorStateList getIconTint() {
        return this.f5391h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f5390g;
    }

    public int getInsetBottom() {
        return this.d.f5413f;
    }

    public int getInsetTop() {
        return this.d.f5412e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.d.f5419l;
        }
        return null;
    }

    public m getShapeAppearanceModel() {
        if (b()) {
            return this.d.f5411b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.d.f5418k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.d.f5415h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.d.f5417j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.d.f5416i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f5397t;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            a.a.N(this, this.d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5386w);
        }
        if (this.f5397t) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, x);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f5397t);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(this.f5397t);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.f5400a);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5400a = this.f5397t;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f5392i != null) {
            if (this.f5392i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        if (!b()) {
            super.setBackgroundColor(i9);
            return;
        }
        c cVar = this.d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i9);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.d;
        cVar.f5422o = true;
        ColorStateList colorStateList = cVar.f5417j;
        MaterialButton materialButton = cVar.f5410a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(cVar.f5416i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i9) {
        setBackgroundDrawable(i9 != 0 ? hg.c.s(getContext(), i9) : null);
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
        if (b()) {
            this.d.f5424q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (a() && isEnabled() && this.f5397t != z10) {
            this.f5397t = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z11 = this.f5397t;
                if (!materialButtonToggleGroup.f5405f) {
                    materialButtonToggleGroup.b(getId(), z11);
                }
            }
            if (this.f5398u) {
                return;
            }
            this.f5398u = true;
            Iterator it = this.f5388e.iterator();
            if (it.hasNext()) {
                throw androidx.view.e.e(it);
            }
            this.f5398u = false;
        }
    }

    public void setCornerRadius(int i9) {
        if (b()) {
            c cVar = this.d;
            if (cVar.f5423p && cVar.f5414g == i9) {
                return;
            }
            cVar.f5414g = i9;
            cVar.f5423p = true;
            l lVarF = cVar.f5411b.f();
            lVarF.c(i9);
            cVar.c(lVarF.a());
        }
    }

    public void setCornerRadiusResource(int i9) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i9));
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        if (b()) {
            this.d.b(false).l(f3);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f5392i != drawable) {
            this.f5392i = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i9) {
        if (this.f5399v != i9) {
            this.f5399v = i9;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i9) {
        if (this.f5396s != i9) {
            this.f5396s = i9;
            setCompoundDrawablePadding(i9);
        }
    }

    public void setIconResource(int i9) {
        setIcon(i9 != 0 ? hg.c.s(getContext(), i9) : null);
    }

    public void setIconSize(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f5393j != i9) {
            this.f5393j = i9;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f5391h != colorStateList) {
            this.f5391h = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f5390g != mode) {
            this.f5390g = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i9) {
        setIconTint(g.c(i9, getContext()));
    }

    public void setInsetBottom(int i9) {
        c cVar = this.d;
        cVar.d(cVar.f5412e, i9);
    }

    public void setInsetTop(int i9) {
        c cVar = this.d;
        cVar.d(i9, cVar.f5413f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f5389f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        a aVar = this.f5389f;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((w9.a) aVar).f13533a).invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.d;
            if (cVar.f5419l != colorStateList) {
                cVar.f5419l = colorStateList;
                MaterialButton materialButton = cVar.f5410a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(g6.a.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i9) {
        if (b()) {
            setRippleColor(g.c(i9, getContext()));
        }
    }

    @Override // i6.w
    public void setShapeAppearanceModel(m mVar) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.d.c(mVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (b()) {
            c cVar = this.d;
            cVar.f5421n = z10;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.d;
            if (cVar.f5418k != colorStateList) {
                cVar.f5418k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i9) {
        if (b()) {
            setStrokeColor(g.c(i9, getContext()));
        }
    }

    public void setStrokeWidth(int i9) {
        if (b()) {
            c cVar = this.d;
            if (cVar.f5415h != i9) {
                cVar.f5415h = i9;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i9) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i9));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.d;
        if (cVar.f5417j != colorStateList) {
            cVar.f5417j = colorStateList;
            if (cVar.b(false) != null) {
                v.b.h(cVar.b(false), cVar.f5417j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.d;
        if (cVar.f5416i != mode) {
            cVar.f5416i = mode;
            if (cVar.b(false) == null || cVar.f5416i == null) {
                return;
            }
            v.b.i(cVar.b(false), cVar.f5416i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i9) {
        super.setTextAlignment(i9);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f5397t);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5387y;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5388e = new LinkedHashSet();
        this.f5397t = false;
        this.f5398u = false;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialButton, i9, i10, new int[0]);
        this.f5396s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_iconPadding, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.MaterialButton_iconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f5390g = ViewUtils.parseTintMode(i11, mode);
        this.f5391h = hg.c.p(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_iconTint);
        this.f5392i = hg.c.t(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_icon);
        this.f5399v = typedArrayObtainStyledAttributes.getInteger(R$styleable.MaterialButton_iconGravity, 1);
        this.f5393j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_iconSize, 0);
        c cVar = new c(this, m.b(context2, attributeSet, i9, i10).a());
        this.d = cVar;
        cVar.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        cVar.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        cVar.f5412e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        cVar.f5413f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        int i12 = R$styleable.MaterialButton_cornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, -1);
            cVar.f5414g = dimensionPixelSize;
            l lVarF = cVar.f5411b.f();
            lVarF.c(dimensionPixelSize);
            cVar.c(lVarF.a());
            cVar.f5423p = true;
        }
        cVar.f5415h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        cVar.f5416i = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), mode);
        cVar.f5417j = hg.c.p(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_backgroundTint);
        cVar.f5418k = hg.c.p(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_strokeColor);
        cVar.f5419l = hg.c.p(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialButton_rippleColor);
        cVar.f5424q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        cVar.f5426s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        WeakHashMap weakHashMap = t0.f1408a;
        int iF = f0.f(this);
        int paddingTop = getPaddingTop();
        int iE = f0.e(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.MaterialButton_android_background)) {
            cVar.f5422o = true;
            setSupportBackgroundTintList(cVar.f5417j);
            setSupportBackgroundTintMode(cVar.f5416i);
        } else {
            cVar.e();
        }
        f0.k(this, iF + cVar.c, paddingTop + cVar.f5412e, iE + cVar.d, paddingBottom + cVar.f5413f);
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(this.f5396s);
        d(this.f5392i != null);
    }
}
