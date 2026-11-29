package com.google.android.material.textfield;

import a8.b0;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import i0.o0;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f4846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f4847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f4848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f4849i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public StateListDrawable f4852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w6.h f4853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AccessibilityManager f4854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f4855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f4856q;

    public o(TextInputLayout textInputLayout, int i7) {
        super(textInputLayout, i7);
        this.f4845e = new j(0, this);
        this.f4846f = new b(1, this);
        this.f4847g = new k(this, textInputLayout);
        this.f4848h = new c(this, 1);
        this.f4849i = new d(this, 1);
        this.j = false;
        this.f4850k = false;
        this.f4851l = Long.MAX_VALUE;
    }

    public static void d(o oVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            oVar.getClass();
            return;
        }
        oVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - oVar.f4851l;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            oVar.j = false;
        }
        if (oVar.j) {
            oVar.j = false;
            return;
        }
        oVar.h(!oVar.f4850k);
        if (!oVar.f4850k) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static boolean g(EditText editText) {
        return editText.getKeyListener() != null;
    }

    @Override // com.google.android.material.textfield.p
    public final void a() {
        int i7 = 3;
        Context context = this.f4858b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        w6.h hVarF = f(dimensionPixelOffset3, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2);
        w6.h hVarF2 = f(dimensionPixelOffset3, 0.0f, dimensionPixelOffset, dimensionPixelOffset2);
        this.f4853n = hVarF;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f4852m = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, hVarF);
        this.f4852m.addState(new int[0], hVarF2);
        int i10 = this.d;
        if (i10 == 0) {
            i10 = R$drawable.mtrl_dropdown_arrow;
        }
        TextInputLayout textInputLayout = this.f4857a;
        textInputLayout.setEndIconDrawable(i10);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new b0(6, this));
        LinkedHashSet linkedHashSet = textInputLayout.f4769b0;
        c cVar = this.f4848h;
        linkedHashSet.add(cVar);
        if (textInputLayout.f4772e != null) {
            cVar.a(textInputLayout);
        }
        textInputLayout.f4775f0.add(this.f4849i);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = c6.a.f2692a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new c7.c(i7, this));
        this.f4856q = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new c7.c(i7, this));
        this.f4855p = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new androidx.appcompat.widget.d(5, this));
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.f4854o = accessibilityManager;
        accessibilityManager.addTouchExplorationStateChangeListener(new l(this));
    }

    @Override // com.google.android.material.textfield.p
    public final boolean b(int i7) {
        return i7 != 0;
    }

    public final void e(AutoCompleteTextView autoCompleteTextView) {
        if (g(autoCompleteTextView)) {
            return;
        }
        TextInputLayout textInputLayout = this.f4857a;
        int boxBackgroundMode = textInputLayout.getBoxBackgroundMode();
        w6.h boxBackground = textInputLayout.getBoxBackground();
        int iK = pa.e.k(autoCompleteTextView, R$attr.colorControlHighlight);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode != 2) {
            if (boxBackgroundMode == 1) {
                int boxBackgroundColor = textInputLayout.getBoxBackgroundColor();
                RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{pa.e.x(iK, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                WeakHashMap weakHashMap = o0.f6329a;
                autoCompleteTextView.setBackground(rippleDrawable);
                return;
            }
            return;
        }
        int iK2 = pa.e.k(autoCompleteTextView, R$attr.colorSurface);
        w6.h hVar = new w6.h(boxBackground.f10065a.f10048a);
        int iX = pa.e.x(iK, iK2, 0.1f);
        hVar.l(new ColorStateList(iArr, new int[]{iX, 0}));
        hVar.setTint(iK2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iX, iK2});
        w6.h hVar2 = new w6.h(boxBackground.f10065a.f10048a);
        hVar2.setTint(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar, hVar2), boxBackground});
        WeakHashMap weakHashMap2 = o0.f6329a;
        autoCompleteTextView.setBackground(layerDrawable);
    }

    public final w6.h f(int i7, float f2, float f10, float f11) {
        w6.k kVar = new w6.k();
        w6.k kVar2 = new w6.k();
        w6.k kVar3 = new w6.k();
        w6.k kVar4 = new w6.k();
        w6.e eVar = new w6.e(0);
        w6.e eVar2 = new w6.e(0);
        w6.e eVar3 = new w6.e(0);
        w6.e eVar4 = new w6.e(0);
        w6.a aVar = new w6.a(f2);
        w6.a aVar2 = new w6.a(f2);
        w6.a aVar3 = new w6.a(f10);
        w6.a aVar4 = new w6.a(f10);
        w6.m mVar = new w6.m();
        mVar.f10099a = kVar;
        mVar.f10100b = kVar2;
        mVar.f10101c = kVar3;
        mVar.d = kVar4;
        mVar.f10102e = aVar;
        mVar.f10103f = aVar2;
        mVar.f10104g = aVar4;
        mVar.f10105h = aVar3;
        mVar.f10106i = eVar;
        mVar.j = eVar2;
        mVar.f10107k = eVar3;
        mVar.f10108l = eVar4;
        Paint paint = w6.h.f10064x;
        int i10 = R$attr.colorSurface;
        String simpleName = w6.h.class.getSimpleName();
        Context context = this.f4858b;
        int iA = x1.b0.A(i10, context, simpleName);
        w6.h hVar = new w6.h();
        hVar.j(context);
        hVar.l(ColorStateList.valueOf(iA));
        hVar.k(f11);
        hVar.setShapeAppearanceModel(mVar);
        w6.g gVar = hVar.f10065a;
        if (gVar.f10053g == null) {
            gVar.f10053g = new Rect();
        }
        hVar.f10065a.f10053g.set(0, i7, 0, i7);
        hVar.invalidateSelf();
        return hVar;
    }

    public final void h(boolean z10) {
        if (this.f4850k != z10) {
            this.f4850k = z10;
            this.f4856q.cancel();
            this.f4855p.start();
        }
    }
}
