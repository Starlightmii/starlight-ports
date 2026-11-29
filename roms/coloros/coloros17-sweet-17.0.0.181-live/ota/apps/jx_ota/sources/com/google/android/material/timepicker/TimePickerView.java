package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.o;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5906b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButtonToggleGroup f5907a;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h hVar = new h(this);
        LayoutInflater.from(context).inflate(R$layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R$id.material_clock_period_toggle);
        this.f5907a = materialButtonToggleGroup;
        materialButtonToggleGroup.c.add(new i(this));
        Chip chip = (Chip) findViewById(R$id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R$id.material_hour_tv);
        k kVar = new k(new GestureDetector(getContext(), new j(this)));
        chip.setOnTouchListener(kVar);
        chip2.setOnTouchListener(kVar);
        int i9 = R$id.selection_type;
        chip.setTag(i9, 12);
        chip2.setTag(i9, 10);
        chip.setOnClickListener(hVar);
        chip2.setOnClickListener(hVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    public final void e() {
        if (this.f5907a.getVisibility() == 0) {
            o oVar = new o();
            oVar.d(this);
            WeakHashMap weakHashMap = t0.f1408a;
            char c = f0.d(this) == 0 ? (char) 2 : (char) 1;
            int i9 = R$id.material_clock_display;
            HashMap map = oVar.c;
            if (map.containsKey(Integer.valueOf(i9))) {
                androidx.constraintlayout.widget.j jVar = (androidx.constraintlayout.widget.j) map.get(Integer.valueOf(i9));
                switch (c) {
                    case 1:
                        androidx.constraintlayout.widget.k kVar = jVar.d;
                        kVar.f1269i = -1;
                        kVar.f1267h = -1;
                        kVar.D = -1;
                        kVar.J = -1;
                        break;
                    case 2:
                        androidx.constraintlayout.widget.k kVar2 = jVar.d;
                        kVar2.f1273k = -1;
                        kVar2.f1271j = -1;
                        kVar2.E = -1;
                        kVar2.L = -1;
                        break;
                    case 3:
                        androidx.constraintlayout.widget.k kVar3 = jVar.d;
                        kVar3.f1275m = -1;
                        kVar3.f1274l = -1;
                        kVar3.F = -1;
                        kVar3.K = -1;
                        break;
                    case 4:
                        androidx.constraintlayout.widget.k kVar4 = jVar.d;
                        kVar4.f1276n = -1;
                        kVar4.f1277o = -1;
                        kVar4.G = -1;
                        kVar4.M = -1;
                        break;
                    case 5:
                        jVar.d.f1278p = -1;
                        break;
                    case 6:
                        androidx.constraintlayout.widget.k kVar5 = jVar.d;
                        kVar5.f1279q = -1;
                        kVar5.f1280r = -1;
                        kVar5.I = -1;
                        kVar5.O = -1;
                        break;
                    case 7:
                        androidx.constraintlayout.widget.k kVar6 = jVar.d;
                        kVar6.f1281s = -1;
                        kVar6.f1282t = -1;
                        kVar6.H = -1;
                        kVar6.N = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            oVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        if (view == this && i9 == 0) {
            e();
        }
    }
}
