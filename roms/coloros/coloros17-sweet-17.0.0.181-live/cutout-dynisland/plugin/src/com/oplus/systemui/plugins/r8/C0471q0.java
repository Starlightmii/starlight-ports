package com.oplus.systemui.plugins.r8;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0471q0 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ C0582u0 b;
    public final /* synthetic */ C0498r0 c;

    public C0471q0(C0498r0 c0498r0, C0582u0 c0582u0) {
        this.c = c0498r0;
        this.b = c0582u0;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0498r0 c0498r0 = this.c;
        DialogInterface.OnClickListener onClickListener = c0498r0.h;
        C0582u0 c0582u0 = this.b;
        onClickListener.onClick(c0582u0.b, i);
        if (c0498r0.i) {
            return;
        }
        c0582u0.b.dismiss();
    }
}
