package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.n;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import i0.o0;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4922b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButtonToggleGroup f4923a;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h hVar = new h(this);
        LayoutInflater.from(context).inflate(R$layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R$id.material_clock_period_toggle);
        this.f4923a = materialButtonToggleGroup;
        materialButtonToggleGroup.f4320c.add(new i(this));
        Chip chip = (Chip) findViewById(R$id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R$id.material_hour_tv);
        k kVar = new k(new GestureDetector(getContext(), new j(this)));
        chip.setOnTouchListener(kVar);
        chip2.setOnTouchListener(kVar);
        int i7 = R$id.selection_type;
        chip.setTag(i7, 12);
        chip2.setTag(i7, 10);
        chip.setOnClickListener(hVar);
        chip2.setOnClickListener(hVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    public final void f() {
        androidx.constraintlayout.widget.i iVar;
        if (this.f4923a.getVisibility() == 0) {
            n nVar = new n();
            nVar.e(this);
            WeakHashMap weakHashMap = o0.f6329a;
            char c5 = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            int i7 = R$id.material_clock_display;
            HashMap map = nVar.f1212f;
            if (map.containsKey(Integer.valueOf(i7)) && (iVar = (androidx.constraintlayout.widget.i) map.get(Integer.valueOf(i7))) != null) {
                androidx.constraintlayout.widget.j jVar = iVar.f1132e;
                switch (c5) {
                    case 1:
                        jVar.j = -1;
                        jVar.f1151i = -1;
                        jVar.G = -1;
                        jVar.N = Integer.MIN_VALUE;
                        break;
                    case 2:
                        jVar.f1156l = -1;
                        jVar.f1154k = -1;
                        jVar.H = -1;
                        jVar.P = Integer.MIN_VALUE;
                        break;
                    case 3:
                        jVar.f1160n = -1;
                        jVar.f1158m = -1;
                        jVar.I = 0;
                        jVar.O = Integer.MIN_VALUE;
                        break;
                    case 4:
                        jVar.f1162o = -1;
                        jVar.f1164p = -1;
                        jVar.J = 0;
                        jVar.Q = Integer.MIN_VALUE;
                        break;
                    case 5:
                        jVar.f1166q = -1;
                        jVar.f1167r = -1;
                        jVar.f1168s = -1;
                        jVar.M = 0;
                        jVar.T = Integer.MIN_VALUE;
                        break;
                    case 6:
                        jVar.f1169t = -1;
                        jVar.f1170u = -1;
                        jVar.L = 0;
                        jVar.S = Integer.MIN_VALUE;
                        break;
                    case 7:
                        jVar.f1171v = -1;
                        jVar.f1172w = -1;
                        jVar.K = 0;
                        jVar.R = Integer.MIN_VALUE;
                        break;
                    case '\b':
                        jVar.C = -1.0f;
                        jVar.B = -1;
                        jVar.A = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            nVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (view == this && i7 == 0) {
            f();
        }
    }
}
