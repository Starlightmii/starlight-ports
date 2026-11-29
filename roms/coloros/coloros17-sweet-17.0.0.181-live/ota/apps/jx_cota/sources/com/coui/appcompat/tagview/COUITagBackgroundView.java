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
import s5.c;
import t2.d;
import w6.a;
import w6.e;
import w6.h;
import w6.l;
import w6.m;
import w6.n;

/* JADX INFO: loaded from: classes.dex */
public class COUITagBackgroundView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4026c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f4028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f4031i;
    public m j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f4032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f4033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f4034m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4035n;

    public COUITagBackgroundView(Context context) {
        this(context, null);
    }

    public final void a() {
        e eVar = new e(0);
        e eVar2 = new e(0);
        e eVar3 = new e(0);
        e eVar4 = new e(0);
        float f2 = this.f4026c;
        pa.e eVarH = d.h(0);
        l.b(eVarH);
        a aVar = new a(f2);
        float f10 = this.f4027e;
        pa.e eVarH2 = d.h(0);
        l.b(eVarH2);
        a aVar2 = new a(f10);
        float f11 = this.f4025b;
        pa.e eVarH3 = d.h(0);
        l.b(eVarH3);
        a aVar3 = new a(f11);
        float f12 = this.d;
        pa.e eVarH4 = d.h(0);
        l.b(eVarH4);
        a aVar4 = new a(f12);
        m mVar = new m();
        mVar.f10099a = eVarH3;
        mVar.f10100b = eVarH;
        mVar.f10101c = eVarH2;
        mVar.d = eVarH4;
        mVar.f10102e = aVar3;
        mVar.f10103f = aVar;
        mVar.f10104g = aVar2;
        mVar.f10105h = aVar4;
        mVar.f10106i = eVar;
        mVar.j = eVar2;
        mVar.f10107k = eVar3;
        mVar.f10108l = eVar4;
        this.j = mVar;
        this.f4035n = true;
    }

    public final void b() {
        h hVar = this.f4034m;
        if (hVar == null) {
            this.f4034m = new h(this.j);
        } else {
            hVar.setShapeAppearanceModel(this.j);
        }
        this.f4034m.p();
        this.f4034m.j(getContext());
        this.f4034m.l(this.f4028f);
        h hVar2 = this.f4034m;
        float f2 = this.f4029g;
        ColorStateList colorStateList = this.f4031i;
        hVar2.f10065a.j = f2;
        hVar2.invalidateSelf();
        hVar2.q(colorStateList);
    }

    public final void c() {
        setBackground(this.f4034m);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z10 = this.f4035n;
        Path path = this.f4032k;
        if (z10) {
            RectF rectF = this.f4033l;
            rectF.set(getBackground().getBounds());
            n.f10109a.a(this.j, 1.0f, rectF, null, path);
            this.f4035n = false;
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
        return this.f4027e;
    }

    public int getCardCornerRadius() {
        return this.f4024a;
    }

    public int getCardTLCornerRadius() {
        return this.f4025b;
    }

    public int getCardTRCornerRadius() {
        return this.f4026c;
    }

    public ColorStateList getColorStateList() {
        return this.f4028f;
    }

    public h getMaterialShapeDrawable() {
        return this.f4034m;
    }

    public int getStrokeColor() {
        return this.f4030h;
    }

    public ColorStateList getStrokeStateColor() {
        return this.f4031i;
    }

    public float getStrokeWidth() {
        return this.f4029g;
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
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        this.f4035n = true;
    }

    public void setCardBLCornerRadius(int i7) {
        this.d = i7;
        a();
        b();
        c();
    }

    public void setCardBRCornerRadius(int i7) {
        this.f4027e = i7;
        a();
        b();
        c();
    }

    public void setCardCornerRadius(int i7) {
        this.f4024a = i7;
        this.d = i7;
        this.f4027e = i7;
        this.f4025b = i7;
        this.f4026c = i7;
        a();
        b();
        c();
    }

    public void setCardTLCornerRadius(int i7) {
        this.f4025b = i7;
        a();
        b();
        c();
    }

    public void setCardTRCornerRadius(int i7) {
        this.f4026c = i7;
        a();
        b();
        c();
    }

    public void setColorStateList(ColorStateList colorStateList) {
        this.f4028f = colorStateList;
        a();
        b();
        c();
    }

    public void setStrokeColor(int i7) {
        this.f4030h = i7;
        setStrokeStateColor(ColorStateList.valueOf(i7));
    }

    public void setStrokeStateColor(ColorStateList colorStateList) {
        this.f4031i = colorStateList;
        a();
        b();
        c();
    }

    public void setStrokeWidth(float f2) {
        this.f4029g = f2;
        a();
        b();
        c();
    }

    public COUITagBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITagBackgroundView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f4029g = 0.0f;
        this.f4030h = 0;
        this.f4031i = ColorStateList.valueOf(0);
        this.f4032k = new Path();
        this.f4033l = new RectF();
        this.f4035n = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITagBackgroundView);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagCornerRadius, 0);
        this.f4024a = dimensionPixelSize;
        this.f4025b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagTLCornerRadius, dimensionPixelSize);
        this.f4026c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagTRCornerRadius, this.f4024a);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagBLCornerRadius, this.f4024a);
        this.f4027e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagBRCornerRadius, this.f4024a);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUITagBackgroundView_couiTagBackgroundColor);
        this.f4028f = colorStateList;
        if (colorStateList == null) {
            int i10 = R$attr.couiColorBackgroundWithTag;
            int[] iArr = c.f8973a;
            iArr[0] = i10;
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                this.f4028f = ColorStateList.valueOf(color);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUITagBackgroundView_couiTagStrokeColor);
        this.f4031i = colorStateList2;
        if (colorStateList2 == null) {
            this.f4031i = ColorStateList.valueOf(0);
        }
        new Paint(1).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f4029g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagBackgroundView_couiTagStrokeWidth, 0);
        a();
        b();
        c();
    }
}
