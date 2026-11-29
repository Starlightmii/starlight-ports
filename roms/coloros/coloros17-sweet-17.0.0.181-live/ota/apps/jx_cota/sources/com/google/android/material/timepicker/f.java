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
import androidx.constraintlayout.widget.n;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import i0.o0;
import java.util.WeakHashMap;
import w6.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w6.h f4930c;

    public f(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        LayoutInflater.from(context).inflate(R$layout.material_radial_view_group, this);
        w6.h hVar = new w6.h();
        this.f4930c = hVar;
        w6.j jVar = new w6.j(0.5f);
        l lVarF = hVar.f10065a.f10048a.f();
        lVarF.f10091e = jVar;
        lVarF.f10092f = jVar;
        lVarF.f10093g = jVar;
        lVarF.f10094h = jVar;
        hVar.setShapeAppearanceModel(lVarF.a());
        this.f4930c.l(ColorStateList.valueOf(-1));
        w6.h hVar2 = this.f4930c;
        WeakHashMap weakHashMap = o0.f6329a;
        setBackground(hVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RadialViewGroup, i7, 0);
        this.f4929b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RadialViewGroup_materialCircleRadius, 0);
        this.f4928a = new e(this);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i7, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = o0.f6329a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f4928a;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        int i7 = 1;
        for (int i10 = 0; i10 < childCount; i10++) {
            if ("skip".equals(getChildAt(i10).getTag())) {
                i7++;
            }
        }
        n nVar = new n();
        nVar.e(this);
        float f2 = 0.0f;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id = childAt.getId();
            int i12 = R$id.circle_center;
            if (id != i12 && !"skip".equals(childAt.getTag())) {
                int id2 = childAt.getId();
                int i13 = this.f4929b;
                androidx.constraintlayout.widget.j jVar = nVar.h(id2).f1132e;
                jVar.A = i12;
                jVar.B = i13;
                jVar.C = f2;
                f2 = (360.0f / (childCount - i7)) + f2;
            }
        }
        nVar.b(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        f();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f4928a;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i7) {
        this.f4930c.l(ColorStateList.valueOf(i7));
    }
}
