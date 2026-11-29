package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.k0;
import androidx.core.view.t0;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.progressbar.o;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.MaterialCheckable;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.oplus.ota.shelf.r;
import f6.e;
import i6.m;
import i6.w;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import r.g;
import t5.a;
import t5.b;
import t5.c;
import t5.d;
import v.h;
import z.i;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements c, w, MaterialCheckable<Chip> {
    public static final int C = R$style.Widget_MaterialComponents_Chip_Action;
    public static final Rect D = new Rect();
    public static final int[] E = {R.attr.state_selected};
    public static final int[] F = {R.attr.state_checkable};
    public final RectF A;
    public final a B;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f5444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f5445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f5446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f5447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MaterialCheckable.OnCheckedChangeListener f5448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5449j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5450p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5451r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5452s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5453t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5454u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5455v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f5456w;
    public final b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5457y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f5458z;

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.A;
        rectF.setEmpty();
        if (d() && this.f5447h != null) {
            d dVar = this.f5444e;
            Rect bounds = dVar.getBounds();
            rectF.setEmpty();
            if (dVar.a0()) {
                float f3 = dVar.f13138k0 + dVar.f13137j0 + dVar.V + dVar.f13136i0 + dVar.f13135h0;
                if (v.c.a(dVar) == 0) {
                    float f10 = bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f3;
                } else {
                    float f11 = bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f3;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i9 = (int) closeIconTouchBounds.left;
        int i10 = (int) closeIconTouchBounds.top;
        int i11 = (int) closeIconTouchBounds.right;
        int i12 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f5458z;
        rect.set(i9, i10, i11, i12);
        return rect;
    }

    private e getTextAppearance() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.r0.getTextAppearance();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f5451r != z10) {
            this.f5451r = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f5450p != z10) {
            this.f5450p = z10;
            refreshDrawableState();
        }
    }

    public final void c(int i9) {
        this.f5455v = i9;
        if (!this.f5453t) {
            InsetDrawable insetDrawable = this.f5445f;
            if (insetDrawable == null) {
                g();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f5445f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    g();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i9 - ((int) this.f5444e.G));
        int iMax2 = Math.max(0, i9 - this.f5444e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f5445f;
            if (insetDrawable2 == null) {
                g();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f5445f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    g();
                    return;
                }
                return;
            }
        }
        int i10 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i11 = iMax > 0 ? iMax / 2 : 0;
        if (this.f5445f != null) {
            Rect rect = new Rect();
            this.f5445f.getPadding(rect);
            if (rect.top == i11 && rect.bottom == i11 && rect.left == i10 && rect.right == i10) {
                g();
                return;
            }
        }
        if (getMinHeight() != i9) {
            setMinHeight(i9);
        }
        if (getMinWidth() != i9) {
            setMinWidth(i9);
        }
        this.f5445f = new InsetDrawable((Drawable) this.f5444e, i10, i11, i10, i11);
        g();
    }

    public final boolean d() {
        d dVar = this.f5444e;
        if (dVar != null) {
            Object obj = dVar.S;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof h) {
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f5457y) {
            return this.x.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f5457y) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.x;
        if (!bVar.dispatchKeyEvent(keyEvent) || bVar.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i9;
        int i10;
        super.drawableStateChanged();
        d dVar = this.f5444e;
        boolean zD = false;
        if (dVar != null && d.B(dVar.S)) {
            d dVar2 = this.f5444e;
            ?? IsEnabled = isEnabled();
            if (this.f5452s) {
                i9 = IsEnabled;
                i9 = IsEnabled + 1;
            }
            i9 = IsEnabled;
            int i11 = i9;
            if (this.f5451r) {
                i11 = i9 + 1;
            }
            int i12 = i11;
            if (this.f5450p) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (isChecked()) {
                i13 = i12 + 1;
            }
            int[] iArr = new int[i13];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.f5452s) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f5451r) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f5450p) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(dVar2.F0, iArr)) {
                dVar2.F0 = iArr;
                if (dVar2.a0()) {
                    zD = dVar2.D(dVar2.getState(), iArr);
                }
            }
        }
        if (zD) {
            invalidate();
        }
    }

    public final boolean e() {
        d dVar = this.f5444e;
        return dVar != null && dVar.X;
    }

    public final void f() {
        d dVar;
        if (!d() || (dVar = this.f5444e) == null || !dVar.R || this.f5447h == null) {
            t0.j(this, null);
            this.f5457y = false;
        } else {
            t0.j(this, this.x);
            this.f5457y = true;
        }
    }

    public final void g() {
        this.f5446g = new RippleDrawable(g6.a.b(this.f5444e.K), getBackgroundDrawable(), null);
        this.f5444e.getClass();
        RippleDrawable rippleDrawable = this.f5446g;
        WeakHashMap weakHashMap = t0.f1408a;
        e0.q(this, rippleDrawable);
        h();
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f5456w)) {
            return this.f5456w;
        }
        if (!e()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).d.isSingleSelection()) ? "android.widget.RadioButton" : "android.widget.CompoundButton";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f5445f;
        return insetDrawable == null ? this.f5444e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.Z;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13129a0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.F;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return Math.max(0.0f, dVar.z());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f5444e;
    }

    public float getChipEndPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13138k0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getChipIcon() {
        Object obj;
        d dVar = this.f5444e;
        if (dVar == null || (obj = dVar.N) == null) {
            return null;
        }
        if (obj instanceof h) {
            obj = null;
        }
        return obj;
    }

    public float getChipIconSize() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.P;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.O;
        }
        return null;
    }

    public float getChipMinHeight() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.G;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.d0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.I;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.J;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getCloseIcon() {
        Object obj;
        d dVar = this.f5444e;
        if (dVar == null || (obj = dVar.S) == null) {
            return null;
        }
        if (obj instanceof h) {
            obj = null;
        }
        return obj;
    }

    public CharSequence getCloseIconContentDescription() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.W;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13137j0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.V;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13136i0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.U;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.I0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f5457y) {
            b bVar = this.x;
            if (bVar.getKeyboardFocusedVirtualViewId() == 1 || bVar.getAccessibilityFocusedVirtualViewId() == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public n5.e getHideMotionSpec() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13131c0;
        }
        return null;
    }

    public float getIconEndPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13133f0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13132e0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.K;
        }
        return null;
    }

    public m getShapeAppearanceModel() {
        return this.f5444e.f9808a.f9792a;
    }

    public n5.e getShowMotionSpec() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13130b0;
        }
        return null;
    }

    public float getTextEndPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13135h0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        d dVar = this.f5444e;
        if (dVar != null) {
            return dVar.f13134g0;
        }
        return 0.0f;
    }

    public final void h() {
        d dVar;
        if (TextUtils.isEmpty(getText()) || (dVar = this.f5444e) == null) {
            return;
        }
        int iY = (int) (dVar.y() + dVar.f13138k0 + dVar.f13135h0);
        d dVar2 = this.f5444e;
        int iX = (int) (dVar2.x() + dVar2.d0 + dVar2.f13134g0);
        if (this.f5445f != null) {
            Rect rect = new Rect();
            this.f5445f.getPadding(rect);
            iX += rect.left;
            iY += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = t0.f1408a;
        f0.k(this, iX, paddingTop, iY, paddingBottom);
    }

    public final void i() {
        TextPaint paint = getPaint();
        d dVar = this.f5444e;
        if (dVar != null) {
            paint.drawableState = dVar.getState();
        }
        e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.B);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a.N(this, this.f5444e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, E);
        }
        if (e()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        super.onFocusChanged(z10, i9, rect);
        if (this.f5457y) {
            this.x.onFocusChanged(z10, i9, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            int i9 = -1;
            if (chipGroup.isSingleLine()) {
                int i10 = 0;
                for (int i11 = 0; i11 < chipGroup.getChildCount(); i11++) {
                    if (chipGroup.getChildAt(i11) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i11)) == this) {
                            i9 = i10;
                            break;
                        }
                        i10++;
                    }
                }
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) o.g(chipGroup.getRowIndex(this), 1, i9, 1, isChecked()).f4501b);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i9) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        if (this.f5454u != i9) {
            this.f5454u = i9;
            h();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f5450p) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f5450p) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f5447h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f5457y) {
                        this.x.sendEventForVirtualView(1, 1);
                    }
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f5456w = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f5446g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f5446g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i9) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.E(z10);
        }
    }

    public void setCheckableResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.E(dVar.f13139l0.getResources().getBoolean(i9));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        MaterialCheckable.OnCheckedChangeListener onCheckedChangeListener;
        d dVar = this.f5444e;
        if (dVar == null) {
            this.f5449j = z10;
            return;
        }
        if (dVar.X) {
            boolean zIsChecked = isChecked();
            super.setChecked(z10);
            if (zIsChecked == z10 || (onCheckedChangeListener = this.f5448i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.F(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i9) {
        setCheckedIconVisible(i9);
    }

    public void setCheckedIconResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.F(hg.c.s(dVar.f13139l0, i9));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.G(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.G(g.c(i9, dVar.f13139l0));
        }
    }

    public void setCheckedIconVisible(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.H(dVar.f13139l0.getResources().getBoolean(i9));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.F == colorStateList) {
            return;
        }
        dVar.F = colorStateList;
        dVar.onStateChange(dVar.getState());
    }

    public void setChipBackgroundColorResource(int i9) {
        ColorStateList colorStateListC;
        d dVar = this.f5444e;
        if (dVar == null || dVar.F == (colorStateListC = g.c(i9, dVar.f13139l0))) {
            return;
        }
        dVar.F = colorStateListC;
        dVar.onStateChange(dVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.I(f3);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.I(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    public void setChipDrawable(d dVar) {
        d dVar2 = this.f5444e;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                dVar2.H0 = new WeakReference(null);
            }
            this.f5444e = dVar;
            dVar.J0 = false;
            dVar.H0 = new WeakReference(this);
            c(this.f5455v);
        }
    }

    public void setChipEndPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.f13138k0 == f3) {
            return;
        }
        dVar.f13138k0 = f3;
        dVar.invalidateSelf();
        dVar.C();
    }

    public void setChipEndPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            float dimension = dVar.f13139l0.getResources().getDimension(i9);
            if (dVar.f13138k0 != dimension) {
                dVar.f13138k0 = dimension;
                dVar.invalidateSelf();
                dVar.C();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.J(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i9) {
        setChipIconVisible(i9);
    }

    public void setChipIconResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.J(hg.c.s(dVar.f13139l0, i9));
        }
    }

    public void setChipIconSize(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.K(f3);
        }
    }

    public void setChipIconSizeResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.K(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.L(colorStateList);
        }
    }

    public void setChipIconTintResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.L(g.c(i9, dVar.f13139l0));
        }
    }

    public void setChipIconVisible(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.M(dVar.f13139l0.getResources().getBoolean(i9));
        }
    }

    public void setChipMinHeight(float f3) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.G == f3) {
            return;
        }
        dVar.G = f3;
        dVar.invalidateSelf();
        dVar.C();
    }

    public void setChipMinHeightResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            float dimension = dVar.f13139l0.getResources().getDimension(i9);
            if (dVar.G != dimension) {
                dVar.G = dimension;
                dVar.invalidateSelf();
                dVar.C();
            }
        }
    }

    public void setChipStartPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.d0 == f3) {
            return;
        }
        dVar.d0 = f3;
        dVar.invalidateSelf();
        dVar.C();
    }

    public void setChipStartPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            float dimension = dVar.f13139l0.getResources().getDimension(i9);
            if (dVar.d0 != dimension) {
                dVar.d0 = dimension;
                dVar.invalidateSelf();
                dVar.C();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.N(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.N(g.c(i9, dVar.f13139l0));
        }
    }

    public void setChipStrokeWidth(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.O(f3);
        }
    }

    public void setChipStrokeWidthResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.O(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i9) {
        setText(getResources().getString(i9));
    }

    public void setCloseIcon(Drawable drawable) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.P(drawable);
        }
        f();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.W == charSequence) {
            return;
        }
        String str = z.b.f13694b;
        Locale locale = Locale.getDefault();
        int i9 = i.f13702a;
        z.b bVar = z.h.a(locale) == 1 ? z.b.f13695e : z.b.d;
        bVar.getClass();
        r rVar = z.g.f13700a;
        dVar.W = bVar.c(charSequence);
        dVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i9) {
        setCloseIconVisible(i9);
    }

    public void setCloseIconEndPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.Q(f3);
        }
    }

    public void setCloseIconEndPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.Q(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.P(hg.c.s(dVar.f13139l0, i9));
        }
        f();
    }

    public void setCloseIconSize(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.R(f3);
        }
    }

    public void setCloseIconSizeResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.R(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconStartPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.S(f3);
        }
    }

    public void setCloseIconStartPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.S(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.T(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.T(g.c(i9, dVar.f13139l0));
        }
    }

    public void setCloseIconVisible(int i9) {
        setCloseIconVisible(getResources().getBoolean(i9));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i9, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i9, i10, i11, i12);
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.l(f3);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f5444e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.I0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f5453t = z10;
        c(this.f5455v);
    }

    @Override // android.widget.TextView
    public void setGravity(int i9) {
        if (i9 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i9);
        }
    }

    public void setHideMotionSpec(n5.e eVar) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.f13131c0 = eVar;
        }
    }

    public void setHideMotionSpecResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.f13131c0 = n5.e.b(i9, dVar.f13139l0);
        }
    }

    public void setIconEndPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.V(f3);
        }
    }

    public void setIconEndPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.V(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    public void setIconStartPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.W(f3);
        }
    }

    public void setIconStartPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.W(dVar.f13139l0.getResources().getDimension(i9));
        }
    }

    @Override // com.google.android.material.internal.MaterialCheckable
    public void setInternalOnCheckedChangeListener(MaterialCheckable.OnCheckedChangeListener<Chip> onCheckedChangeListener) {
        this.f5448i = onCheckedChangeListener;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i9) {
        if (this.f5444e == null) {
            return;
        }
        super.setLayoutDirection(i9);
    }

    @Override // android.widget.TextView
    public void setLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i9);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i9);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i9) {
        super.setMaxWidth(i9);
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.K0 = i9;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i9);
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f5447h = onClickListener;
        f();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.X(colorStateList);
        }
        this.f5444e.getClass();
        g();
    }

    public void setRippleColorResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.X(g.c(i9, dVar.f13139l0));
            this.f5444e.getClass();
            g();
        }
    }

    @Override // i6.w
    public void setShapeAppearanceModel(m mVar) {
        this.f5444e.setShapeAppearanceModel(mVar);
    }

    public void setShowMotionSpec(n5.e eVar) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.f13130b0 = eVar;
        }
    }

    public void setShowMotionSpecResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.f13130b0 = n5.e.b(i9, dVar.f13139l0);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        d dVar = this.f5444e;
        if (dVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(dVar.J0 ? null : charSequence, bufferType);
        d dVar2 = this.f5444e;
        if (dVar2 == null || TextUtils.equals(dVar2.L, charSequence)) {
            return;
        }
        dVar2.L = charSequence;
        dVar2.r0.setTextWidthDirty(true);
        dVar2.invalidateSelf();
        dVar2.C();
    }

    public void setTextAppearance(e eVar) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.r0.setTextAppearance(eVar, dVar.f13139l0);
        }
        i();
    }

    public void setTextAppearanceResource(int i9) {
        setTextAppearance(getContext(), i9);
    }

    public void setTextEndPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.f13135h0 == f3) {
            return;
        }
        dVar.f13135h0 = f3;
        dVar.invalidateSelf();
        dVar.C();
    }

    public void setTextEndPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            float dimension = dVar.f13139l0.getResources().getDimension(i9);
            if (dVar.f13135h0 != dimension) {
                dVar.f13135h0 = dimension;
                dVar.invalidateSelf();
                dVar.C();
            }
        }
    }

    public void setTextStartPadding(float f3) {
        d dVar = this.f5444e;
        if (dVar == null || dVar.f13134g0 == f3) {
            return;
        }
        dVar.f13134g0 = f3;
        dVar.invalidateSelf();
        dVar.C();
    }

    public void setTextStartPaddingResource(int i9) {
        d dVar = this.f5444e;
        if (dVar != null) {
            float dimension = dVar.f13139l0.getResources().getDimension(i9);
            if (dVar.f13134g0 != dimension) {
                dVar.f13134g0 = dimension;
                dVar.invalidateSelf();
                dVar.C();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z10) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.U(z10);
        }
        f();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i9) {
        int resourceId;
        int i10 = C;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5458z = new Rect();
        this.A = new RectF();
        this.B = new a(this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                                    Log.w("Chip", "Chip text must be vertically center and start aligned");
                                }
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        d dVar = new d(context2, attributeSet, i9, i10);
        int[] iArr = R$styleable.Chip;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(dVar.f13139l0, attributeSet, iArr, i9, i10, new int[0]);
        int i11 = R$styleable.Chip_shapeAppearance;
        dVar.L0 = typedArrayObtainStyledAttributes.hasValue(i11);
        int i12 = R$styleable.Chip_chipSurfaceColor;
        Context context3 = dVar.f13139l0;
        ColorStateList colorStateListP = hg.c.p(context3, typedArrayObtainStyledAttributes, i12);
        if (dVar.E != colorStateListP) {
            dVar.E = colorStateListP;
            dVar.onStateChange(dVar.getState());
        }
        ColorStateList colorStateListP2 = hg.c.p(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_chipBackgroundColor);
        if (dVar.F != colorStateListP2) {
            dVar.F = colorStateListP2;
            dVar.onStateChange(dVar.getState());
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipMinHeight, 0.0f);
        if (dVar.G != dimension) {
            dVar.G = dimension;
            dVar.invalidateSelf();
            dVar.C();
        }
        int i13 = R$styleable.Chip_chipCornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            dVar.I(typedArrayObtainStyledAttributes.getDimension(i13, 0.0f));
        }
        dVar.N(hg.c.p(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_chipStrokeColor));
        dVar.O(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        dVar.X(hg.c.p(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_rippleColor));
        String text = typedArrayObtainStyledAttributes.getText(R$styleable.Chip_android_text);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(dVar.L, text);
        TextDrawableHelper textDrawableHelper = dVar.r0;
        if (!zEquals) {
            dVar.L = text;
            textDrawableHelper.setTextWidthDirty(true);
            dVar.invalidateSelf();
            dVar.C();
        }
        int i14 = R$styleable.Chip_android_textAppearance;
        e eVar = (!typedArrayObtainStyledAttributes.hasValue(i14) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i14, 0)) == 0) ? null : new e(context3, resourceId);
        eVar.f8855k = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_android_textSize, eVar.f8855k);
        textDrawableHelper.setTextAppearance(eVar, context3);
        int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i15 == 1) {
            dVar.I0 = TextUtils.TruncateAt.START;
        } else if (i15 == 2) {
            dVar.I0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i15 == 3) {
            dVar.I0 = TextUtils.TruncateAt.END;
        }
        dVar.M(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            dVar.M(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        dVar.J(hg.c.t(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_chipIcon));
        int i16 = R$styleable.Chip_chipIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            dVar.L(hg.c.p(context3, typedArrayObtainStyledAttributes, i16));
        }
        dVar.K(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        dVar.U(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            dVar.U(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        dVar.P(hg.c.t(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_closeIcon));
        dVar.T(hg.c.p(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_closeIconTint));
        dVar.R(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        dVar.E(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_android_checkable, false));
        dVar.H(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            dVar.H(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        dVar.F(hg.c.t(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_checkedIcon));
        int i17 = R$styleable.Chip_checkedIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            dVar.G(hg.c.p(context3, typedArrayObtainStyledAttributes, i17));
        }
        dVar.f13130b0 = n5.e.a(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_showMotionSpec);
        dVar.f13131c0 = n5.e.a(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_hideMotionSpec);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipStartPadding, 0.0f);
        if (dVar.d0 != dimension2) {
            dVar.d0 = dimension2;
            dVar.invalidateSelf();
            dVar.C();
        }
        dVar.W(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        dVar.V(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_textStartPadding, 0.0f);
        if (dVar.f13134g0 != dimension3) {
            dVar.f13134g0 = dimension3;
            dVar.invalidateSelf();
            dVar.C();
        }
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_textEndPadding, 0.0f);
        if (dVar.f13135h0 != dimension4) {
            dVar.f13135h0 = dimension4;
            dVar.invalidateSelf();
            dVar.C();
        }
        dVar.S(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        dVar.Q(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipEndPadding, 0.0f);
        if (dVar.f13138k0 != dimension5) {
            dVar.f13138k0 = dimension5;
            dVar.invalidateSelf();
            dVar.C();
        }
        dVar.K0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, CborTagType.MAX_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, iArr, i9, i10, new int[0]);
        this.f5453t = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.Chip_ensureMinTouchTargetSize, false);
        this.f5455v = (int) Math.ceil(typedArrayObtainStyledAttributes2.getDimension(R$styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(ViewUtils.dpToPx(getContext(), 48))));
        typedArrayObtainStyledAttributes2.recycle();
        setChipDrawable(dVar);
        WeakHashMap weakHashMap = t0.f1408a;
        dVar.l(k0.i(this));
        TypedArray typedArrayObtainStyledAttributes3 = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, iArr, i9, i10, new int[0]);
        boolean zHasValue = typedArrayObtainStyledAttributes3.hasValue(i11);
        typedArrayObtainStyledAttributes3.recycle();
        this.x = new b(this, this);
        f();
        if (!zHasValue) {
            setOutlineProvider(new c2.a(this, 9));
        }
        setChecked(this.f5449j);
        setText(dVar.L);
        setEllipsize(dVar.I0);
        i();
        if (!this.f5444e.J0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        h();
        if (this.f5453t) {
            setMinHeight(this.f5455v);
        }
        this.f5454u = f0.d(this);
    }

    public void setCheckedIconVisible(boolean z10) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.H(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        d dVar = this.f5444e;
        if (dVar != null) {
            dVar.M(z10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        d dVar = this.f5444e;
        if (dVar != null) {
            Context context2 = dVar.f13139l0;
            dVar.r0.setTextAppearance(new e(context2, i9), context2);
        }
        i();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i9) {
        super.setTextAppearance(i9);
        d dVar = this.f5444e;
        if (dVar != null) {
            Context context = dVar.f13139l0;
            dVar.r0.setTextAppearance(new e(context, i9), context);
        }
        i();
    }
}
