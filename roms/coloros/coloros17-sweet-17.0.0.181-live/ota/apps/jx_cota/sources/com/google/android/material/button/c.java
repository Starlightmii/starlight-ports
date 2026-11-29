package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.R$attr;
import i0.o0;
import java.util.WeakHashMap;
import w6.h;
import w6.m;
import w6.x;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f4326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f4327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4328c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4333i;
    public ColorStateList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f4336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4337n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4338o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4339p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RippleDrawable f4341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4342s;

    public c(MaterialButton materialButton, m mVar) {
        this.f4326a = materialButton;
        this.f4327b = mVar;
    }

    public final x a() {
        RippleDrawable rippleDrawable = this.f4341r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4341r.getNumberOfLayers() > 2 ? (x) this.f4341r.getDrawable(2) : (x) this.f4341r.getDrawable(1);
    }

    public final h b(boolean z10) {
        RippleDrawable rippleDrawable = this.f4341r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (h) ((LayerDrawable) ((InsetDrawable) this.f4341r.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void c(m mVar) {
        this.f4327b = mVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(mVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(mVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(mVar);
        }
    }

    public final void d(int i7, int i10) {
        WeakHashMap weakHashMap = o0.f6329a;
        MaterialButton materialButton = this.f4326a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i11 = this.f4329e;
        int i12 = this.f4330f;
        this.f4330f = i10;
        this.f4329e = i7;
        if (!this.f4338o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i7) - i11, paddingEnd, (paddingBottom + i10) - i12);
    }

    public final void e() {
        h hVar = new h(this.f4327b);
        MaterialButton materialButton = this.f4326a;
        hVar.j(materialButton.getContext());
        b0.a.h(hVar, this.j);
        PorterDuff.Mode mode = this.f4333i;
        if (mode != null) {
            b0.a.i(hVar, mode);
        }
        float f2 = this.f4332h;
        ColorStateList colorStateList = this.f4334k;
        hVar.f10065a.j = f2;
        hVar.invalidateSelf();
        hVar.q(colorStateList);
        h hVar2 = new h(this.f4327b);
        hVar2.setTint(0);
        float f10 = this.f4332h;
        int iK = this.f4337n ? pa.e.k(materialButton, R$attr.colorSurface) : 0;
        hVar2.f10065a.j = f10;
        hVar2.invalidateSelf();
        hVar2.q(ColorStateList.valueOf(iK));
        h hVar3 = new h(this.f4327b);
        this.f4336m = hVar3;
        b0.a.g(hVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(u6.a.b(this.f4335l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{hVar2, hVar}), this.f4328c, this.f4329e, this.d, this.f4330f), this.f4336m);
        this.f4341r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        h hVarB = b(false);
        if (hVarB != null) {
            hVarB.k(this.f4342s);
        }
    }

    public final void f() {
        h hVarB = b(false);
        h hVarB2 = b(true);
        if (hVarB != null) {
            float f2 = this.f4332h;
            ColorStateList colorStateList = this.f4334k;
            hVarB.f10065a.j = f2;
            hVarB.invalidateSelf();
            hVarB.q(colorStateList);
            if (hVarB2 != null) {
                float f10 = this.f4332h;
                int iK = this.f4337n ? pa.e.k(this.f4326a, R$attr.colorSurface) : 0;
                hVarB2.f10065a.j = f10;
                hVarB2.invalidateSelf();
                hVarB2.q(ColorStateList.valueOf(iK));
            }
        }
    }
}
