package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ MaterialCalendar F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MaterialCalendar materialCalendar, int i9, int i10) {
        super(i9);
        this.F = materialCalendar;
        this.E = i10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final void B0(RecyclerView recyclerView, int i9) {
        e0 e0Var = new e0(recyclerView.getContext());
        e0Var.f2200a = i9;
        C0(e0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(t1 t1Var, int[] iArr) {
        int i9 = this.E;
        MaterialCalendar materialCalendar = this.F;
        if (i9 == 0) {
            iArr[0] = materialCalendar.f5482g0.getWidth();
            iArr[1] = materialCalendar.f5482g0.getWidth();
        } else {
            iArr[0] = materialCalendar.f5482g0.getHeight();
            iArr[1] = materialCalendar.f5482g0.getHeight();
        }
    }
}
