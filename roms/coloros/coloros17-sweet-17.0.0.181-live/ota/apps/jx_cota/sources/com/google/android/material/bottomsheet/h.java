package com.google.android.material.bottomsheet;

import android.view.View;
import i0.i1;
import i0.u;

/* JADX INFO: loaded from: classes.dex */
public final class h implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4293a;

    public h(n nVar) {
        this.f4293a = nVar;
    }

    @Override // i0.u
    public final i1 onApplyWindowInsets(View view, i1 i1Var) {
        n nVar = this.f4293a;
        if (nVar.edgeToEdgeCallback != null) {
            nVar.behavior.removeBottomSheetCallback(nVar.edgeToEdgeCallback);
        }
        nVar.edgeToEdgeCallback = new m(nVar.bottomSheet, i1Var);
        nVar.behavior.addBottomSheetCallback(nVar.edgeToEdgeCallback);
        return i1Var;
    }
}
