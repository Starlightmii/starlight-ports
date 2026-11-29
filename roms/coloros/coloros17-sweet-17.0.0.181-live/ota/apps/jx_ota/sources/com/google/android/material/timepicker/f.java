package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.o;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import i6.l;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5913b;
    public final i6.h c;

    public f(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        LayoutInflater.from(context).inflate(R$layout.material_radial_view_group, this);
        i6.h hVar = new i6.h();
        this.c = hVar;
        i6.j jVar = new i6.j(0.5f);
        l lVarF = hVar.f9808a.f9792a.f();
        lVarF.f9830e = jVar;
        lVarF.f9831f = jVar;
        lVarF.f9832g = jVar;
        lVarF.f9833h = jVar;
        hVar.setShapeAppearanceModel(lVarF.a());
        this.c.m(ColorStateList.valueOf(-1));
        i6.h hVar2 = this.c;
        WeakHashMap weakHashMap = t0.f1408a;
        e0.q(this, hVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RadialViewGroup, i9, 0);
        this.f5913b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RadialViewGroup_materialCircleRadius, 0);
        this.f5912a = new e(this);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i9, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = t0.f1408a;
            view.setId(f0.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f5912a;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    public final void e() {
        int childCount = getChildCount();
        int i9 = 1;
        for (int i10 = 0; i10 < childCount; i10++) {
            if ("skip".equals(getChildAt(i10).getTag())) {
                i9++;
            }
        }
        o oVar = new o();
        oVar.d(this);
        float f3 = 0.0f;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            int i12 = R$id.circle_center;
            if (id2 != i12 && !"skip".equals(childAt.getTag())) {
                int id3 = childAt.getId();
                int i13 = this.f5913b;
                androidx.constraintlayout.widget.k kVar = oVar.h(id3).d;
                kVar.x = i12;
                kVar.f1286y = i13;
                kVar.f1287z = f3;
                f3 = (360.0f / (childCount - i9)) + f3;
            }
        }
        oVar.b(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f5912a;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i9) {
        this.c.m(ColorStateList.valueOf(i9));
    }
}
