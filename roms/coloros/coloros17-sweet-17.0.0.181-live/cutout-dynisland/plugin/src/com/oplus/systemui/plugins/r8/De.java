package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes2.dex */
public final class De implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ De(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C0340l9 c0340l9;
        switch (this.b) {
            case 0:
                if (i != -1 && (c0340l9 = ((Je) this.c).d) != null) {
                    c0340l9.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.c).o(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.b;
    }
}
