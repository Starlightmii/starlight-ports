package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.cardview.R$attr;
import androidx.cardview.R$color;
import androidx.cardview.R$style;
import androidx.cardview.R$styleable;
import k.a;
import r2.b;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f903f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f904g = new b(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f907c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f908e;

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((a) ((Drawable) this.f908e.f10276b)).f6473h;
    }

    public float getCardElevation() {
        return ((CardView) this.f908e.f10277c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f907c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f907c.left;
    }

    public int getContentPaddingRight() {
        return this.f907c.right;
    }

    public int getContentPaddingTop() {
        return this.f907c.top;
    }

    public float getMaxCardElevation() {
        return ((a) ((Drawable) this.f908e.f10276b)).f6470e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f906b;
    }

    public float getRadius() {
        return ((a) ((Drawable) this.f908e.f10276b)).f6467a;
    }

    public boolean getUseCompatPadding() {
        return this.f905a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
    }

    public void setCardBackgroundColor(int i7) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i7);
        a aVar = (a) ((Drawable) this.f908e.f10276b);
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f6473h = colorStateListValueOf;
        aVar.f6468b.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f6473h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f2) {
        ((CardView) this.f908e.f10277c).setElevation(f2);
    }

    public void setMaxCardElevation(float f2) {
        f904g.u(this.f908e, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i7) {
        super.setMinimumHeight(i7);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i7) {
        super.setMinimumWidth(i7);
    }

    @Override // android.view.View
    public final void setPadding(int i7, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i7, int i10, int i11, int i12) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f906b) {
            this.f906b = z10;
            b bVar = f904g;
            i iVar = this.f908e;
            bVar.u(iVar, ((a) ((Drawable) iVar.f10276b)).f6470e);
        }
    }

    public void setRadius(float f2) {
        a aVar = (a) ((Drawable) this.f908e.f10276b);
        if (f2 == aVar.f6467a) {
            return;
        }
        aVar.f6467a = f2;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f905a != z10) {
            this.f905a = z10;
            b bVar = f904g;
            i iVar = this.f908e;
            bVar.u(iVar, ((a) ((Drawable) iVar.f10276b)).f6470e);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i7) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i7);
        Rect rect = new Rect();
        this.f907c = rect;
        this.d = new Rect();
        i iVar = new i(this);
        this.f908e = iVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CardView, i7, R$style.CardView);
        int i10 = R$styleable.CardView_cardBackgroundColor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(i10);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f903f);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(R$color.cardview_light_background);
            } else {
                color = getResources().getColor(R$color.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardElevation, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardMaxElevation, 0.0f);
        this.f905a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardUseCompatPadding, false);
        this.f906b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        b bVar = f904g;
        a aVar = new a(colorStateListValueOf, dimension);
        iVar.f10276b = aVar;
        setBackgroundDrawable(aVar);
        setClipToOutline(true);
        setElevation(dimension2);
        bVar.u(iVar, dimension3);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        a aVar = (a) ((Drawable) this.f908e.f10276b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f6473h = colorStateList;
        aVar.f6468b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f6473h.getDefaultColor()));
        aVar.invalidateSelf();
    }
}
