package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;

/* JADX INFO: loaded from: classes.dex */
public final class n extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ s F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, int i7, int i10) {
        super(i7);
        this.F = sVar;
        this.E = i10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final void B0(RecyclerView recyclerView, int i7) {
        g0 g0Var = new g0(recyclerView.getContext());
        g0Var.f2000a = i7;
        C0(g0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(p1 p1Var, int[] iArr) {
        int i7 = this.E;
        s sVar = this.F;
        if (i7 == 0) {
            iArr[0] = sVar.f4478i.getWidth();
            iArr[1] = sVar.f4478i.getWidth();
        } else {
            iArr[0] = sVar.f4478i.getHeight();
            iArr[1] = sVar.f4478i.getHeight();
        }
    }
}
