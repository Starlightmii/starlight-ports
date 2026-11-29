package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import i6.h;
import i6.m;
import i6.w;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f5410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f5411b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f5416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f5417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f5418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f5419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f5420m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5421n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5422o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5423p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RippleDrawable f5425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5426s;

    public c(MaterialButton materialButton, m mVar) {
        this.f5410a = materialButton;
        this.f5411b = mVar;
    }

    public final w a() {
        RippleDrawable rippleDrawable = this.f5425r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f5425r.getNumberOfLayers() > 2 ? (w) this.f5425r.getDrawable(2) : (w) this.f5425r.getDrawable(1);
    }

    public final h b(boolean z10) {
        RippleDrawable rippleDrawable = this.f5425r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (h) ((LayerDrawable) ((InsetDrawable) this.f5425r.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void c(m mVar) {
        this.f5411b = mVar;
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

    public final void d(int i9, int i10) {
        WeakHashMap weakHashMap = t0.f1408a;
        MaterialButton materialButton = this.f5410a;
        int iF = f0.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iE = f0.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i11 = this.f5412e;
        int i12 = this.f5413f;
        this.f5413f = i10;
        this.f5412e = i9;
        if (!this.f5422o) {
            e();
        }
        f0.k(materialButton, iF, (paddingTop + i9) - i11, iE, (paddingBottom + i10) - i12);
    }

    public final void e() {
        h hVar = new h(this.f5411b);
        MaterialButton materialButton = this.f5410a;
        hVar.j(materialButton.getContext());
        v.b.h(hVar, this.f5417j);
        PorterDuff.Mode mode = this.f5416i;
        if (mode != null) {
            v.b.i(hVar, mode);
        }
        float f3 = this.f5415h;
        ColorStateList colorStateList = this.f5418k;
        hVar.f9808a.f9799j = f3;
        hVar.invalidateSelf();
        hVar.r(colorStateList);
        h hVar2 = new h(this.f5411b);
        hVar2.setTint(0);
        float f10 = this.f5415h;
        int iY = this.f5421n ? e9.a.y(materialButton, R$attr.colorSurface) : 0;
        hVar2.f9808a.f9799j = f10;
        hVar2.invalidateSelf();
        hVar2.r(ColorStateList.valueOf(iY));
        h hVar3 = new h(this.f5411b);
        this.f5420m = hVar3;
        v.b.g(hVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(g6.a.b(this.f5419l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{hVar2, hVar}), this.c, this.f5412e, this.d, this.f5413f), this.f5420m);
        this.f5425r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        h hVarB = b(false);
        if (hVarB != null) {
            hVarB.l(this.f5426s);
        }
    }

    public final void f() {
        h hVarB = b(false);
        h hVarB2 = b(true);
        if (hVarB != null) {
            float f3 = this.f5415h;
            ColorStateList colorStateList = this.f5418k;
            hVarB.f9808a.f9799j = f3;
            hVarB.invalidateSelf();
            hVarB.r(colorStateList);
            if (hVarB2 != null) {
                float f10 = this.f5415h;
                int iY = this.f5421n ? e9.a.y(this.f5410a, R$attr.colorSurface) : 0;
                hVarB2.f9808a.f9799j = f10;
                hVarB2.invalidateSelf();
                hVarB2.r(ColorStateList.valueOf(iY));
            }
        }
    }
}
