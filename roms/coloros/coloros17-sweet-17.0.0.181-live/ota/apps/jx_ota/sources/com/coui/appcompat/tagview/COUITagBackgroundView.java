package com.coui.appcompat.tagview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.support.reddot.R$attr;
import com.support.reddot.R$styleable;
import i6.e;
import i6.h;
import i6.l;
import i6.m;
import i6.n;
import v6.a;
import y2.c;

/* JADX INFO: loaded from: classes.dex */
public class COUITagBackgroundView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4751b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f4753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f4756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f4757j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Path f4758p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RectF f4759r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f4760s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4761t;

    public COUITagBackgroundView(Context context) {
        this(context, null);
    }

    public final void a() {
        e eVar = new e(0);
        e eVar2 = new e(0);
        e eVar3 = new e(0);
        e eVar4 = new e(0);
        float f3 = this.c;
        a aVarN = a.a.n(0);
        l.b(aVarN);
        i6.a aVar = new i6.a(f3);
        float f10 = this.f4752e;
        a aVarN2 = a.a.n(0);
        l.b(aVarN2);
        i6.a aVar2 = new i6.a(f10);
        float f11 = this.f4751b;
        a aVarN3 = a.a.n(0);
        l.b(aVarN3);
        i6.a aVar3 = new i6.a(f11);
        float f12 = this.d;
        a aVarN4 = a.a.n(0);
        l.b(aVarN4);
        i6.a aVar4 = new i6.a(f12);
        m mVar = new m();
        mVar.f9839a = aVarN3;
        mVar.f9840b = aVarN;
        mVar.c = aVarN2;
        mVar.d = aVarN4;
        mVar.f9841e = aVar3;
        mVar.f9842f = aVar;
        mVar.f9843g = aVar2;
        mVar.f9844h = aVar4;
        mVar.f9845i = eVar;
        mVar.f9846j = eVar2;
        mVar.f9847k = eVar3;
        mVar.f9848l = eVar4;
        this.f4757j = mVar;
        this.f4761t = true;
    }

    public final void b() {
        h hVar = this.f4760s;
        if (hVar == null) {
            this.f4760s = new h(this.f4757j);
        } else {
            hVar.setShapeAppearanceModel(this.f4757j);
        }
        this.f4760s.q();
        this.f4760s.j(getContext());
        this.f4760s.m(this.f4753f);
        h hVar2 = this.f4760s;
        float f3 = this.f4754g;
        ColorStateList colorStateList = this.f4756i;
        hVar2.f9808a.f9799j = f3;
        hVar2.invalidateSelf();
        hVar2.r(colorStateList);
    }

    public final void c() {
        setBackground(this.f4760s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z10 = this.f4761t;
        Path path = this.f4758p;
        if (z10) {
            RectF rectF = this.f4759r;
            rectF.set(getBackground().getBounds());
            n.f9849a.a(this.f4757j, 1.0f, rectF, null, path);
            this.f4761t = false;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public int getCardBLCornerRadius() {
        return this.d;
    }

    public int getCardBRCornerRadius() {
        return this.f4752e;
    }

    public int getCardCornerRadius() {
        return this.f4750a;
    }

    public int getCardTLCornerRadius() {
        return this.f4751b;
    }

    public int getCardTRCornerRadius() {
        return this.c;
    }

    public ColorStateList getColorStateList() {
        return this.f4753f;
    }

    public h getMaterialShapeDrawable() {
        return this.f4760s;
    }

    public int getStrokeColor() {
        return this.f4755h;
    }

    public ColorStateList getStrokeStateColor() {
        return this.f4756i;
    }

    public float getStrokeWidth() {
        return this.f4754g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).setClipChildren(false);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        this.f4761t = true;
    }

    public void setCardBLCornerRadius(int i9) {
        this.d = i9;
        a();
        b();
        c();
    }

    public void setCardBRCornerRadius(int i9) {
        this.f4752e = i9;
        a();
        b();
        c();
    }

    public void setCardCornerRadius(int i9) {
        this.f4750a = i9;
        this.d = i9;
        this.f4752e = i9;
        this.f4751b = i9;
        this.c = i9;
        a();
        b();
        c();
    }

    public void setCardTLCornerRadius(int i9) {
        this.f4751b = i9;
        a();
        b();
        c();
    }

    public void setCardTRCornerRadius(int i9) {
        this.c = i9;
        a();
        b();
        c();
    }

    public void setColorStateList(ColorStateList colorStateList) {
        this.f4753f = colorStateList;
        a();
        b();
        c();
    }

    public void setStrokeColor(int i9) {
        this.f4755h = i9;
        setStrokeStateColor(ColorStateList.valueOf(i9));
    }

    public void setStrokeStateColor(ColorStateList colorStateList) {
        this.f4756i = colorStateList;
        a();
        b();
        c();
    }

    public void setStrokeWidth(float f3) {
        this.f4754g = f3;
        a();
        b();
        c();
    }

    public COUITagBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITagBackgroundView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4754g = 0.0f;
        this.f4755h = 0;
        this.f4756i = ColorStateList.valueOf(0);
        this.f4758p = new Path();
        this.f4759r = new RectF();
        this.f4761t = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITagBackgroundView);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagCornerRadius, 0);
        this.f4750a = dimensionPixelSize;
        this.f4751b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagTLCornerRadius, dimensionPixelSize);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagTRCornerRadius, this.f4750a);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagBLCornerRadius, this.f4750a);
        this.f4752e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagBRCornerRadius, this.f4750a);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUITagBackgroundView_couiTagBackgroundColor);
        this.f4753f = colorStateList;
        if (colorStateList == null) {
            int i10 = R$attr.couiColorBackgroundWithTag;
            int[] iArr = c.f13650a;
            iArr[0] = i10;
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                this.f4753f = ColorStateList.valueOf(color);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUITagBackgroundView_couiTagStrokeColor);
        this.f4756i = colorStateList2;
        if (colorStateList2 == null) {
            this.f4756i = ColorStateList.valueOf(0);
        }
        new Paint(1).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f4754g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagStrokeWidth, 0);
        a();
        b();
        c();
    }
}
