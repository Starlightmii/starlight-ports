package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public final class Qn implements View.OnClickListener {
    public final C0053b0 b;
    public final /* synthetic */ Sn c;

    public Qn(Sn sn) {
        this.c = sn;
        Context context = sn.a.getContext();
        CharSequence charSequence = sn.h;
        C0053b0 c0053b0 = new C0053b0();
        c0053b0.e = 4096;
        c0053b0.g = 4096;
        c0053b0.l = null;
        c0053b0.m = null;
        c0053b0.n = false;
        c0053b0.o = false;
        c0053b0.p = 16;
        c0053b0.i = context;
        c0053b0.a = charSequence;
        this.b = c0053b0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Sn sn = this.c;
        Window.Callback callback = sn.k;
        if (callback == null || !sn.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.b);
    }
}
