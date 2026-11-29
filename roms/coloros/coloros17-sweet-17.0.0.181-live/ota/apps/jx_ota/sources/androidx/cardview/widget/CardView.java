package androidx.cardview.widget;

import a8.d;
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
import k9.a;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f915f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f916g = new a(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f918b;
    public final Rect c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f919e;

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((j.a) ((Drawable) this.f919e.f167b)).f10254h;
    }

    public float getCardElevation() {
        return ((CardView) this.f919e.c).getElevation();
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
        return ((j.a) ((Drawable) this.f919e.f167b)).f10251e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f918b;
    }

    public float getRadius() {
        return ((j.a) ((Drawable) this.f919e.f167b)).f10249a;
    }

    public boolean getUseCompatPadding() {
        return this.f917a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
    }

    public void setCardBackgroundColor(int i9) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i9);
        j.a aVar = (j.a) ((Drawable) this.f919e.f167b);
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f10254h = colorStateListValueOf;
        aVar.f10250b.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f10254h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f3) {
        ((CardView) this.f919e.c).setElevation(f3);
    }

    public void setMaxCardElevation(float f3) {
        f916g.r(this.f919e, f3);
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
        if (z10 != this.f918b) {
            this.f918b = z10;
            a aVar = f916g;
            d dVar = this.f919e;
            aVar.r(dVar, ((j.a) ((Drawable) dVar.f167b)).f10251e);
        }
    }

    public void setRadius(float f3) {
        j.a aVar = (j.a) ((Drawable) this.f919e.f167b);
        if (f3 == aVar.f10249a) {
            return;
        }
        aVar.f10249a = f3;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f917a != z10) {
            this.f917a = z10;
            a aVar = f916g;
            d dVar = this.f919e;
            aVar.r(dVar, ((j.a) ((Drawable) dVar.f167b)).f10251e);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i9) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i9);
        Rect rect = new Rect();
        this.c = rect;
        this.d = new Rect();
        d dVar = new d(this);
        this.f919e = dVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CardView, i9, R$style.CardView);
        int i10 = R$styleable.CardView_cardBackgroundColor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(i10);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f915f);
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
        this.f917a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardUseCompatPadding, false);
        this.f918b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        a aVar = f916g;
        j.a aVar2 = new j.a(colorStateListValueOf, dimension);
        dVar.f167b = aVar2;
        setBackgroundDrawable(aVar2);
        setClipToOutline(true);
        setElevation(dimension2);
        aVar.r(dVar, dimension3);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        j.a aVar = (j.a) ((Drawable) this.f919e.f167b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f10254h = colorStateList;
        aVar.f10250b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f10254h.getDefaultColor()));
        aVar.invalidateSelf();
    }
}
