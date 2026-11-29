package com.google.android.material.card;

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
import b0.a;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import g6.c;
import pa.e;
import t2.d;
import w6.h;
import w6.l;
import w6.m;
import w6.x;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, x {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f4350l = {R.attr.state_checkable};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f4351m = {R.attr.state_checked};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f4352n = {R$attr.state_dragged};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f4353o = R$style.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f4354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4355i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4356k;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f4354h.f6059c.getBounds());
        return rectF;
    }

    public final void b() {
        c cVar = this.f4354h;
        RippleDrawable rippleDrawable = cVar.f6069o;
        if (rippleDrawable != null) {
            Rect bounds = rippleDrawable.getBounds();
            int i7 = bounds.bottom;
            cVar.f6069o.setBounds(bounds.left, bounds.top, bounds.right, i7 - 1);
            cVar.f6069o.setBounds(bounds.left, bounds.top, bounds.right, i7);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f4354h.f6059c.f10065a.f10050c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f4354h.d.f10065a.f10050c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f4354h.j;
    }

    public int getCheckedIconGravity() {
        return this.f4354h.f6062g;
    }

    public int getCheckedIconMargin() {
        return this.f4354h.f6060e;
    }

    public int getCheckedIconSize() {
        return this.f4354h.f6061f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f4354h.f6066l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f4354h.f6058b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f4354h.f6058b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f4354h.f6058b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f4354h.f6058b.top;
    }

    public float getProgress() {
        return this.f4354h.f6059c.f10065a.f10055i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f4354h.f6059c.h();
    }

    public ColorStateList getRippleColor() {
        return this.f4354h.f6065k;
    }

    public m getShapeAppearanceModel() {
        return this.f4354h.f6067m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f4354h.f6068n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f4354h.f6068n;
    }

    public int getStrokeWidth() {
        return this.f4354h.f6063h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d.u(this, this.f4354h.f6059c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 3);
        c cVar = this.f4354h;
        if (cVar != null && cVar.f6073s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4350l);
        }
        if (this.j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4351m);
        }
        if (this.f4356k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4352n);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.j);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        c cVar = this.f4354h;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f6073s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.j);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        this.f4354h.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f4355i) {
            c cVar = this.f4354h;
            if (!cVar.f6072r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                cVar.f6072r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f4354h.f6059c.l(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f2) {
        super.setCardElevation(f2);
        c cVar = this.f4354h;
        cVar.f6059c.k(cVar.f6057a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        h hVar = this.f4354h.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.l(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f4354h.f6073s = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.j != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f4354h.f(drawable);
    }

    public void setCheckedIconGravity(int i7) {
        c cVar = this.f4354h;
        if (cVar.f6062g != i7) {
            cVar.f6062g = i7;
            MaterialCardView materialCardView = cVar.f6057a;
            cVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i7) {
        this.f4354h.f6060e = i7;
    }

    public void setCheckedIconMarginResource(int i7) {
        if (i7 != -1) {
            this.f4354h.f6060e = getResources().getDimensionPixelSize(i7);
        }
    }

    public void setCheckedIconResource(int i7) {
        this.f4354h.f(e.n(getContext(), i7));
    }

    public void setCheckedIconSize(int i7) {
        this.f4354h.f6061f = i7;
    }

    public void setCheckedIconSizeResource(int i7) {
        if (i7 != 0) {
            this.f4354h.f6061f = getResources().getDimensionPixelSize(i7);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c cVar = this.f4354h;
        cVar.f6066l = colorStateList;
        Drawable drawable = cVar.j;
        if (drawable != null) {
            a.h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        c cVar = this.f4354h;
        if (cVar != null) {
            Drawable drawable = cVar.f6064i;
            MaterialCardView materialCardView = cVar.f6057a;
            Drawable drawableC = materialCardView.isClickable() ? cVar.c() : cVar.d;
            cVar.f6064i = drawableC;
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
        if (this.f4356k != z10) {
            this.f4356k = z10;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f2) {
        super.setMaxCardElevation(f2);
        this.f4354h.j();
    }

    public void setOnCheckedChangeListener(g6.a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        c cVar = this.f4354h;
        cVar.j();
        cVar.i();
    }

    public void setProgress(float f2) {
        c cVar = this.f4354h;
        cVar.f6059c.m(f2);
        h hVar = cVar.d;
        if (hVar != null) {
            hVar.m(f2);
        }
        h hVar2 = cVar.f6071q;
        if (hVar2 != null) {
            hVar2.m(f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f2) {
        super.setRadius(f2);
        c cVar = this.f4354h;
        l lVarF = cVar.f6067m.f();
        lVarF.c(f2);
        cVar.g(lVarF.a());
        cVar.f6064i.invalidateSelf();
        if (cVar.h()) {
            cVar.i();
        } else if (cVar.f6057a.getPreventCornerOverlap()) {
            h hVar = cVar.f6059c;
            if (!hVar.f10065a.f10048a.e(hVar.f())) {
                cVar.i();
            }
        }
        if (cVar.h()) {
            cVar.j();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c cVar = this.f4354h;
        cVar.f6065k = colorStateList;
        RippleDrawable rippleDrawable = cVar.f6069o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i7) {
        ColorStateList colorStateListQ = x1.d.q(getContext(), i7);
        c cVar = this.f4354h;
        cVar.f6065k = colorStateListQ;
        RippleDrawable rippleDrawable = cVar.f6069o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListQ);
        }
    }

    @Override // w6.x
    public void setShapeAppearanceModel(m mVar) {
        setClipToOutline(mVar.e(getBoundsAsRectF()));
        this.f4354h.g(mVar);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.f4354h;
        if (cVar.f6068n != colorStateList) {
            cVar.f6068n = colorStateList;
            h hVar = cVar.d;
            hVar.f10065a.j = cVar.f6063h;
            hVar.invalidateSelf();
            hVar.q(colorStateList);
        }
        invalidate();
    }

    public void setStrokeWidth(int i7) {
        c cVar = this.f4354h;
        if (i7 != cVar.f6063h) {
            cVar.f6063h = i7;
            h hVar = cVar.d;
            ColorStateList colorStateList = cVar.f6068n;
            hVar.f10065a.j = i7;
            hVar.invalidateSelf();
            hVar.q(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        c cVar = this.f4354h;
        cVar.j();
        cVar.i();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        c cVar = this.f4354h;
        if (cVar != null && cVar.f6073s && isEnabled()) {
            this.j = !this.j;
            refreshDrawableState();
            b();
            boolean z10 = this.j;
            Drawable drawable = cVar.j;
            if (drawable != null) {
                drawable.setAlpha(z10 ? 255 : 0);
            }
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4353o;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.j = false;
        this.f4356k = false;
        this.f4355i = true;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MaterialCardView, i7, i10, new int[0]);
        c cVar = new c(this, attributeSet, i7);
        this.f4354h = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        h hVar = cVar.f6059c;
        hVar.l(cardBackgroundColor);
        cVar.f6058b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.i();
        MaterialCardView materialCardView = cVar.f6057a;
        ColorStateList colorStateListE = z7.d.e(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_strokeColor);
        cVar.f6068n = colorStateListE;
        if (colorStateListE == null) {
            cVar.f6068n = ColorStateList.valueOf(-1);
        }
        cVar.f6063h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        cVar.f6073s = z10;
        materialCardView.setLongClickable(z10);
        cVar.f6066l = z7.d.e(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_checkedIconTint);
        cVar.f(z7.d.i(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_checkedIcon));
        cVar.f6061f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0);
        cVar.f6060e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0);
        cVar.f6062g = typedArrayObtainStyledAttributes.getInteger(R$styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateListE2 = z7.d.e(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_rippleColor);
        cVar.f6065k = colorStateListE2;
        if (colorStateListE2 == null) {
            cVar.f6065k = ColorStateList.valueOf(e.k(materialCardView, R$attr.colorControlHighlight));
        }
        ColorStateList colorStateListE3 = z7.d.e(materialCardView.getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialCardView_cardForegroundColor);
        h hVar2 = cVar.d;
        hVar2.l(colorStateListE3 == null ? ColorStateList.valueOf(0) : colorStateListE3);
        RippleDrawable rippleDrawable = cVar.f6069o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.f6065k);
        }
        hVar.k(materialCardView.getCardElevation());
        float f2 = cVar.f6063h;
        ColorStateList colorStateList = cVar.f6068n;
        hVar2.f10065a.j = f2;
        hVar2.invalidateSelf();
        hVar2.q(colorStateList);
        materialCardView.setBackgroundInternal(cVar.d(hVar));
        Drawable drawableC = materialCardView.isClickable() ? cVar.c() : hVar2;
        cVar.f6064i = drawableC;
        materialCardView.setForeground(cVar.d(drawableC));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i7) {
        this.f4354h.f6059c.l(ColorStateList.valueOf(i7));
    }

    public void setStrokeColor(int i7) {
        setStrokeColor(ColorStateList.valueOf(i7));
    }
}
