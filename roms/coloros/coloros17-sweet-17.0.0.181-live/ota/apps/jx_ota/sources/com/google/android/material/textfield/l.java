package com.google.android.material.textfield;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class l implements AutoCompleteTextView.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f5831a;

    public l(m mVar) {
        this.f5831a = mVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        m mVar = this.f5831a;
        mVar.f5837j = true;
        mVar.f5839l = System.currentTimeMillis();
        mVar.h(false);
    }
}
