package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes2.dex */
public final class J1 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ J1(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        switch (this.b) {
            case 0:
                L1 l1 = (L1) this.c;
                l1.E.setSelection(i);
                P1 p1 = l1.E;
                if (p1.getOnItemClickListener() != null) {
                    p1.performItemClick(view, i, l1.B.getItemId(i));
                }
                l1.dismiss();
                break;
            default:
                ((SearchView) this.c).n(i);
                break;
        }
    }
}
