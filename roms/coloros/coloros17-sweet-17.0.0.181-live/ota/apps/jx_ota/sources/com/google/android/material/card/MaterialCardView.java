package com.google.android.material.card;

import a.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import i6.h;
import i6.l;
import i6.m;
import i6.w;
import r.g;
import s5.c;
import v.b;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, w {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f5431r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f5432s = {R.attr.state_checked};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f5433t = {R$attr.state_dragged};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f5434u = R$style.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f5435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5437j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5438p;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f5435h.c.getBounds());
        return rectF;
    }

    public final void b() {
        c cVar = this.f5435h;
        RippleDrawable rippleDrawable = cVar.f12989o;
        if (rippleDrawable != null) {
            Rect bounds = rippleDrawable.getBounds();
            int i9 = bounds.bottom;
            cVar.f12989o.setBounds(bounds.left, bounds.top, bounds.right, i9 - 1);
            cVar.f12989o.setBounds(bounds.left, bounds.top, bounds.right, i9);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f5435h.c.f9808a.c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f5435h.d.f9808a.c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f5435h.f12984j;
    }

    public int getCheckedIconGravity() {
        return this.f5435h.f12981g;
    }

    public int getCheckedIconMargin() {
        return this.f5435h.f12979e;
    }

    public int getCheckedIconSize() {
        return this.f5435h.f12980f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f5435h.f12986l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f5435h.f12978b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f5435h.f12978b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f5435h.f12978b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f5435h.f12978b.top;
    }

    public float getProgress() {
        return this.f5435h.c.f9808a.f9798i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f5435h.c.h();
    }

    public ColorStateList getRippleColor() {
        return this.f5435h.f12985k;
    }

    public m getShapeAppearanceModel() {
        return this.f5435h.f12987m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f5435h.f12988n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f5435h.f12988n;
    }

    public int getStrokeWidth() {
        return this.f5435h.f12982h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f5437j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.N(this, this.f5435h.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 3);
        c cVar = this.f5435h;
        if (cVar != null && cVar.f12993s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5431r);
        }
        if (this.f5437j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5432s);
        }
        if (this.f5438p) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5433t);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f5437j);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        c cVar = this.f5435h;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f12993s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f5437j);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        this.f5435h.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f5436i) {
            c cVar = this.f5435h;
            if (!cVar.f12992r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                cVar.f12992r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f5435h.c.m(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f3) {
        super.setCardElevation(f3);
        c cVar = this.f5435h;
        cVar.c.l(cVar.f12977a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        h hVar = this.f5435h.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.m(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f5435h.f12993s = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f5437j != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f5435h.f(drawable);
    }

    public void setCheckedIconGravity(int i9) {
        c cVar = this.f5435h;
        if (cVar.f12981g != i9) {
            cVar.f12981g = i9;
            MaterialCardView materialCardView = cVar.f12977a;
            cVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i9) {
        this.f5435h.f12979e = i9;
    }

    public void setCheckedIconMarginResource(int i9) {
        if (i9 != -1) {
            this.f5435h.f12979e = getResources().getDimensionPixelSize(i9);
        }
    }

    public void setCheckedIconResource(int i9) {
        this.f5435h.f(hg.c.s(getContext(), i9));
    }

    public void setCheckedIconSize(int i9) {
        this.f5435h.f12980f = i9;
    }

    public void setCheckedIconSizeResource(int i9) {
        if (i9 != 0) {
            this.f5435h.f12980f = getResources().getDimensionPixelSize(i9);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c cVar = this.f5435h;
        cVar.f12986l = colorStateList;
        Drawable drawable = cVar.f12984j;
        if (drawable != null) {
            b.h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        c cVar = this.f5435h;
        if (cVar != null) {
            Drawable drawable = cVar.f12983i;
            MaterialCardView materialCardView = cVar.f12977a;
            Drawable drawableC = materialCardView.isClickable() ? cVar.c() : cVar.d;
            cVar.f12983i = drawableC;
            if (drawable != drawableC) {
                if (materialCardView.getForeground() instanceof InsetDrawable) {
                    ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
                } else {
                    materialCardView.setForeground(cVar.d(drawableC));
                }
            }
        }
    }

    public void setDragged(boolean z10) {
        if (this.f5438p != z10) {
            this.f5438p = z10;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f3) {
        super.setMaxCardElevation(f3);
        this.f5435h.j();
    }

    public void setOnCheckedChangeListener(s5.a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        c cVar = this.f5435h;
        cVar.j();
        cVar.i();
    }

    public void setProgress(float f3) {
        c cVar = this.f5435h;
        cVar.c.n(f3);
        h hVar = cVar.d;
        if (hVar != null) {
            hVar.n(f3);
        }
        h hVar2 = cVar.f12991q;
        if (hVar2 != null) {
            hVar2.n(f3);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f3) {
        super.setRadius(f3);
        c cVar = this.f5435h;
        l lVarF = cVar.f12987m.f();
        lVarF.c(f3);
        cVar.g(lVarF.a());
        cVar.f12983i.invalidateSelf();
        if (cVar.h() || (cVar.f12977a.getPreventCornerOverlap() && !cVar.c.k())) {
            cVar.i();
        }
        if (cVar.h()) {
            cVar.j();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c cVar = this.f5435h;
        cVar.f12985k = colorStateList;
        RippleDrawable rippleDrawable = cVar.f12989o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i9) {
        ColorStateList colorStateListC = g.c(i9, getContext());
        c cVar = this.f5435h;
        cVar.f12985k = colorStateListC;
        RippleDrawable rippleDrawable = cVar.f12989o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListC);
        }
    }

    @Override // i6.w
    public void setShapeAppearanceModel(m mVar) {
        setClipToOutline(mVar.e(getBoundsAsRectF()));
        this.f5435h.g(mVar);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.f5435h;
        if (cVar.f12988n != colorStateList) {
            cVar.f12988n = colorStateList;
            h hVar = cVar.d;
            hVar.f9808a.f9799j = cVar.f12982h;
            hVar.invalidateSelf();
            hVar.r(colorStateList);
        }
        invalidate();
    }

    public void setStrokeWidth(int i9) {
        c cVar = this.f5435h;
        if (i9 != cVar.f12982h) {
            cVar.f12982h = i9;
            h hVar = cVar.d;
            ColorStateList colorStateList = cVar.f12988n;
            hVar.f9808a.f9799j = i9;
            hVar.invalidateSelf();
            hVar.r(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        c cVar = this.f5435h;
        cVar.j();
        cVar.i();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        c cVar = this.f5435h;
        if (cVar != null && cVar.f12993s && isEnabled()) {
            this.f5437j = !this.f5437j;
            refreshDrawableState();
            b();
            boolean z10 = this.f5437j;
            Drawable drawable = cVar.f12984j;
            if (drawable != null) {
                drawable.setAlpha(z10 ? 255 : 0);
            }
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5434u;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5437j = false;
        this.f5438p = false;
        this.f5436i = true;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MaterialCardView, i9, i10, new int[0]);
        c cVar = new c(this, attributeSet, i9, i10);
        this.f5435h = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        h hVar = cVar.c;
        hVar.m(cardBackgroundColor);
        cVar.f12978b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.i();
        MaterialCardView materialCardView = cVar.f12977a;
        ColorStateList colorStateListP = hg.c.p(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_strokeColor);
        cVar.f12988n = colorStateListP;
        if (colorStateListP == null) {
            cVar.f12988n = ColorStateList.valueOf(-1);
        }
        cVar.f12982h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        cVar.f12993s = z10;
        materialCardView.setLongClickable(z10);
        cVar.f12986l = hg.c.p(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_checkedIconTint);
        cVar.f(hg.c.t(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_checkedIcon));
        cVar.f12980f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0);
        cVar.f12979e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0);
        cVar.f12981g = typedArrayObtainStyledAttributes.getInteger(R$styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateListP2 = hg.c.p(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_rippleColor);
        cVar.f12985k = colorStateListP2;
        if (colorStateListP2 == null) {
            cVar.f12985k = ColorStateList.valueOf(e9.a.y(materialCardView, R$attr.colorControlHighlight));
        }
        ColorStateList colorStateListP3 = hg.c.p(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_cardForegroundColor);
        h hVar2 = cVar.d;
        hVar2.m(colorStateListP3 == null ? ColorStateList.valueOf(0) : colorStateListP3);
        RippleDrawable rippleDrawable = cVar.f12989o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.f12985k);
        }
        hVar.l(materialCardView.getCardElevation());
        float f3 = cVar.f12982h;
        ColorStateList colorStateList = cVar.f12988n;
        hVar2.f9808a.f9799j = f3;
        hVar2.invalidateSelf();
        hVar2.r(colorStateList);
        materialCardView.setBackgroundInternal(cVar.d(hVar));
        Drawable drawableC = materialCardView.isClickable() ? cVar.c() : hVar2;
        cVar.f12983i = drawableC;
        materialCardView.setForeground(cVar.d(drawableC));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i9) {
        this.f5435h.c.m(ColorStateList.valueOf(i9));
    }

    public void setStrokeColor(int i9) {
        setStrokeColor(ColorStateList.valueOf(i9));
    }
}
