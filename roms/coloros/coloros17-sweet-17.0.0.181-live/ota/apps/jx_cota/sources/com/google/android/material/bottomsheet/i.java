package com.google.android.material.bottomsheet;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4294a;

    public i(n nVar) {
        this.f4294a = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n nVar = this.f4294a;
        if (nVar.cancelable && nVar.isShowing() && nVar.shouldWindowCloseOnTouchOutside()) {
            nVar.cancel();
        }
    }
}
