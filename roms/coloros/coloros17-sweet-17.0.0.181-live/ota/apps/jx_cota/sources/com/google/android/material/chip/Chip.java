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
import com.coui.appcompat.progressbar.j;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.MaterialCheckable;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import g0.g;
import g0.h;
import h6.a;
import h6.b;
import h6.c;
import h6.d;
import i0.f0;
import i0.o0;
import j0.f;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import t6.e;
import w6.m;
import w6.x;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements c, x, MaterialCheckable<Chip> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f4362w = R$style.Widget_MaterialComponents_Chip_Action;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Rect f4363x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4364y = {R.attr.state_selected};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4365z = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f4366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f4367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f4368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f4369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MaterialCheckable.OnCheckedChangeListener f4370i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4375o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f4377q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f4378r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4379s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f4380t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f4381u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f4382v;

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f4381u;
        rectF.setEmpty();
        if (d() && this.f4369h != null) {
            d dVar = this.f4366e;
            Rect bounds = dVar.getBounds();
            rectF.setEmpty();
            if (dVar.Z()) {
                float f2 = dVar.f6245e0 + dVar.d0 + dVar.P + dVar.f6244c0 + dVar.f6243b0;
                if (b0.b.a(dVar) == 0) {
                    float f10 = bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f2;
                } else {
                    float f11 = bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f2;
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
        int i7 = (int) closeIconTouchBounds.left;
        int i10 = (int) closeIconTouchBounds.top;
        int i11 = (int) closeIconTouchBounds.right;
        int i12 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f4380t;
        rect.set(i7, i10, i11, i12);
        return rect;
    }

    private e getTextAppearance() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.f6252l0.getTextAppearance();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f4372l != z10) {
            this.f4372l = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f4371k != z10) {
            this.f4371k = z10;
            refreshDrawableState();
        }
    }

    public final void c(int i7) {
        this.f4376p = i7;
        if (!this.f4374n) {
            InsetDrawable insetDrawable = this.f4367f;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f4367f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i7 - ((int) this.f4366e.A));
        int iMax2 = Math.max(0, i7 - this.f4366e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f4367f;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f4367f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i10 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i11 = iMax > 0 ? iMax / 2 : 0;
        if (this.f4367f != null) {
            Rect rect = new Rect();
            this.f4367f.getPadding(rect);
            if (rect.top == i11 && rect.bottom == i11 && rect.left == i10 && rect.right == i10) {
                f();
                return;
            }
        }
        if (getMinHeight() != i7) {
            setMinHeight(i7);
        }
        if (getMinWidth() != i7) {
            setMinWidth(i7);
        }
        this.f4367f = new InsetDrawable((Drawable) this.f4366e, i10, i11, i10, i11);
        f();
    }

    public final boolean d() {
        d dVar = this.f4366e;
        if (dVar == null) {
            return false;
        }
        Object obj = dVar.M;
        if (obj == null) {
            obj = null;
        } else if (obj instanceof b0.d) {
            obj = null;
        }
        return obj != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f4379s) {
            return this.f4378r.d(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i7;
        if (!this.f4379s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f4378r;
        bVar.getClass();
        boolean zH = false;
        int i10 = 0;
        zH = false;
        zH = false;
        zH = false;
        zH = false;
        zH = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i11 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i11 = 33;
                                } else if (keyCode == 21) {
                                    i11 = 17;
                                } else if (keyCode != 22) {
                                    i11 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && bVar.h(i11, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                zH = z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i7 = bVar.f7448i;
                                if (i7 != Integer.MIN_VALUE) {
                                    bVar.j(i7, 16, null);
                                }
                                zH = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i7 = bVar.f7448i;
                    if (i7 != Integer.MIN_VALUE) {
                        bVar.j(i7, 16, null);
                    }
                    zH = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zH = bVar.h(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zH = bVar.h(1, null);
            }
        }
        if (!zH || bVar.f7448i == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i7;
        int i10;
        super.drawableStateChanged();
        d dVar = this.f4366e;
        boolean zC = false;
        if (dVar != null && d.A(dVar.M)) {
            d dVar2 = this.f4366e;
            ?? IsEnabled = isEnabled();
            if (this.f4373m) {
                i7 = IsEnabled;
                i7 = IsEnabled + 1;
            }
            i7 = IsEnabled;
            int i11 = i7;
            if (this.f4372l) {
                i11 = i7 + 1;
            }
            int i12 = i11;
            if (this.f4371k) {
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
            if (this.f4373m) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f4372l) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f4371k) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(dVar2.f6268z0, iArr)) {
                dVar2.f6268z0 = iArr;
                if (dVar2.Z()) {
                    zC = dVar2.C(dVar2.getState(), iArr);
                }
            }
        }
        if (zC) {
            invalidate();
        }
    }

    public final void e() {
        d dVar;
        if (!d() || (dVar = this.f4366e) == null || !dVar.L || this.f4369h == null) {
            o0.j(this, null);
            this.f4379s = false;
        } else {
            o0.j(this, this.f4378r);
            this.f4379s = true;
        }
    }

    public final void f() {
        this.f4368g = new RippleDrawable(u6.a.b(this.f4366e.E), getBackgroundDrawable(), null);
        this.f4366e.getClass();
        RippleDrawable rippleDrawable = this.f4368g;
        WeakHashMap weakHashMap = o0.f6329a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        d dVar;
        if (TextUtils.isEmpty(getText()) || (dVar = this.f4366e) == null) {
            return;
        }
        int iX = (int) (dVar.x() + dVar.f6245e0 + dVar.f6243b0);
        d dVar2 = this.f4366e;
        int iW = (int) (dVar2.w() + dVar2.X + dVar2.f6242a0);
        if (this.f4367f != null) {
            Rect rect = new Rect();
            this.f4367f.getPadding(rect);
            iW += rect.left;
            iX += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = o0.f6329a;
        setPaddingRelative(iW, paddingTop, iX, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f4377q)) {
            return this.f4377q;
        }
        d dVar = this.f4366e;
        if (dVar == null || !dVar.R) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).d.isSingleSelection()) ? "android.widget.RadioButton" : "android.widget.CompoundButton";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f4367f;
        return insetDrawable == null ? this.f4366e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.f6267z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return Math.max(0.0f, dVar.y());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f4366e;
    }

    public float getChipEndPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.f6245e0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        d dVar = this.f4366e;
        if (dVar == null || (drawable = dVar.H) == 0) {
            return null;
        }
        if (!(drawable instanceof b0.d)) {
            return drawable;
        }
        return null;
    }

    public float getChipIconSize() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.I;
        }
        return null;
    }

    public float getChipMinHeight() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        d dVar = this.f4366e;
        if (dVar == null || (drawable = dVar.M) == 0) {
            return null;
        }
        if (!(drawable instanceof b0.d)) {
            return drawable;
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.f6244c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f4379s) {
            b bVar = this.f4378r;
            if (bVar.f7448i == 1 || bVar.f7447h == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public c6.e getHideMotionSpec() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.W;
        }
        return null;
    }

    public float getIconEndPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.E;
        }
        return null;
    }

    public m getShapeAppearanceModel() {
        return this.f4366e.f10065a.f10048a;
    }

    public c6.e getShowMotionSpec() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.V;
        }
        return null;
    }

    public float getTextEndPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.f6243b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        d dVar = this.f4366e;
        if (dVar != null) {
            return dVar.f6242a0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        d dVar = this.f4366e;
        if (dVar != null) {
            paint.drawableState = dVar.getState();
        }
        e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f4382v);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2.d.u(this, this.f4366e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4364y);
        }
        d dVar = this.f4366e;
        if (dVar != null && dVar.R) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4365z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i7, Rect rect) {
        super.onFocusChanged(z10, i7, rect);
        if (this.f4379s) {
            b bVar = this.f4378r;
            int i10 = bVar.f7448i;
            if (i10 != Integer.MIN_VALUE) {
                bVar.a(i10);
            }
            if (z10) {
                bVar.h(i7, rect);
            }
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
        d dVar = this.f4366e;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.R);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            int i7 = -1;
            if (chipGroup.isSingleLine()) {
                int i10 = 0;
                for (int i11 = 0; i11 < chipGroup.getChildCount(); i11++) {
                    if (chipGroup.getChildAt(i11) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i11)) == this) {
                            i7 = i10;
                            break;
                        }
                        i10++;
                    }
                }
            }
            accessibilityNodeInfo.setCollectionItemInfo(f.a(chipGroup.getRowIndex(this), 1, i7, 1, isChecked()).f6406a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i7) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        if (this.f4375o != i7) {
            this.f4375o = i7;
            g();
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
                } else if (this.f4371k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f4371k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f4369h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f4379s) {
                        this.f4378r.p(1, 1);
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
        this.f4377q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4368g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4368g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i7) {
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
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.D(z10);
        }
    }

    public void setCheckableResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.D(dVar.f6246f0.getResources().getBoolean(i7));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        MaterialCheckable.OnCheckedChangeListener onCheckedChangeListener;
        d dVar = this.f4366e;
        if (dVar == null) {
            this.j = z10;
            return;
        }
        if (dVar.R) {
            boolean zIsChecked = isChecked();
            super.setChecked(z10);
            if (zIsChecked == z10 || (onCheckedChangeListener = this.f4370i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.E(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i7) {
        setCheckedIconVisible(i7);
    }

    public void setCheckedIconResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.E(pa.e.n(dVar.f6246f0, i7));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.F(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.F(x1.d.q(dVar.f6246f0, i7));
        }
    }

    public void setCheckedIconVisible(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.G(dVar.f6246f0.getResources().getBoolean(i7));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.f6267z == colorStateList) {
            return;
        }
        dVar.f6267z = colorStateList;
        dVar.onStateChange(dVar.getState());
    }

    public void setChipBackgroundColorResource(int i7) {
        ColorStateList colorStateListQ;
        d dVar = this.f4366e;
        if (dVar == null || dVar.f6267z == (colorStateListQ = x1.d.q(dVar.f6246f0, i7))) {
            return;
        }
        dVar.f6267z = colorStateListQ;
        dVar.onStateChange(dVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.H(f2);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.H(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    public void setChipDrawable(d dVar) {
        d dVar2 = this.f4366e;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                dVar2.B0 = new WeakReference(null);
            }
            this.f4366e = dVar;
            dVar.D0 = false;
            dVar.B0 = new WeakReference(this);
            c(this.f4376p);
        }
    }

    public void setChipEndPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.f6245e0 == f2) {
            return;
        }
        dVar.f6245e0 = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setChipEndPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            float dimension = dVar.f6246f0.getResources().getDimension(i7);
            if (dVar.f6245e0 != dimension) {
                dVar.f6245e0 = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.I(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i7) {
        setChipIconVisible(i7);
    }

    public void setChipIconResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.I(pa.e.n(dVar.f6246f0, i7));
        }
    }

    public void setChipIconSize(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.J(f2);
        }
    }

    public void setChipIconSizeResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.J(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.K(colorStateList);
        }
    }

    public void setChipIconTintResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.K(x1.d.q(dVar.f6246f0, i7));
        }
    }

    public void setChipIconVisible(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.L(dVar.f6246f0.getResources().getBoolean(i7));
        }
    }

    public void setChipMinHeight(float f2) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.A == f2) {
            return;
        }
        dVar.A = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setChipMinHeightResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            float dimension = dVar.f6246f0.getResources().getDimension(i7);
            if (dVar.A != dimension) {
                dVar.A = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setChipStartPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.X == f2) {
            return;
        }
        dVar.X = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setChipStartPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            float dimension = dVar.f6246f0.getResources().getDimension(i7);
            if (dVar.X != dimension) {
                dVar.X = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.M(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.M(x1.d.q(dVar.f6246f0, i7));
        }
    }

    public void setChipStrokeWidth(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.N(f2);
        }
    }

    public void setChipStrokeWidthResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.N(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i7) {
        setText(getResources().getString(i7));
    }

    public void setCloseIcon(Drawable drawable) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.O(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.Q == charSequence) {
            return;
        }
        String str = g0.b.f5843b;
        g0.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? g0.b.f5845e : g0.b.d;
        bVar.getClass();
        g gVar = h.f5853a;
        dVar.Q = bVar.c(charSequence);
        dVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i7) {
        setCloseIconVisible(i7);
    }

    public void setCloseIconEndPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.P(f2);
        }
    }

    public void setCloseIconEndPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.P(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.O(pa.e.n(dVar.f6246f0, i7));
        }
        e();
    }

    public void setCloseIconSize(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.Q(f2);
        }
    }

    public void setCloseIconSizeResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.Q(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconStartPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.R(f2);
        }
    }

    public void setCloseIconStartPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.R(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.S(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.S(x1.d.q(dVar.f6246f0, i7));
        }
    }

    public void setCloseIconVisible(int i7) {
        setCloseIconVisible(getResources().getBoolean(i7));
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
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i7, int i10, int i11, int i12) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i7, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i7, int i10, int i11, int i12) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i7, i10, i11, i12);
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.k(f2);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f4366e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f4374n = z10;
        c(this.f4376p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i7) {
        if (i7 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i7);
        }
    }

    public void setHideMotionSpec(c6.e eVar) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.W = eVar;
        }
    }

    public void setHideMotionSpecResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.W = c6.e.b(dVar.f6246f0, i7);
        }
    }

    public void setIconEndPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.U(f2);
        }
    }

    public void setIconEndPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.U(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    public void setIconStartPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.V(f2);
        }
    }

    public void setIconStartPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.V(dVar.f6246f0.getResources().getDimension(i7));
        }
    }

    @Override // com.google.android.material.internal.MaterialCheckable
    public void setInternalOnCheckedChangeListener(MaterialCheckable.OnCheckedChangeListener<Chip> onCheckedChangeListener) {
        this.f4370i = onCheckedChangeListener;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        if (this.f4366e == null) {
            return;
        }
        super.setLayoutDirection(i7);
    }

    @Override // android.widget.TextView
    public void setLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i7) {
        super.setMaxWidth(i7);
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.E0 = i7;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i7);
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f4369h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.W(colorStateList);
        }
        this.f4366e.getClass();
        f();
    }

    public void setRippleColorResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.W(x1.d.q(dVar.f6246f0, i7));
            this.f4366e.getClass();
            f();
        }
    }

    @Override // w6.x
    public void setShapeAppearanceModel(m mVar) {
        this.f4366e.setShapeAppearanceModel(mVar);
    }

    public void setShowMotionSpec(c6.e eVar) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.V = eVar;
        }
    }

    public void setShowMotionSpecResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.V = c6.e.b(dVar.f6246f0, i7);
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
        d dVar = this.f4366e;
        if (dVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(dVar.D0 ? null : charSequence, bufferType);
        d dVar2 = this.f4366e;
        if (dVar2 == null || TextUtils.equals(dVar2.F, charSequence)) {
            return;
        }
        dVar2.F = charSequence;
        dVar2.f6252l0.setTextWidthDirty(true);
        dVar2.invalidateSelf();
        dVar2.B();
    }

    public void setTextAppearance(e eVar) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.f6252l0.setTextAppearance(eVar, dVar.f6246f0);
        }
        h();
    }

    public void setTextAppearanceResource(int i7) {
        setTextAppearance(getContext(), i7);
    }

    public void setTextEndPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.f6243b0 == f2) {
            return;
        }
        dVar.f6243b0 = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setTextEndPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            float dimension = dVar.f6246f0.getResources().getDimension(i7);
            if (dVar.f6243b0 != dimension) {
                dVar.f6243b0 = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setTextStartPadding(float f2) {
        d dVar = this.f4366e;
        if (dVar == null || dVar.f6242a0 == f2) {
            return;
        }
        dVar.f6242a0 = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setTextStartPaddingResource(int i7) {
        d dVar = this.f4366e;
        if (dVar != null) {
            float dimension = dVar.f6246f0.getResources().getDimension(i7);
            if (dVar.f6242a0 != dimension) {
                dVar.f6242a0 = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z10) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.T(z10);
        }
        e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i7) {
        int resourceId;
        int i10 = 3;
        int i11 = f4362w;
        super(a7.a.a(context, attributeSet, i7, i11), attributeSet, i7);
        this.f4380t = new Rect();
        this.f4381u = new RectF();
        this.f4382v = new a(this);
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
        d dVar = new d(context2, attributeSet, i7);
        int[] iArr = R$styleable.Chip;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(dVar.f6246f0, attributeSet, iArr, i7, i11, new int[0]);
        int i12 = R$styleable.Chip_shapeAppearance;
        dVar.F0 = typedArrayObtainStyledAttributes.hasValue(i12);
        int i13 = R$styleable.Chip_chipSurfaceColor;
        Context context3 = dVar.f6246f0;
        ColorStateList colorStateListE = z7.d.e(context3, typedArrayObtainStyledAttributes, i13);
        if (dVar.f6265y != colorStateListE) {
            dVar.f6265y = colorStateListE;
            dVar.onStateChange(dVar.getState());
        }
        ColorStateList colorStateListE2 = z7.d.e(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_chipBackgroundColor);
        if (dVar.f6267z != colorStateListE2) {
            dVar.f6267z = colorStateListE2;
            dVar.onStateChange(dVar.getState());
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipMinHeight, 0.0f);
        if (dVar.A != dimension) {
            dVar.A = dimension;
            dVar.invalidateSelf();
            dVar.B();
        }
        int i14 = R$styleable.Chip_chipCornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            dVar.H(typedArrayObtainStyledAttributes.getDimension(i14, 0.0f));
        }
        dVar.M(z7.d.e(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_chipStrokeColor));
        dVar.N(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        dVar.W(z7.d.e(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_rippleColor));
        String text = typedArrayObtainStyledAttributes.getText(R$styleable.Chip_android_text);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(dVar.F, text);
        TextDrawableHelper textDrawableHelper = dVar.f6252l0;
        if (!zEquals) {
            dVar.F = text;
            textDrawableHelper.setTextWidthDirty(true);
            dVar.invalidateSelf();
            dVar.B();
        }
        int i15 = R$styleable.Chip_android_textAppearance;
        e eVar = (!typedArrayObtainStyledAttributes.hasValue(i15) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i15, 0)) == 0) ? null : new e(context3, resourceId);
        eVar.f9405k = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_android_textSize, eVar.f9405k);
        textDrawableHelper.setTextAppearance(eVar, context3);
        int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i16 == 1) {
            dVar.C0 = TextUtils.TruncateAt.START;
        } else if (i16 == 2) {
            dVar.C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i16 == 3) {
            dVar.C0 = TextUtils.TruncateAt.END;
        }
        dVar.L(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            dVar.L(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        dVar.I(z7.d.i(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_chipIcon));
        int i17 = R$styleable.Chip_chipIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            dVar.K(z7.d.e(context3, typedArrayObtainStyledAttributes, i17));
        }
        dVar.J(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        dVar.T(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            dVar.T(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        dVar.O(z7.d.i(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_closeIcon));
        dVar.S(z7.d.e(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_closeIconTint));
        dVar.Q(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        dVar.D(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_android_checkable, false));
        dVar.G(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            dVar.G(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        dVar.E(z7.d.i(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_checkedIcon));
        int i18 = R$styleable.Chip_checkedIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            dVar.F(z7.d.e(context3, typedArrayObtainStyledAttributes, i18));
        }
        dVar.V = c6.e.a(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_showMotionSpec);
        dVar.W = c6.e.a(context3, typedArrayObtainStyledAttributes, R$styleable.Chip_hideMotionSpec);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipStartPadding, 0.0f);
        if (dVar.X != dimension2) {
            dVar.X = dimension2;
            dVar.invalidateSelf();
            dVar.B();
        }
        dVar.V(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        dVar.U(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_textStartPadding, 0.0f);
        if (dVar.f6242a0 != dimension3) {
            dVar.f6242a0 = dimension3;
            dVar.invalidateSelf();
            dVar.B();
        }
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_textEndPadding, 0.0f);
        if (dVar.f6243b0 != dimension4) {
            dVar.f6243b0 = dimension4;
            dVar.invalidateSelf();
            dVar.B();
        }
        dVar.R(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        dVar.P(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipEndPadding, 0.0f);
        if (dVar.f6245e0 != dimension5) {
            dVar.f6245e0 = dimension5;
            dVar.invalidateSelf();
            dVar.B();
        }
        dVar.E0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, iArr, i7, i11, new int[0]);
        this.f4374n = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.Chip_ensureMinTouchTargetSize, false);
        this.f4376p = (int) Math.ceil(typedArrayObtainStyledAttributes2.getDimension(R$styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(ViewUtils.dpToPx(getContext(), 48))));
        typedArrayObtainStyledAttributes2.recycle();
        setChipDrawable(dVar);
        WeakHashMap weakHashMap = o0.f6329a;
        dVar.k(f0.i(this));
        TypedArray typedArrayObtainStyledAttributes3 = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, iArr, i7, i11, new int[0]);
        boolean zHasValue = typedArrayObtainStyledAttributes3.hasValue(i12);
        typedArrayObtainStyledAttributes3.recycle();
        this.f4378r = new b(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new j(this, i10));
        }
        setChecked(this.j);
        setText(dVar.F);
        setEllipsize(dVar.C0);
        h();
        if (!this.f4366e.D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f4374n) {
            setMinHeight(this.f4376p);
        }
        this.f4375o = getLayoutDirection();
    }

    public void setCheckedIconVisible(boolean z10) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.G(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        d dVar = this.f4366e;
        if (dVar != null) {
            dVar.L(z10);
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
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        d dVar = this.f4366e;
        if (dVar != null) {
            Context context2 = dVar.f6246f0;
            dVar.f6252l0.setTextAppearance(new e(context2, i7), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i7) {
        super.setTextAppearance(i7);
        d dVar = this.f4366e;
        if (dVar != null) {
            Context context = dVar.f6246f0;
            dVar.f6252l0.setTextAppearance(new e(context, i7), context);
        }
        h();
    }
}
