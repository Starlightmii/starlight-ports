package com.google.android.material.textfield;

import a2.a0;
import a2.c0;
import a2.y;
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
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f5832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f5833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f5834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f5835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f5836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public StateListDrawable f5840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i6.h f5841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AccessibilityManager f5842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f5843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f5844q;

    public m(TextInputLayout textInputLayout, int i9) {
        super(textInputLayout, i9);
        this.f5832e = new h(this, 0);
        this.f5833f = new c0(this, 2);
        this.f5834g = new i(this, textInputLayout);
        this.f5835h = new a(this, 1);
        this.f5836i = new b(this, 1);
        this.f5837j = false;
        this.f5838k = false;
        this.f5839l = Long.MAX_VALUE;
    }

    public static void d(m mVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            mVar.getClass();
            return;
        }
        mVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - mVar.f5839l;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            mVar.f5837j = false;
        }
        if (mVar.f5837j) {
            mVar.f5837j = false;
            return;
        }
        mVar.h(!mVar.f5838k);
        if (!mVar.f5838k) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static boolean g(EditText editText) {
        return editText.getKeyListener() != null;
    }

    @Override // com.google.android.material.textfield.n
    public final void a() {
        int i9 = 3;
        Context context = this.f5846b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        i6.h hVarF = f(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        i6.h hVarF2 = f(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f5841n = hVarF;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f5840m = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, hVarF);
        this.f5840m.addState(new int[0], hVarF2);
        int i10 = this.d;
        if (i10 == 0) {
            i10 = R$drawable.mtrl_dropdown_arrow;
        }
        TextInputLayout textInputLayout = this.f5845a;
        textInputLayout.setEndIconDrawable(i10);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new a0(this, 8));
        LinkedHashSet linkedHashSet = textInputLayout.f5784h0;
        a aVar = this.f5835h;
        linkedHashSet.add(aVar);
        if (textInputLayout.f5777e != null) {
            aVar.a(textInputLayout);
        }
        textInputLayout.f5790l0.add(this.f5836i);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = n5.a.f11830a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new a2.d(this, i9));
        this.f5844q = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new a2.d(this, i9));
        this.f5843p = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new y(this, 5));
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.f5842o = accessibilityManager;
        accessibilityManager.addTouchExplorationStateChangeListener(new j(this));
    }

    @Override // com.google.android.material.textfield.n
    public final boolean b(int i9) {
        return i9 != 0;
    }

    public final void e(AutoCompleteTextView autoCompleteTextView) {
        if (g(autoCompleteTextView)) {
            return;
        }
        TextInputLayout textInputLayout = this.f5845a;
        int boxBackgroundMode = textInputLayout.getBoxBackgroundMode();
        i6.h boxBackground = textInputLayout.getBoxBackground();
        int iY = e9.a.y(autoCompleteTextView, R$attr.colorControlHighlight);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode != 2) {
            if (boxBackgroundMode == 1) {
                int boxBackgroundColor = textInputLayout.getBoxBackgroundColor();
                RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{e9.a.L(iY, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                WeakHashMap weakHashMap = t0.f1408a;
                e0.q(autoCompleteTextView, rippleDrawable);
                return;
            }
            return;
        }
        int iY2 = e9.a.y(autoCompleteTextView, R$attr.colorSurface);
        i6.h hVar = new i6.h(boxBackground.f9808a.f9792a);
        int iL = e9.a.L(iY, iY2, 0.1f);
        hVar.m(new ColorStateList(iArr, new int[]{iL, 0}));
        hVar.setTint(iY2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iL, iY2});
        i6.h hVar2 = new i6.h(boxBackground.f9808a.f9792a);
        hVar2.setTint(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar, hVar2), boxBackground});
        WeakHashMap weakHashMap2 = t0.f1408a;
        e0.q(autoCompleteTextView, layerDrawable);
    }

    public final i6.h f(float f3, float f10, float f11, int i9) {
        int i10 = 0;
        i6.k kVar = new i6.k();
        i6.k kVar2 = new i6.k();
        i6.k kVar3 = new i6.k();
        i6.k kVar4 = new i6.k();
        i6.e eVar = new i6.e(i10);
        i6.e eVar2 = new i6.e(i10);
        i6.e eVar3 = new i6.e(i10);
        i6.e eVar4 = new i6.e(i10);
        i6.a aVar = new i6.a(f3);
        i6.a aVar2 = new i6.a(f3);
        i6.a aVar3 = new i6.a(f10);
        i6.a aVar4 = new i6.a(f10);
        i6.m mVar = new i6.m();
        mVar.f9839a = kVar;
        mVar.f9840b = kVar2;
        mVar.c = kVar3;
        mVar.d = kVar4;
        mVar.f9841e = aVar;
        mVar.f9842f = aVar2;
        mVar.f9843g = aVar4;
        mVar.f9844h = aVar3;
        mVar.f9845i = eVar;
        mVar.f9846j = eVar2;
        mVar.f9847k = eVar3;
        mVar.f9848l = eVar4;
        Paint paint = i6.h.D;
        int i11 = R$attr.colorSurface;
        String simpleName = i6.h.class.getSimpleName();
        Context context = this.f5846b;
        int iV = e9.a.V(context, i11, simpleName);
        i6.h hVar = new i6.h();
        hVar.j(context);
        hVar.m(ColorStateList.valueOf(iV));
        hVar.l(f11);
        hVar.setShapeAppearanceModel(mVar);
        i6.g gVar = hVar.f9808a;
        if (gVar.f9796g == null) {
            gVar.f9796g = new Rect();
        }
        hVar.f9808a.f9796g.set(0, i9, 0, i9);
        hVar.invalidateSelf();
        return hVar;
    }

    public final void h(boolean z10) {
        if (this.f5838k != z10) {
            this.f5838k = z10;
            this.f5844q.cancel();
            this.f5843p.start();
        }
    }
}
