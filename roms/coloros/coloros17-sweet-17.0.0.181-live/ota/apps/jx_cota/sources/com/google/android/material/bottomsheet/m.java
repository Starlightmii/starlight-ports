package com.google.android.material.bottomsheet;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import i0.f0;
import i0.i1;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i1 f4301c;

    public m(FrameLayout frameLayout, i1 i1Var) {
        ColorStateList colorStateListG;
        this.f4301c = i1Var;
        boolean z10 = (frameLayout.getSystemUiVisibility() & 8192) != 0;
        this.f4300b = z10;
        w6.h materialShapeDrawable = BottomSheetBehavior.from(frameLayout).getMaterialShapeDrawable();
        if (materialShapeDrawable != null) {
            colorStateListG = materialShapeDrawable.f10065a.f10050c;
        } else {
            WeakHashMap weakHashMap = o0.f6329a;
            colorStateListG = f0.g(frameLayout);
        }
        if (colorStateListG != null) {
            this.f4299a = pa.e.w(colorStateListG.getDefaultColor());
        } else if (frameLayout.getBackground() instanceof ColorDrawable) {
            this.f4299a = pa.e.w(((ColorDrawable) frameLayout.getBackground()).getColor());
        } else {
            this.f4299a = z10;
        }
    }

    public final void a(View view) {
        int top = view.getTop();
        i1 i1Var = this.f4301c;
        if (top < i1Var.d()) {
            n.setLightStatusBar(view, this.f4299a);
            view.setPadding(view.getPaddingLeft(), i1Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
        } else if (view.getTop() != 0) {
            n.setLightStatusBar(view, this.f4300b);
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    @Override // com.google.android.material.bottomsheet.d
    public final void onLayout(View view) {
        a(view);
    }

    @Override // com.google.android.material.bottomsheet.d
    public final void onSlide(View view, float f2) {
        a(view);
    }

    @Override // com.google.android.material.bottomsheet.d
    public final void onStateChanged(View view, int i7) {
        a(view);
    }
}
