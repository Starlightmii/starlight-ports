package com.google.android.material.textfield;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class n implements AutoCompleteTextView.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f4844a;

    public n(o oVar) {
        this.f4844a = oVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        o oVar = this.f4844a;
        oVar.j = true;
        oVar.f4851l = System.currentTimeMillis();
        oVar.h(false);
    }
}
