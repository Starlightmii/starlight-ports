package com.coui.appcompat.cardview;

import aa.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.support.cardview.R$color;
import com.support.cardview.R$styleable;
import te.a;

/* JADX INFO: loaded from: classes.dex */
public class COUICardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f3401f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f3402g = new a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3404b;
    public final Rect c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f3405e;

    public COUICardView(Context context) {
        super(context);
        this.c = new Rect();
        this.d = new Rect();
        this.f3405e = new g(this);
        b(context, null, 0);
    }

    public final void b(Context context, AttributeSet attributeSet, int i9) {
        ColorStateList colorStateListValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardView, i9, 0);
        int i10 = R$styleable.COUICardView_cardBackgroundColor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(i10);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f3401f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(R$color.cardview_light_background) : getResources().getColor(R$color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUICardView_cardCornerRadius, 0.0f);
        float f3 = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUICardView_couiCardCornerWeight, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUICardView_couiCardRoundCornerRadius, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUICardView_cardElevation, 0.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUICardView_cardMaxElevation, 0.0f);
        this.f3403a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICardView_cardUseCompatPadding, false);
        this.f3404b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_contentPadding, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_contentPaddingLeft, dimensionPixelSize);
        Rect rect = this.c;
        rect.left = dimensionPixelSize2;
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_contentPaddingBottom, dimensionPixelSize);
        if (dimension3 > dimension4) {
            dimension4 = dimension3;
        }
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        a aVar = f3402g;
        q1.a aVar2 = new q1.a(colorStateListValueOf, dimension, f3, dimension2);
        g gVar = this.f3405e;
        gVar.f195b = aVar2;
        COUICardView cOUICardView = (COUICardView) gVar.c;
        cOUICardView.setBackgroundDrawable(aVar2);
        cOUICardView.setClipToOutline(true);
        cOUICardView.setElevation(dimension3);
        aVar.s(gVar, dimension4);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((q1.a) ((Drawable) this.f3405e.f195b)).f12618j;
    }

    public float getCardElevation() {
        return ((COUICardView) this.f3405e.c).getElevation();
    }

    public float getCardRoundCornerRadius() {
        return ((q1.a) ((Drawable) this.f3405e.f195b)).f12611a;
    }

    public int getContentPaddingBottom() {
        return this.c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.c.left;
    }

    public int getContentPaddingRight() {
        return this.c.right;
    }

    public int getContentPaddingTop() {
        return this.c.top;
    }

    public float getMaxCardElevation() {
        return ((q1.a) ((Drawable) this.f3405e.f195b)).f12615g;
    }

    public boolean getPreventCornerOverlap() {
        return this.f3404b;
    }

    public float getRadius() {
        return ((q1.a) ((Drawable) this.f3405e.f195b)).f12612b;
    }

    public boolean getUseCompatPadding() {
        return this.f3403a;
    }

    public float getWeight() {
        return ((q1.a) ((Drawable) this.f3405e.f195b)).c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
    }

    public void setCardBackgroundColor(int i9) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i9);
        q1.a aVar = (q1.a) ((Drawable) this.f3405e.f195b);
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f12618j = colorStateListValueOf;
        aVar.d.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f12618j.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f3) {
        ((COUICardView) this.f3405e.c).setElevation(f3);
    }

    public void setCardRoundCornerRadius(float f3) {
        q1.a aVar = (q1.a) ((Drawable) this.f3405e.f195b);
        if (f3 == aVar.f12611a) {
            return;
        }
        aVar.f12611a = f3;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setMaxCardElevation(float f3) {
        f3402g.s(this.f3405e, f3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i9) {
        super.setMinimumHeight(i9);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i9) {
        super.setMinimumWidth(i9);
    }

    @Override // android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i9, int i10, int i11, int i12) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f3404b) {
            this.f3404b = z10;
            a aVar = f3402g;
            g gVar = this.f3405e;
            aVar.s(gVar, ((q1.a) ((Drawable) gVar.f195b)).f12615g);
        }
    }

    public void setRadius(float f3) {
        q1.a aVar = (q1.a) ((Drawable) this.f3405e.f195b);
        if (f3 == aVar.f12612b) {
            return;
        }
        aVar.f12612b = f3;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f3403a != z10) {
            this.f3403a = z10;
            a aVar = f3402g;
            g gVar = this.f3405e;
            aVar.s(gVar, ((q1.a) ((Drawable) gVar.f195b)).f12615g);
        }
    }

    public void setWeight(float f3) {
        q1.a aVar = (q1.a) ((Drawable) this.f3405e.f195b);
        if (f3 == aVar.c) {
            return;
        }
        aVar.c = f3;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public COUICardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new Rect();
        this.f3405e = new g(this);
        b(context, attributeSet, 0);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        q1.a aVar = (q1.a) ((Drawable) this.f3405e.f195b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f12618j = colorStateList;
        aVar.d.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f12618j.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public COUICardView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.c = new Rect();
        this.d = new Rect();
        this.f3405e = new g(this);
        b(context, attributeSet, i9);
    }
}
